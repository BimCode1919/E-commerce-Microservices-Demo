FROM eclipse-temurin:21-jdk AS builder

WORKDIR /build
COPY . .
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre

ARG JAR_FILE=target/order-service-0.0.1-SNAPSHOT.jar
COPY --from=builder /build/${JAR_FILE} /app/order-service.jar

ENTRYPOINT ["java", "-jar", "/app/order-service.jar"]