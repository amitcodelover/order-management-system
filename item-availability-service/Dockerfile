# Build stage
FROM gradle:8.7-jdk21-alpine AS build
WORKDIR /home/gradle/src
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle
COPY inventory-service ./inventory-service
RUN ./gradlew :inventory-service:build -x test

# Package stage
FROM openjdk:21-jdk-slim
ARG JAR_FILE=inventory-service/build/libs/inventory-service-*.jar
COPY --from=build /home/gradle/src/${JAR_FILE} app.jar
EXPOSE 8082
ENTRYPOINT ["java","-jar","/app.jar"]