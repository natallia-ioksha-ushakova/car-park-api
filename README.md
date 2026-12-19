## How to set up and run the application

### Prerequisites

Make sure you have installed:

- **Java JDK 25 or later** (depending on the project's Java version).

You can verify your Java installation by running:

```bash
java -version
```

The project uses **Maven Wrapper**, which automatically downloads and uses the required Maven version. No separate Maven installation is needed.


## Run the application

1. **Clone the repository:**

   ```bash
   git clone <repository-url>
   ```

2. **Navigate to the project directory:**

   ```bash
   cd <project-directory>
   ```

3. **Verify Maven Wrapper:**

    - **Linux / macOS:**
      ```bash
      ./mvnw -version
      ```

    - **Windows:**
      ```bash
      .\mvnw.cmd -version
      ```

4. **Build the application:**

    - **Linux / macOS:**
      ```bash
      ./mvnw clean install
      ```

    - **Windows:**
      ```bash
      .\mvnw.cmd clean install
      ```

5. **Run the application:**

    - **Linux / macOS:**
      ```bash
      ./mvnw spring-boot:run
      ```

    - **Windows:**
      ```bash
      .\mvnw.cmd spring-boot:run
      ```

The application will start using the default Spring profile and configuration.

## Run tests

To execute the unit and integration tests:

- **Linux / macOS:**
  ```bash
  ./mvnw test
  ```

- **Windows:**
  ```bash
  .\mvnw.cmd test
  ```

### API Endpoints

The application exposes the following REST endpoints.

1. Get Parking Availability

GET /parking

Returns the current number of available and occupied parking spaces.
Request parameters: None
Request body: None
Response: 200 OK

{
"availableSpaces": 10,
"occupiedSpaces": 5
}

2. Park a Vehicle

POST /parking
Parks a vehicle in the first available parking space and returns its registration number, assigned space number, and parking entry time.
Request parameters: None
Request body:
     ```json
    {
    "vehicleReg": "AB12CDE",
    "vehicleType": 1
    }
      ```

Response: 200 OK
  ```json
    {
    "vehicleReg": "AB12CDE",
    "spaceNumber": 1,
    "timeIn": "2026-12-18T10:00:00"
    }
  ```

3. Generate a Parking Bill

POST /parking/bill
Removes the vehicle from the car park, releases its parking space, and calculates the final parking charge based on the parking duration.
Request parameters: None
Request body:

  ```json
    {
    "vehicleReg": "AB12CDE"
    }
  ```

Response: 200 OK

  ```json
  {
    "billId": "123e4567-e89b-12d3-a456-426614174000",
    "vehicleReg": "AB12CDE",
    "vehicleCharge": 2.50,
    "timeIn": "2026-12-18T10:00:00",
    "timeOut": "2026-12-18T12:30:00"
  }
  ```
  
### Assumptions

- Parking fees are calculated based on the vehicle type and parking duration.
- Vehicle types and their prices are configurable through application.properties.
- Vehicle registration numbers are case-insensitive, and whitespace is ignored.
- Parking entry and exit times are recorded to the nearest second.
- Parking duration is rounded up to the next full minute
- An additional charge is applied for every complete interval of additionalChargeMinutes parked. 
- Parking data is stored in memory and is not persisted after the application is restarted.

- Specific HTTP status codes are used for different business exceptions: 
    - `400 Bad Request` – invalid vehicle type.
    - `404 Not Found` – vehicle is not currently parked.
    - `409 Conflict` – car park is full or the vehicle is already parked.
    - `500 Internal Server Error` – unexpected exceptions.


### Notes and Potential Improvements

Given the instruction to keep the implementation relatively simple, some additional features and improvements were not included in the current scope:

1. Request validation: Additional validation could be introduced for incoming requests, particularly vehicle registration numbers, vehicle vehicleType.

2. Error handling: Error response structure and messages could be standardised, with more detailed validation information where appropriate.

3. Concurrency: Explicit synchronisation mechanisms, such as ReentrantLock or ReadWriteLock, could be considered to protect shared in-memory data when handling concurrent requests.

4. Storage: The suitability of in-memory storage could be reviewed depending on expected request volume and persistence requirements.

5. Time zone: The parking time zone could be explicitly configured rather than relying on the system default.

6. Testing: Integration tests and multithreading tests could be added alongside the existing unit tests.

7. Security: Dependency vulnerability scanning and static code security analysis could be introduced.

8. Project structure: The application could be split into separate Maven modules if there is a requirement to reuse components independently.