package com.g2.mlregistryapi;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Un test par fonctionnalité du Devoir 3 ; les données sont annulées après chaque test
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ApiV2Tests {
    @Autowired
    private MockMvc mvc;
    private String user;
    private String bert;

    @BeforeEach
    void donnees() throws Exception {
        user = create("/v2/users", """
                {"firstName":"Sara","lastName":"Alami","email":"sara.v2@example.com","organization":"INPT"}""");
        bert = model("bert-fr", "Classification de textes, en français", "pytorch", "nlp");
        model("resnet", "Images 100% médicales", "tensorflow", "vision");
        model("prix-maison", "Prédiction de prix", "sklearn", "tabulaire");
        mvc.perform(patch("/v2/models/" + bert).contentType(MediaType.APPLICATION_JSON).content("{\"downloads\":50}"))
                .andExpect(status().isOk());
        create("/v2/evaluations", """
                {"metric":"accuracy","value":0.93,"datasetName":"avis-fr","author":"%s","model":"%s"}""".formatted(user, bert));
    }

    private String create(String path, String json) throws Exception {
        String body = mvc.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated()).andExpect(header().string("Location", containsString(path + "/")))
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.id");
    }

    private String model(String name, String description, String framework, String tag) throws Exception {
        return create("/v2/models", """
                {"name":"%s","description":"%s","framework":"%s","version":"1.0.0","tags":["%s"],"owner":"%s"}"""
                .formatted(name, description, framework, tag, user));
    }

    private void expectNames(String query, String... names) throws Exception {
        mvc.perform(get(URI.create("/v2/models?" + query))).andExpect(status().isOk())
                .andExpect(jsonPath("$.data[*].name", contains(names)));
    }

    @Test
    void filtresTriEtRecherche() throws Exception {
        expectNames("sort=name", "bert-fr", "prix-maison", "resnet");
        expectNames("sort=-downloads,-name", "bert-fr", "resnet", "prix-maison");
        expectNames("framework=pytorch,sklearn&sort=name", "bert-fr", "prix-maison");
        expectNames("metric=accuracy&minValue=0.9", "bert-fr");
        expectNames("tag=vision", "resnet");
        expectNames("minDownloads=10", "bert-fr");
        expectNames("q=CLASSIFICATION", "bert-fr");
        expectNames("q=100%25", "resnet");                       // % est cherché tel quel
        expectNames("owner=" + user + "&q=prix&searchIn=name", "prix-maison");
        expectNames("publishedAfter=2020-01-01&publishedBefore=2100-01-01&sort=name", "bert-fr", "prix-maison", "resnet");
        mvc.perform(get("/v2/models?metric=accuracy&minValue=0.95")).andExpect(jsonPath("$.total").value(0));
        mvc.perform(get("/v2/evaluations?metric=accuracy&model=" + bert)).andExpect(jsonPath("$.total").value(1));
        mvc.perform(get("/v2/users?q=alami")).andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.data[0].email").doesNotExist());
        mvc.perform(get("/v2/tags?q=nl")).andExpect(jsonPath("$.data[0].name").value("nlp"));
    }

    @Test
    void paginationParPageOuParOffset() throws Exception {
        mvc.perform(get("/v2/models?sort=name&page=1&limit=1&framework=pytorch,sklearn"))
                .andExpect(header().string("X-Total-Count", "2"))
                .andExpect(jsonPath("$.data[0].name").value("prix-maison"))
                .andExpect(jsonPath("$._links.prev.href", allOf(containsString("page=0"), containsString("framework=pytorch"))))
                .andExpect(jsonPath("$._links.next").doesNotExist());
        mvc.perform(get("/v2/models?sort=name&offset=1&limit=2"))
                .andExpect(jsonPath("$.data[*].name", contains("prix-maison", "resnet")))
                .andExpect(jsonPath("$._links.prev.href", containsString("offset=0")));
        for (String bad : new String[]{"page=1&offset=1", "sort=password", "limit=0", "framework=keras", "minValue=1", "searchIn=id"}) {
            mvc.perform(get("/v2/models?" + bad)).andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.error").value("PARAMS_NOT_VALID"));
        }
    }

    @Test
    void versionParUrlOuParEnTete() throws Exception {
        mvc.perform(get("/v2/models")).andExpect(header().string("X-API-Version", "2")).andExpect(jsonPath("$._links").exists());
        mvc.perform(get("/models").header("X-API-Version", "2")).andExpect(jsonPath("$._links").exists());
        mvc.perform(get("/v1/models")).andExpect(header().string("X-API-Version", "1")).andExpect(jsonPath("$._links").doesNotExist());
        mvc.perform(get("/models")).andExpect(status().isOk()).andExpect(jsonPath("$.data[0]._links").doesNotExist())
                .andExpect(content().contentTypeCompatibleWith("application/json"));
        mvc.perform(get("/models?lang=en").header("X-API-Version", "9")).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Unknown API version: use 1 or 2"));
    }

    @Test
    void negociationDeContenu() throws Exception {
        mvc.perform(get("/v2/models")).andExpect(content().contentTypeCompatibleWith("application/json"));
        mvc.perform(get("/v2/models").header("Accept", "*/*")).andExpect(content().contentTypeCompatibleWith("application/json"));
        mvc.perform(get("/v2/models").header("Accept", "application/json;q=0.3, application/xml;q=0.9"))
                .andExpect(content().contentTypeCompatibleWith("application/xml"))
                .andExpect(xpath("/page/data/item").nodeCount(3))
                .andExpect(xpath("/page/data/item[1]/_links/self/href").exists());
        String csv = mvc.perform(get("/v2/models?sort=name").header("Accept", "application/xml;q=0.5, text/csv;q=0.9"))
                .andExpect(content().contentTypeCompatibleWith("text/csv"))
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        assertTrue(csv.startsWith("id,name,description"), csv);
        assertTrue(csv.contains("\"Classification de textes, en français\""), csv);
        assertEquals(4, csv.strip().split("\r\n").length);
        mvc.perform(get("/v2/models").header("Accept", "image/png")).andExpect(status().isNotAcceptable())
                .andExpect(jsonPath("$.error").value("NOT_ACCEPTABLE"));
        mvc.perform(get("/v2/models/abc").header("Accept", "text/csv")).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("PARAMS_NOT_VALID"));
    }

    @Test
    void corsLimiteLesClients() throws Exception {
        mvc.perform(get("/v2/models").header("Origin", "http://localhost:5173"))
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"));
        mvc.perform(get("/v2/models").header("Origin", "http://site-inconnu.example")).andExpect(status().isForbidden());
        mvc.perform(options("/v2/models/" + bert).header("Origin", "http://localhost:5173")
                        .header("Access-Control-Request-Method", "PATCH"))
                .andExpect(status().isOk()).andExpect(header().string("Access-Control-Allow-Methods", containsString("PATCH")));
    }

    @Test
    void cacheAvecEtagEtLastModified() throws Exception {
        String path = "/v2/models/" + bert;
        var r = mvc.perform(get(path)).andExpect(header().string("Cache-Control", "max-age=60, must-revalidate"))
                .andExpect(header().exists("ETag")).andExpect(header().exists("Last-Modified"))
                .andReturn().getResponse();
        assertTrue(String.join(",", r.getHeaders("Vary")).contains("Accept-Language"));
        mvc.perform(get(path).header("If-None-Match", r.getHeader("ETag"))).andExpect(status().isNotModified())
                .andExpect(content().string(""));
        mvc.perform(get(path).header("If-Modified-Since", r.getHeader("Last-Modified"))).andExpect(status().isNotModified());
        mvc.perform(get(path + "?lang=en").header("If-None-Match", r.getHeader("ETag"))).andExpect(status().isOk());
        mvc.perform(patch(path).contentType(MediaType.APPLICATION_JSON).content("{\"downloads\":51}"));
        mvc.perform(get(path).header("If-None-Match", r.getHeader("ETag"))).andExpect(status().isOk());
    }

    @Test
    void compressionSelonLesCoefficients() throws Exception {
        byte[] plain = mvc.perform(get("/v2/models")).andExpect(header().doesNotExist("Content-Encoding"))
                .andReturn().getResponse().getContentAsByteArray();
        byte[] gzip = mvc.perform(get("/v2/models").header("Accept-Encoding", "gzip;q=0.9, deflate;q=0.4"))
                .andExpect(header().string("Content-Encoding", "gzip")).andReturn().getResponse().getContentAsByteArray();
        byte[] deflate = mvc.perform(get("/v2/models").header("Accept-Encoding", "gzip;q=0.4, deflate;q=0.9"))
                .andExpect(header().string("Content-Encoding", "deflate")).andReturn().getResponse().getContentAsByteArray();
        assertTrue(gzip.length < plain.length / 2);
        assertArrayEquals(plain, new GZIPInputStream(new ByteArrayInputStream(gzip)).readAllBytes());
        assertArrayEquals(plain, new InflaterInputStream(new ByteArrayInputStream(deflate)).readAllBytes());
        for (String none : new String[]{"br", "gzip;q=0, deflate;q=0", "identity, gzip;q=0.5"}) {
            mvc.perform(get("/v2/models").header("Accept-Encoding", none)).andExpect(header().doesNotExist("Content-Encoding"));
        }
    }

    @Test
    void langueEtFormatDesDates() throws Exception {
        String path = "/v2/models/" + bert;
        mvc.perform(get(path)).andExpect(header().string("Content-Language", "fr"));
        mvc.perform(get(path).header("Accept-Language", "fr;q=0.8, en;q=0.9")).andExpect(header().string("Content-Language", "en"))
                .andExpect(jsonPath("$.publishDateText", matchesPattern("\\d\\d/\\d\\d/\\d{4} \\d\\d:\\d\\d (AM|PM)")))
                .andExpect(jsonPath("$._links.delete.title").value("Delete this resource"));
        mvc.perform(get(path + "?lang=fr").header("Accept-Language", "en"))
                .andExpect(jsonPath("$.publishDateText", matchesPattern("\\d\\d/\\d\\d/\\d{4} \\d\\d:\\d\\d")));
        mvc.perform(get("/v2/inconnu").header("Accept-Language", "en")).andExpect(jsonPath("$.message").value("This path does not exist"));
        mvc.perform(get("/v2/inconnu").header("Accept-Language", "de")).andExpect(jsonPath("$.message").value("Ce chemin n'existe pas"));
    }

    @Test
    void liensHateoasUtilisables() throws Exception {
        String home = mvc.perform(get("/v2")).andReturn().getResponse().getContentAsString();
        for (String rel : new String[]{"self", "models", "users", "evaluations", "tags"}) {
            mvc.perform(get((String) JsonPath.read(home, "$._links." + rel + ".href"))).andExpect(status().isOk());
        }
        String model = mvc.perform(get("/v2/models/" + bert)).andReturn().getResponse().getContentAsString();
        for (String rel : new String[]{"self", "owner", "evaluations"}) {
            mvc.perform(get((String) JsonPath.read(model, "$._links." + rel + ".href"))).andExpect(status().isOk());
        }
        mvc.perform(delete((String) JsonPath.read(model, "$._links.delete.href"))).andExpect(status().isNoContent());
        mvc.perform(get("/v2/models/" + bert)).andExpect(status().isNotFound());
    }

    @Test
    void documentationOpenApi() throws Exception {
        mvc.perform(get("/v3/api-docs/v2")).andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi", startsWith("3.0")))
                .andExpect(jsonPath("$.components.schemas.PageV2UserV2.properties.data.items.$ref").value("#/components/schemas/user"))
                .andExpect(jsonPath("$.components.schemas.PageV2ModelV2.properties.data.items.$ref").value("#/components/schemas/model"))
                .andExpect(jsonPath("$.paths['/v2/models'].get.parameters", hasSize(greaterThan(14))));
        mvc.perform(get("/v3/api-docs/v1")).andExpect(jsonPath("$.paths['/models'].get.summary").exists());
        mvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }
}
