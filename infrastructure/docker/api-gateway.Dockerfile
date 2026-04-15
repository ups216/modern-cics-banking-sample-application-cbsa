# Multi-stage Maven build for api-gateway
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY backend/pom.xml backend/
COPY backend/api-gateway/pom.xml backend/api-gateway/
COPY backend/api-gateway/src backend/api-gateway/src
RUN mvn -pl backend/api-gateway -am -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/api-gateway/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
