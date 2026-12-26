# ---------- Étape 1 : construction du JAR avec Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
# Le pom.xml est copié en premier : les dépendances restent en cache tant qu'il ne change pas
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
# Les tests sont déjà exécutés par le job "build" du pipeline
RUN mvn -B -q package -DskipTests

# ---------- Étape 2 : image finale, légère (JRE uniquement) ----------
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# L'application ne tourne pas en root
RUN addgroup -S spring && adduser -S spring -G spring
COPY --from=build /app/target/ml-registry-api-*.jar app.jar
USER spring
# Commit d'origine, transmis par le pipeline et visible sur GET /version
ARG APP_COMMIT=local
ENV APP_COMMIT=$APP_COMMIT
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
