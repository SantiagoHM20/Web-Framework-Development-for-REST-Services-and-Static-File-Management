# Web Framework Development for REST Services and Static File Management

MyFramework: Mini Web Framework in Java 17+ built from scratch over TCP sockets (`ServerSocket`/`Socket`) with manual HTTP parsing, REST route registration using lambdas, and static file serving.

## Getting Started

These instructions get you a local copy of the project running for development and testing. The framework is designed as an educational but production-oriented base for understanding client-server architecture, distributed application boundaries, and HTTP over TCP.

## Prerequisites

What you need installed:

- Java 17 or higher
- Maven 3.9+
- Terminal with `curl` (optional, for quick API checks)

Verify installation:

```bash
java -version
mvn -version
curl --version
```

## Installing

A step-by-step sequence to prepare the environment.

Say what the step will be:

1) Compile and package the project.

Give the example:

```bash
mvn clean package
```

And repeat:

2) Start the framework application.

```bash
mvn exec:java
```

3) Verify the server is available.

```bash
curl "http://localhost:8080/App/pi"
```

Until finished, here is a quick demo:

```bash
curl "http://localhost:8080/App/hello?name=Pedro"
curl "http://localhost:8080/index.html"
```

Expected output examples:

- `/App/pi` returns a numeric value of PI.
- `/App/hello?name=Pedro` returns `Hello Pedro`.
- `/index.html` returns static content from `src/main/resources/webroot`.

## Running the tests

Run all automated tests:

```bash
mvn test
```

### Break down into end to end tests

This project currently focuses on fast unit-level verification for core HTTP framework behavior (request parsing, routing, static resolution). Lightweight manual end-to-end checks are done with `curl` against the running server.

Give an example:

```bash
mvn exec:java
curl "http://localhost:8080/App/hello?name=Ana"
```

### And coding style tests

Style checks are enforced through code review and consistent Java conventions in this repository. No dedicated Checkstyle/Spotless plugin is configured yet.

Give an example (compile gate):

```bash
mvn -B clean test
```

## Deployment

For live deployment:

1. Build artifact: `mvn clean package`
2. Run on target host with Java 17+: `mvn exec:java` or packaged execution strategy of your preference.
3. Expose TCP port `8080` (or set custom port through framework API in code).
4. Place static assets under `src/main/resources/webroot` before packaging.

Additional notes:

- Current server model is sequential (one request at a time), intentionally kept simple and extensible for future concurrency.
- Suitable for educational labs, prototypes, and architecture demonstrations.

## Built With

- Java 17 standard libraries (`java.net`, `java.io`) - networking and HTTP handling
- Maven - dependency management and build lifecycle
- JUnit 5 - automated unit testing

## Authors

- * **Santiago Hurtado Martínez** - [SantiagoHM20](https://github.com/SantiagoHM20)

## Acknowledgments

- Oracle Java Networking tutorials (conceptual foundations)
- Academic inspiration from client-server and distributed systems coursework
- Community best practices for micro-framework design over raw sockets
