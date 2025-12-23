# Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
# copy full project into image so the parent pom is available
COPY . /app
WORKDIR /app/claim-service
RUN mvn -f pom.xml clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=build /app/claim-service/target/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]
