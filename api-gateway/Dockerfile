# Build stage
FROM gradle:8.7-jdk21-alpine AS build
WORKDIR /home/gradle/src
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle
COPY api-gateway ./api-gateway
RUN ./gradlew :api-gateway:build -x test

# Package stage
FROM openjdk:21-jdk-slim
ARG JAR_FILE=api-gateway/build/libs/api-gateway-*.jar
COPY --from=build /home/gradle/src/${JAR_FILE} app.jar
EXPOSE 9000
ENTRYPOINT ["java","-jar","/app.jar"]