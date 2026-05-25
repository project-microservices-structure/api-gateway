FROM maven:3.9-eclipse-temurin-25

WORKDIR /app

# Copier uniquement le pom pour cache dépendances
COPY pom.xml .
# go-offline retiré: Maven résoudra les dépendances au lancement pour éviter l'échec de build

# Copier le reste
COPY src ./src

EXPOSE 8080

# Run with devtools and optional debug
CMD ["mvn", "spring-boot:run"]
