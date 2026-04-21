# ── Build stage ──────────────────────────────────────────
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy parent POM and common module first (better layer caching)
COPY pom.xml .
COPY common/pom.xml common/pom.xml
COPY common/src common/src
COPY auth-service/pom.xml auth-service/pom.xml
COPY auth-service/src auth-service/src

# Build only auth-service and its dependencies
RUN mvn clean package -pl common,auth-service -am -DskipTests

# ── Run stage ─────────────────────────────────────────────
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/auth-service/target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]