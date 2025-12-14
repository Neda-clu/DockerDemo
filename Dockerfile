FROM eclipse-temurin:24-jdk

EXPOSE 8080

COPY target/dockerDemo-0.0.1-SNAPSHOT.jar app.jar

ADD target/dockerDemo-0.0.1-SNAPSHOT.jar

CMD ["java","-jar","app.jar"]

