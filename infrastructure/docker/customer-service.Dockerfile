# Multi-stage Maven build for customer-service
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY backend/pom.xml backend/
COPY backend/common/pom.xml backend/common/
COPY backend/customer-service/pom.xml backend/customer-service/
COPY backend/common/src backend/common/src
COPY backend/customer-service/src backend/customer-service/src
RUN mvn -pl backend/customer-service -am -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/customer-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
