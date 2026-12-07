# Image légère avec uniquement le runtime Java 21
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copie le jar produit par "mvn package" (target/devops-springboot.jar)
COPY target/devops-springboot.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
