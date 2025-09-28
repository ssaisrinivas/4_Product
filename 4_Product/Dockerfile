FROM eclipse-temurin:17-alpine
WORKDIR /4_Product
COPY target/*.jar 4_Product.jar
EXPOSE 8093
ENTRYPOINT ["java", "-jar", "4_Product.jar"]