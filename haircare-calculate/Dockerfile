FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

COPY haircare-api-contract/pom.xml ./haircare-api-contract/
COPY haircare-api-contract/src ./haircare-api-contract/src
RUN cd haircare-api-contract && mvn clean install -DskipTests -B

COPY haircare-events-contract/pom.xml ./haircare-events-contract/
COPY haircare-events-contract/src ./haircare-events-contract/src
RUN cd haircare-events-contract && mvn clean install -DskipTests -B

COPY haircare-calculate/pom.xml ./haircare-calculate/

RUN cd haircare-calculate && mvn dependency:go-offline -B

COPY haircare-calculate/src ./haircare-calculate/src

RUN cd haircare-calculate && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S javauser && adduser -S javauser -G javauser

COPY --from=builder /build/haircare-calculate/target/*.jar app.jar

RUN chown javauser:javauser /app/app.jar

USER javauser

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]