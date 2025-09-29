FROM amazoncorretto:21-alpine
LABEL authors="EdvardK"

EXPOSE 8080

ADD target/conditional-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]