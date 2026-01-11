# 1. Base image use the Eclipse Temurin OpenJDK image with:
# - The latest Long Term Support (LTS) Java version
# - Alpine Linux for a smaller, faster, and more secure image
FROM eclipse-temurin:25-alpine
# 2. Working directory set /app as the working directory inside the container.
# All following commands will run from this directory.
# This keeps the application files organized
WORKDIR /app

# 3. Copy the Spring Boot JAR into the container
COPY target/pick-a-game-service-0.0.1-SNAPSHOT.jar ./

# 4. Will run the java jar file inside the container
CMD ["java", "-jar", "/app/pick-a-game-service-0.0.1-SNAPSHOT.jar"]
