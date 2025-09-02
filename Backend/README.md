# eRHemunerar API Project

## Requirements

For building and running the application you need:

- [JDK 11](https://www.oracle.com/java/technologies/downloads/#java11)
- [Maven 3](https://maven.apache.org)

Set your machine variables at resources/application.properties and resources/application-dev.properties. After that, check if the database for this project is created and ready to go. This project uses MySQL as database.

## Running the application locally

To run this application, you can use the [Spring Boot Maven plugin](https://docs.spring.io/spring-boot/docs/current/reference/html/build-tool-plugins-maven-plugin.html) like so:

```shell
mvn spring-boot:run
```

The project will run on port 5000 as default.