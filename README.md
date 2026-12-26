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
