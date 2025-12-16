FROM openjdk:17-slim

WORKDIR /app

# Copier le JAR
COPY target/api-gateway-1.0.0.jar app.jar

# Exposer le port
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]