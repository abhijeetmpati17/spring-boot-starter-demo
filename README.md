# Spring Boot Starter Demo

A minimal Spring Boot REST API using Java 17 and Maven.

## Requirements
- JDK 17 or newer
- IntelliJ IDEA (or another Java IDE)
- Internet access for the first Maven dependency download

## Open in IntelliJ
1. Extract this ZIP file.
2. In IntelliJ, choose **File → Open**.
3. Select the extracted `spring-boot-starter-demo` folder (the folder containing `pom.xml`).
4. If prompted, choose **Load as Maven Project**.
5. Set the Project SDK to Java 17 or newer.
6. Wait for Maven dependencies to finish downloading.

## Run
From the project root (where `pom.xml` is located):

```powershell
mvn clean spring-boot:run
```

Then open:

http://localhost:8080/hello

Expected response:

`Hello! Your Spring Boot application is running.`

## Run tests

```powershell
mvn clean test
```
