# Stage 1: Build stage
FROM maven:3.8-openjdk-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY item-service/pom.xml ./item-service/
COPY order-service/pom.xml ./order-service/
COPY payment-service/pom.xml ./payment-service/
COPY api-gateway/pom.xml ./api-gateway/
RUN mvn dependency:go-offline -DskipTests

COPY . .
RUN mvn clean package -DskipTests -pl item-service

# Stage 2: Runtime stage
FROM maven:3.8-openjdk-17
WORKDIR /app
COPY --from=builder /app/item-service/target/item-service-1.0.0.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
