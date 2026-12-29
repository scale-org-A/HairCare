FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

COPY haircare-events-contract/pom.xml ./haircare-events-contract/
COPY haircare-events-contract/src ./haircare-events-contract/src
RUN cd haircare-events-contract && mvn clean install -DskipTests -B

COPY haircare-analytics/pom.xml ./haircare-analytics/

RUN cd haircare-analytics && mvn dependency:go-offline -B

COPY haircare-analytics/src ./haircare-analytics/src

RUN cd haircare-analytics && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S javauser && adduser -S javauser -G javauser

COPY --from=builder /build/haircare-analytics/target/*.jar app.jar

RUN chown javauser:javauser /app/app.jar

USER javauser

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]
