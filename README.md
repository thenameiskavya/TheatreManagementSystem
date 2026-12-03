# Theatre Ticket Booking Management System (Spring Boot REST API)

Layers: MySQL -> Spring Data JPA -> Service -> REST Controller -> HTML/JS frontend.

## Requirements
JDK 17+, Maven 3.8+, MySQL 8+

## Run
1. Create the database/table: run `schema.sql` in MySQL Workbench (or `mysql -u root -p < schema.sql`).
2. Edit `src/main/resources/application.properties` and set your MySQL password.
3. Start the app:
   ```
   mvn spring-boot:run
   ```
   (or import the folder in IntelliJ / STS / VS Code as a Maven project and run `BookingApplication`)
4. Open the frontend: http://localhost:8080/
5. Test the API with Postman using `postman-requests.md`.

## Configuration
Price per seat: `theatre.unit-price` in application.properties (default 250.00).
TotalAmount = SeatsBooked x UnitPrice, calculated on the server (UnitPrice comes from the form; default in application.properties).

## Endpoints
See `postman-requests.md`.
