FROM eclipse-temurin:17-jre
COPY target/spring-boot-docker-jenkins-integration.jar spring-boot-docker-jenkins-integration.jar
ENV SERVER_PORT=8085
ENTRYPOINT ["java","-jar","spring-boot-docker-jenkins-integration.jar"]