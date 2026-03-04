FROM maven:4.0.0-rc-4-eclipse-temurin-21-alpine AS builder
WORKDIR /build
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline
COPY src ./src
RUN mvn -B -ntp clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder build/target/*.jar maintenance-manager-api.jar

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "maintenance-manager-api.jar" ]