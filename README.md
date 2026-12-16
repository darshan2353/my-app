# System Health & Log Analyzer

![Java CI with Maven & Docker](https://github.com/darshan2353/my-app/actions/workflows/maven.yml/badge.svg)

A lightweight Java CLI DevOps utility that scans server log files, categorizes `INFO`, `WARN`, and `ERROR` events, and evaluates overall system health (`HEALTHY`, `DEGRADED`, or `CRITICAL`).

## Tech Stack & DevOps Pipeline
* **Language & Build:** Java 25, Apache Maven
* **Testing:** JUnit 5 automated unit tests
* **Containerization:** Docker (`eclipse-temurin:25-jre-alpine`)
* **CI/CD:** GitHub Actions (automated testing, `.jar` artifact uploads, and Docker image verification)

## Quick Start

### Run Locally with Maven
```bash
mvn clean package
java -cp target/my-app-1.0-SNAPSHOT.jar com.mycompany.app.App
```

### Scan a Custom Log File
```bash
java -cp target/my-app-1.0-SNAPSHOT.jar com.mycompany.app.App server.log
```

### Run with Docker
```bash
mvn clean package
docker build -t log-analyzer:latest .
docker run --rm log-analyzer:latest
```
