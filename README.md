# Read Me First
The following was discovered as part of building this project:

# Getting Started

### Setting up docker
Refer [DOCKER.md](./DOCKER.md)

### Running application

Run below command to generate classes from avro specification
```
./gradlew build
```

Run below command to start the springboot application

```
./gradlew bootRun
```

Publish message using curl command

```
curl -X POST http://localhost:8080/api/messages \
  -H "Content-Type: application/json" \
  -d '{"userId": "user-1", "action": "Create"}'
```

### Reference Documentation
For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/4.2.0/gradle-plugin)
* [Spring for Apache Kafka](https://docs.spring.io/spring-boot/4.2.0/reference/messaging/kafka.html)

### Additional Links
These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

