# syntax=docker/dockerfile:1

### ---- Builder stage ----
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app

# Pre-download dependencies for faster subsequent builds
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

# Build the app
COPY src ./src
RUN mvn -q -DskipTests package && mv target/*.jar app.jar

### ---- Runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app

# Optional: run as non-root
RUN useradd -m spring
USER spring

# Copy the fat jar from builder
COPY --from=builder /app/app.jar app.jar

# Tweak JVM a bit for containers
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0"

# App will listen on 8080 inside container
EXPOSE 8080

ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]
