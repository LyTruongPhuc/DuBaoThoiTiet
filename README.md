Weather Demo (Spring Boot)
==========================

Simple demo REST webservice that returns current weather for a given city
by calling OpenWeatherMap's Current Weather API.

Endpoints
---------
GET /api/weather?city={cityName}
- Example: /api/weather?city=Hanoi
- Returns: raw JSON from OpenWeatherMap

Requirements
------------
- Java 17
- Maven

Build & Run
-----------
1. Build:
   mvn -v
   mvn clean package -DskipTests

2. Run:
   java -jar target/weather-demo-0.0.1-SNAPSHOT.jar

Notes
-----
- The OpenWeatherMap API key is already placed in src/main/resources/application.properties.
- You can change it or set an environment variable (not implemented) if you prefer.

Security
--------
- This demo returns the third-party API response directly for simplicity.
- For production, add input validation, rate-limiting, caching, and avoid embedding secrets in source.
