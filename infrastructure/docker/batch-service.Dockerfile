# Multi-stage Maven build for batch-service
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY backend/pom.xml backend/
COPY backend/common/pom.xml backend/common/
COPY backend/batch-service/pom.xml backend/batch-service/
COPY backend/common/src backend/common/src
COPY backend/batch-service/src backend/batch-service/src
RUN mvn -pl backend/batch-service -am -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/batch-service/target/*.jar app.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.jar"]
