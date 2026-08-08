FROM openjdk:11-jre-slim
COPY target/product-catalog.jar product-catalog.jar
ENTRYPOINT ["java", "-jar", "product-catalog.jar"]