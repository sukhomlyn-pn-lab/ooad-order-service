# Stage 1: build and run the unit tests. `docker build .` fails if a test fails.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B verify

# Stage 2: run the demo (it sends letters through SMTP_HOST:SMTP_PORT).
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/order-service-1.0.0.jar app.jar
COPY --from=build /app/target/lib ./lib
ENTRYPOINT ["java", "-jar", "app.jar"]
