# Étape 1 : Image Java 17 officielle
FROM openjdk:17-jdk-slim

# Étape 2 : Répertoire de travail
WORKDIR /app

# Étape 3 : Copier le jar généré
COPY target/produit-service-0.0.1-SNAPSHOT.jar app.jar

# Étape 4 : Exposer le port
EXPOSE 8081

# Étape 5 : Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
