# Multi-stage Maven build for transaction-service
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY backend/pom.xml backend/
COPY backend/common/pom.xml backend/common/
COPY backend/transaction-service/pom.xml backend/transaction-service/
COPY backend/common/src backend/common/src
COPY backend/transaction-service/src backend/transaction-service/src
RUN mvn -pl backend/transaction-service -am -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/backend/transaction-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
