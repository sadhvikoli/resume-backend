# Resume Backend

Backend service for managing resume and portfolio data.

## Tech Stack
- Java 21
- Dropwizard
- JDBI
- MySQL
- Redis
- JWT Authentication

## Features
- Secure admin APIs
- Public resume APIs
- Redis caching for fast reads
- Clean service & DAO architecture

## Run Locally
```bash
mvn clean package
java -jar target/resume-backend.jar server config.yml
