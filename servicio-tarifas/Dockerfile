# Etapa 1: build con Maven
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

# Copiamos solo el pom.xml para aprovechar la caché de dependencias
COPY pom.xml .

# Descargamos dependencias antes de copiar el código
RUN mvn dependency:go-offline -B

# Ahora copiamos el código fuente (esto invalida la cache solo si cambia el código)
COPY src ./src

# Compilamos el proyecto
RUN mvn clean package -DskipTests

# Etapa 2: imagen final liviana
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copiamos el jar desde el builder
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "app.jar"]
