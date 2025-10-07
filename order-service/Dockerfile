# Build stage
FROM gradle:8.7-jdk21-alpine AS build
WORKDIR /home/gradle/src
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle
COPY order-service ./order-service
RUN ./gradlew :order-service:build -x test

# Package stage
FROM openjdk:21-jdk-slim
ARG JAR_FILE=order-service/build/libs/order-service-*.jar
COPY --from=build /home/gradle/src/${JAR_FILE} app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app.jar"]