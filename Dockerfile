FROM maven:3.9.12-eclipse-temurin-25-alpine
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
ENTRYPOINT ["mvn","spring-boot:run"]