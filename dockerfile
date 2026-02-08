FROM eclipse-temurin:25-jdk

WORKDIR /studentapp

COPY /target/student-app.jar student-application.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "student-application.jar"]
