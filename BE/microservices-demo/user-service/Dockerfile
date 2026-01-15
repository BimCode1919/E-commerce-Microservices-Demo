FROM eclipse-temurin:21-jdk AS builder

WORKDIR /build
COPY . .
RUN ./mvnw clean package -DskipTests


FROM eclipse-temurin:21-jre

ARG JAR_FILE=target/user-service-0.0.1-SNAPSHOT.jar
COPY --from=builder /build/${JAR_FILE} /app/user-service.jar

ENTRYPOINT ["java", "-jar", "/app/user-service.jar"]