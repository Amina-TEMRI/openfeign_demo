# -----------------------------
# Étape 1 : Build avec Maven + JDK
# -----------------------------
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copier pom.xml et télécharger les dépendances (meilleur cache)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copier le code source et compiler
COPY src ./src
RUN mvn clean package -DskipTests

# -----------------------------
# Étape 2 : Exécution avec JRE
# -----------------------------
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Copier le jar généré depuis l'étape build
COPY --from=build /app/target/catalogue-service-0.0.1-SNAPSHOT.jar app.jar

# Exposer le port
EXPOSE 8083

# Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
