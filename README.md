## How to set up and run the application

### Prerequisites

Make sure you have installed:

- **Java JDK 25 or later** (depending on the project's Java version).
- **Apache Maven 4.2.0 or later**.

You can verify your installations by running:

```bash
java -version
mvn -version
```

### Run the application

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate to the project directory:

```bash
cd <project-directory>
```

3. Build the application:

```bash
mvn clean install
```

4. Run the application:

```bash
mvn spring-boot:run
```

The application will start using the default Spring profile and configuration.

### Run tests

To execute the unit and integration tests, run:

```bash
mvn test
```
### Assumptions

- Parking fees are calculated based on the vehicle type and parking duration.

- Vehicle types and their prices are configurable through application.properties.

- Vehicle registration numbers are case-insensitive, and whitespace is ignored.

- Parking entry and exit times are recorded to the nearest second.

- Parking data is stored in memory and is not persisted after the application is restarted.

- Specific HTTP status codes are used for different business exceptions: 
    - `400 Bad Request` – invalid vehicle type.
    - `404 Not Found` – vehicle is not currently parked.
    - `409 Conflict` – car park is full or the vehicle is already parked.
    - `500 Internal Server Error` – unexpected exceptions.


### Notes and Potential Improvements

1. Given the instruction to keep the implementation relatively simple, some additional features and improvements were not included in the current scope:

2. Request validation: Additional validation could be introduced for incoming requests, particularly vehicle registration numbers.

3. Error handling: Error response structure and messages could be standardised, with more detailed validation information where appropriate.

4. Concurrency: Explicit synchronisation mechanisms, such as ReentrantLock or ReadWriteLock, could be considered to protect shared in-memory data when handling concurrent requests.

5. Storage: The suitability of in-memory storage could be reviewed depending on expected request volume and persistence requirements.

6. Time zone: The parking time zone could be explicitly configured rather than relying on the system default.

7. Testing: Integration tests and multithreading tests could be added alongside the existing unit tests.

8. Security: Dependency vulnerability scanning and static code security analysis could be introduced.

9. Project structure: The application could be split into separate Maven modules if there is a requirement to reuse components independently.

10. Build tools: Maven Wrapper could be included to ensure a consistent Maven version across different development environments.