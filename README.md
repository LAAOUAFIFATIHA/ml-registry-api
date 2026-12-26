# ML Registry API

API REST d'un registre de modèles de Machine Learning (Java 21, Spring Boot, PostgreSQL).

## Pipeline CI/CD

Chaque push sur `main` déclenche [`.github/workflows/ci-cd.yml`](.github/workflows/ci-cd.yml) :

1. **Build** : dépendances, compilation et tests (`mvn verify`). Un échec arrête le pipeline.
2. **Packaging** : image construite avec le `Dockerfile` et publiée sur `ghcr.io/laaouafifatiha/ml-registry-api`, avec le SHA du commit comme tag.
3. **Déploiement** : l'API et PostgreSQL sont lancés avec Docker Compose par un runner auto-hébergé, à partir de l'image publiée.

Le mot de passe de la base est fourni par le secret GitHub `POSTGRES_PASSWORD`.

`GET /version` renvoie le commit réellement déployé.

## Développement local

```
./mvnw spring-boot:run
```

Sans profil particulier, l'API utilise une base H2 en mémoire sur le port 8080.

## Version 2 de l'API (Devoir 3)

Les routes du Devoir 1 restent disponibles (version 1). La version 2 ajoute :

| Fonctionnalité | Exemple |
| --- | --- |
| Pagination, tri, filtres, recherche | `/v2/models?framework=pytorch&metric=accuracy&minValue=0.9&q=texte&sort=-downloads&page=0&limit=5` |
| Version | `/v2/models`, ou `/models` avec l'en-tête `X-API-Version: 2` |
| Format | `Accept: text/csv;q=0.9, application/xml;q=0.5` |
| Compression | `Accept-Encoding: gzip;q=0.4, deflate;q=0.9` |
| Langue et dates | `Accept-Language: en` ou `?lang=en` |
| Cache | `ETag`, `Last-Modified`, `Cache-Control`, `Vary` |
| Clients web autorisés (CORS) | variable `CORS_ORIGINS` (`http://localhost:5173` par défaut) |
| Liens HATEOAS | objet `_links`, à partir de `/v2` |
| Documentation | `/swagger-ui.html` |

- `codegen/` : client Python et serveur Node.js générés par Swagger Codegen 3.0.86 à partir de `openapi.json`.
- `webapp/` : application React. Lancer avec `npm install` puis `npm run dev` (http://localhost:5173).
