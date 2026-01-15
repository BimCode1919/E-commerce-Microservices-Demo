FROM eclipse-temurin:21-jdk AS builder

WORKDIR /build
COPY . .
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre

ARG JAR_FILE=target/product-service-0.0.1-SNAPSHOT.jar
COPY --from=builder /build/${JAR_FILE} /app/product-service.jar

ENTRYPOINT ["java", "-jar", "/app/product-service.jar"]