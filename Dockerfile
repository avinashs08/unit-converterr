
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY /target/unit-calculator-1.0.jar

CMD ["java", "-jar", "app.jar"]
