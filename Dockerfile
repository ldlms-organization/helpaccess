#dev
FROM maven:3.10.0-eclipse-temurin-27 AS dev
WORKDIR /app
COPY pom.xml .
COPY src/ src/
CMD ["mvn", "spring-boot:run", "-B"]

#build
FROM maven:3.10.0-eclipse-temurin-27 AS build
WORKDIR /app
COPY pom.xml .
COPY src/ src/
RUN --mount=type=cache,target=/root/.m2 mvn package -DskipTests -B

# Production
FROM eclipse-temurin:21-jre AS prod
WORKDIR /app
RUN useradd --system --uid 1001 app
COPY --from=build /app/target/*.jar app.jar
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]