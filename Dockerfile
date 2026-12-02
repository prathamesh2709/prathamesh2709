# ---------- Stage 1: Build ----------
FROM maven:3.9-eclipse-temurin-25 AS build
# JDK + Maven image, named "build"

WORKDIR /app
 # Set working folder (note the space!)

COPY pom.xml .
 # Copy pom first so dependency layer is cached

RUN mvn -B dependency:go-offline
    # Pre-download dependencies

COPY src ./src
 # Copy source code

RUN mvn clean package -DskipTests             
    # Build the JAR (skip tests for speed)

# ---------- Stage 2: Run ----------
FROM eclipse-temurin:25-jre
# Small JRE-only image

WORKDIR /app
# Working folder in runtime image

COPY --from=build /app/target/tripsync-*.jar app.jar
 # Take only the JAR from stage 1

EXPOSE 8080
 # Document the app port

ENTRYPOINT ["java","-jar","app.jar"]
# Start the app