# New code for trying out....
FROM eclipse-temurin:25-alpine

# Set work directory
WORKDIR /app

# Copy pom.xml and download dependencies (cached)
COPY pom.xml .
COPY mvnw ./
COPY .mvn .mvn/
RUN ./mvnw dependency:go-offline

# Copy the entire source code
COPY src ./src

# Run Spring Boot in dev mode (restart + live reload)
ENTRYPOINT ["./mvnw", "spring-boot:run"]