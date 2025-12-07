# Stage 1: Build the application
FROM eclipse-temurin:25.0.1_8-jdk-alpine-3.22 AS build
WORKDIR /app

COPY .mvn/ .mvn
COPY mvnw pom.xml ./

RUN chmod +x mvnw
RUN ./mvnw dependency:go-offline

COPY src ./src

RUN ./mvnw clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:25.0.1_8-jre-alpine-3.22
WORKDIR /app

# Create non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Copy the executable JAR (exclude plain JAR)
COPY --from=build /app/target/*-SNAPSHOT.jar app.jar

EXPOSE 8080

# Add JVM options for containers
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-jar", "app.jar"]
