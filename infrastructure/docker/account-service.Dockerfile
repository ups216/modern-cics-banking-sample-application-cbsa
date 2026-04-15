# Multi-stage Maven build for account-service
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY backend/pom.xml backend/
COPY backend/common/pom.xml backend/common/
COPY backend/account-service/pom.xml backend/account-service/
COPY backend/common/src backend/common/src
COPY backend/account-service/src backend/account-service/src
RUN mvn -pl backend/account-service -am -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/account-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
