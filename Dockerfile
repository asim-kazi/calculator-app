FROM eclipse-temurin:11
COPY target/calculator-1.0.jar app.jar
CMD ["java", "-jar", "app.jar"]
