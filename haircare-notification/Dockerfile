FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

COPY haircare-events-contract/pom.xml ./haircare-events-contract/
COPY haircare-events-contract/src ./haircare-events-contract/src
RUN cd haircare-events-contract && mvn clean install -DskipTests -B

COPY haircare-notification/pom.xml ./haircare-notification/

RUN cd haircare-notification && mvn dependency:go-offline -B

COPY haircare-notification/src ./haircare-notification/src

RUN cd haircare-notification && mvn clean package -DskipTests -B

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S javauser && adduser -S javauser -G javauser

COPY --from=builder /build/haircare-notification/target/*.jar app.jar

RUN chown javauser:javauser /app/app.jar

USER javauser

EXPOSE 8083

ENTRYPOINT ["java", "-jar", "app.jar"]
