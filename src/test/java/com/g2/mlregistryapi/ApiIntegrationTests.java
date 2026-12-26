package com.g2.mlregistryapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Si un de ces tests échoue, le job "build" échoue et rien n'est publié ni déployé
@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void versionIndiqueLeCommit() throws Exception {
        mvc.perform(get("/version"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.commit").isNotEmpty());
    }

    @Test
    void creationUtilisateurRetourne201() throws Exception {
        mvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":"Amina","lastName":"Test","email":"amina@example.com"}"""))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void utilisateurSansEmailEstRefuse() throws Exception {
        mvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"firstName":"Amina","lastName":"Test"}"""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("BODY_NOT_VALID"));
    }

    @Test
    void identifiantMalFormeEstRefuse() throws Exception {
        mvc.perform(get("/users/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("PARAMS_NOT_VALID"));
    }

    @Test
    void cheminInconnuRetourne404() throws Exception {
        mvc.perform(get("/inconnu"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("PATH_NOT_FOUND"));
    }
}
