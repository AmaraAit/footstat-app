FROM maven:3.9.6-eclipse-temurin-17 AS build

# Définir le répertoire de travail
WORKDIR /app

# Copier les fichiers de configuration Maven et le code source
COPY pom.xml .
COPY src ./src

# Exécuter la commande de compilation
RUN mvn clean package -DskipTests

# Étape 2 : Image finale pour exécuter le JAR
FROM eclipse-temurin:17-jdk-alpine

# Définir le répertoire de travail
WORKDIR /app

# Copier le fichier JAR depuis l'étape de build
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8761

# Commande pour exécuter le JAR
ENTRYPOINT ["java", "-jar", "app.jar"]