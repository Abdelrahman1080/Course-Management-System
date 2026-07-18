# ---------- Stage 1: build ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom first so dependencies are cached between builds
COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# ---------- Stage 2: run ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.war app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
