# Jenkins Maven Demo

A small Java 17 Maven project for practicing a Jenkins Pipeline. The pipeline checks out the repository, runs unit tests, and archives the built JAR.

## Prerequisites

- Java 17
- Apache Maven 3.8 or newer
- Jenkins with the Pipeline and JUnit plugins

## Run locally

```sh
mvn clean verify
java -cp target/classes com.example.App Ada
```

Expected output: `Hello, Ada!`

## Run in Jenkins

1. Configure Jenkins global tools named `JDK17` (JDK 17) and `Maven3` (Maven 3).
2. Add this project to a Git repository and create a Pipeline job pointing to that repository.
3. Set the script path to `Jenkinsfile` and run the job.

The Jenkinsfile uses `sh`, which is suitable for Linux agents. On a Windows-only agent, replace it with `bat 'mvn -B clean verify'`.
