# El proyecto genera bytecode Java 27; el runtime debe usar la misma versión.
FROM eclipse-temurin:27-jre

WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
