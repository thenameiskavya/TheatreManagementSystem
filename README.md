# Theatre Management System 
Theatre Ticket Booking Management System (Spring Boot REST API)
A Theatre Ticket Booking Management System developed using Java, Spring Boot, Spring Data JPA, MySQL, and an HTML/CSS/JavaScript frontend. The application allows users to manage theatre ticket bookings through a web interface and REST API.

The project follows a layered architecture:

MySQL → Spring Data JPA → Service Layer → REST Controller → HTML/JavaScript Frontend
Table of Contents
- Project Overview
- Features
- Technology Stack
- Application Architecture
- Database Design
- Requirements
- Project Setup
- Configuration
- Running the Application
- Frontend Access
- REST API Endpoints
- Sample Booking Request
- Testing with Postman
- Booking Amount Calculation
- Troubleshooting
- Future Enhancements
Project Overview
The purpose of this project is to simplify theatre ticket booking and booking management. Users can enter customer and movie details, select a show date and time, book seats, and view booking information.

The backend is developed using Spring Boot REST APIs. Spring Data JPA communicates with the MySQL database, while the frontend uses HTML and JavaScript to interact with the backend.
Features
- Create a new theatre ticket booking.
- View booking records.
- View booking details.
- Update booking information.
- Cancel a booking.
- Search or generate booking reports using the available API endpoints.
- Calculate the total booking amount on the server.
- Store booking information in a MySQL database.
- Access booking functionality through an HTML/JavaScript frontend.
- Test REST API operations using Postman.
The exact operations and request formats supported by the project are documented in postman-requests.md.

Technology Stack
Technology	Purpose
Java (JDK 17+)	Backend programming
Spring Boot	Application development
Spring Web	REST API development
Spring Data JPA	Database access
Hibernate	Object-relational mapping
MySQL 8+	Relational database
HTML	Frontend structure
CSS	Frontend styling
JavaScript	Frontend interaction and API calls
Maven 3.8+	Build and dependency management
Postman	REST API testing


Application Architecture
The application is organized into layers. Each layer has a separate responsibility.
HTML / JavaScript Frontend
           |
           v
     REST Controller
           |
           v
      Service Layer
           |
           v
 Spring Data JPA Repository
           |
           v
       MySQL Database
Layer Description
1. Database Layer (MySQL): Stores theatre booking records.
2. Persistence Layer (Spring Data JPA): Performs database operations through repository interfaces.
3. Service Layer: Contains booking-related business logic, including total amount calculation.
4. REST Controller Layer: Receives HTTP requests and returns API responses.
5. Frontend Layer (HTML/JavaScript): Provides the user interface and communicates with the REST API.
Database Design
The project uses MySQL 8 or later.
- Database/table creation: Use the supplied schema.sql file.
- Database configuration: Set the connection details in src/main/resources/application.properties.
TheatreBookings Table
The booking table is designed to store the details of each ticket booking.
Column	Description
BookingID	Unique booking identifier
CustomerName	Name of the customer
MovieName	Selected movie
ShowDate	Date of the show
ShowTime	Time of the show
SeatsBooked	Number of seats booked
TotalAmount	Total booking amount


For the exact SQL data types, constraints, and table definition, refer to schema.sql.
Requirements
Install the following software:
- JDK 17 or later
- Apache Maven 3.8 or later
- MySQL 8 or later
- MySQL Workbench (recommended)
- An IDE or editor such as IntelliJ IDEA, Spring Tool Suite (STS), Eclipse, or Visual Studio Code
- Postman (optional, for API testing)
Check the Java and Maven installations:
java -version
mvn -version
Project Setup
Step 1: Download or Clone the Project
Download the project ZIP file and extract it, or clone the Git repository:
git clone <YOUR_GITHUB_REPOSITORY_URL>
Open the extracted project folder in your IDE or terminal.
Step 2: Create the MySQL Database and Table
1. Start the MySQL server.
2. Open MySQL Workbench.
3. Open the schema.sql file from the project.
4. Execute the SQL script.
Alternatively, run the script from a terminal:
mysql -u root -p < schema.sql
Enter your MySQL root password when prompted.
Step 3: Configure the Database Connection
Open:
src/main/resources/application.properties
Set the MySQL connection URL, username, and password to match your local MySQL configuration.

Example:
spring.datasource.url=jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
Use the database name created by schema.sql. Keep the other project properties in the file unless you need to change them.
Configuration
MySQL Configuration
Update the following values in application.properties:
Property	Description
spring.datasource.url	MySQL database connection URL
spring.datasource.username	MySQL username
spring.datasource.password	MySQL password


Do not upload your real database password or other credentials to a public GitHub repository.
Price per Seat
The default price per seat is configured using:
theatre.unit-price=250.00
Change 250.00 if you want to use a different default ticket price.
Running the Application
Option 1: Run Using the Terminal
1. Open a terminal in the main project folder (the folder containing pom.xml).
2. Confirm that MySQL is running.
3. Confirm that schema.sql has been executed.
4. Confirm that application.properties contains the correct database credentials.
5. Run:
mvn spring-boot:run
Maven will download the required dependencies and start the Spring Boot application.
Option 2: Run Using an IDE
1. Open IntelliJ IDEA, Spring Tool Suite, Eclipse, or Visual Studio Code.
2. Import or open the project as a Maven project.
3. Wait for Maven dependencies to load.
4. Locate BookingApplication.java.
5. Run BookingApplication as a Java application.
Check the console for a successful Spring Boot startup message.
Frontend Access
After the application starts, open the following address in your browser:

http://localhost:8080/


API test requests (Postman)


Base URL: http://localhost:8080/api/v1/theatre-bookings

Operation   	Method	                    URL	                                      Expected

Add	           POST	     /api/v1/theatre-bookings	                                          201
List	           GET	     /api/v1/theatre-bookings	                                          200
Get by id	           GET	     / api/v1/theatre-bookings/1	                                          200
Update	           PUT	     /api/v1/theatre-bookings/1	                                          200
Cancel	           DELETE	     /api/v1/theatre-bookings/1	                                          204
Report date	GET	     /api/v1/theatre-bookings/reports/date?showDate=2026-12-05             200
Report movie	GET	     /api/v1/theatre-bookings/reports/movie?movieName=leo	         200
Report customer	GET	     /api/v1/theatre-bookings/reports/customer?customerName=rahul	         200

Sample body for POST / PUT:

{
  "customerName": "Rahul",
  "movieName": "Leo",
  "showDate": "2026-12-05",
  "showTime": "06:30 PM",
  "seatsBooked": 3
}

Response has totalAmount = 750.00 (3 x 250).

Negative tests (expect 400): seatsBooked = 0, showTime = "25:99", missing customerName. Not found (expect 404): GET /api/v1/theatre-bookings/9999



Negative tests (expect 400): seatsBooked = 0, showTime = "25:99", missing customerName. Not found (expect 404): GET /api/v1/theatre-bookings/9999
The frontend communicates with the Spring Boot REST API to perform the booking operations supported by the application.
REST API Endpoints
The REST API provides the backend operations for managing theatre bookings.

For the exact base URL, HTTP methods, endpoint paths, query parameters, and request bodies, refer to:
postman-requests.md
Use that file as the API reference when testing the application. The endpoint paths are intentionally not duplicated here so that this README stays consistent with the actual Postman request documentation.
Sample Booking Request
The following is an illustrative example of the booking information a client may submit. Confirm the exact JSON property names and endpoint in postman-requests.md before using it.
{
  "customerName": "Rahul",
  "movieName": "Leo",
  "showDate": "2026-12-10",
  "showTime": "06:30 PM",
  "seatsBooked": 2
}
Testing with Postman
Postman can be used to test the REST API independently of the frontend.
1. Start the Spring Boot application.
2. Open Postman.
3. Refer to postman-requests.md for the API request URLs, HTTP methods, headers, and sample request bodies.
4. Send the requests and inspect the responses.
5. Verify that the booking records are saved or updated in MySQL.
Booking Amount Calculation
The total booking amount is calculated on the server.

Formula:
TotalAmount = SeatsBooked × UnitPrice
- SeatsBooked is the number of seats selected by the customer.
- UnitPrice is the price for one seat.
- The unit price can be supplied through the form.
- The default unit price is configured through theatre.unit-price in application.properties (default: 250.00).
Example:

If the customer books 2 seats at 250.00 per seat:
TotalAmount = 2 × 250.00
TotalAmount = 500.00
The backend calculates the total amount rather than relying on the frontend's displayed value.
Troubleshooting
1. Database Connection Failed
- Confirm that the MySQL server is running.
- Check the database name in the connection URL.
- Verify the MySQL username and password.
- Confirm that the database and table have been created using schema.sql.
2. Port 8080 Is Already in Use
Another application may already be using port 8080. Stop that application or change the server port in application.properties, if the project configuration supports it.
3. Maven Dependencies Are Not Loading
Run:
mvn clean install
Then try starting the application again:
mvn spring-boot:run
4. Frontend Page Does Not Open
- Confirm that the Spring Boot application started successfully.
- Check the application port.
- Open http://localhost:8080/ in the browser.
- Check the application console for errors.
5. API Request Fails
- Confirm that the application is running.
- Check the HTTP method and endpoint.
- Verify the JSON request body.
- Compare the request with the examples in postman-requests.md.
Future Enhancements
Possible improvements include:
- User registration and login.
- Role-based access for administrators and customers.
- Dynamic movie and show-time management.
- Seat availability and seat selection.
- Online payment integration.
- Booking confirmation and ticket generation.
- Email or SMS booking notifications.
- Booking history and advanced reports.
Project Files
File or Folder	Description
pom.xml	Maven dependencies and build configuration
schema.sql	MySQL database and table creation script
postman-requests.md	REST API request documentation
src/main/java/	Java backend source code
src/main/resources/application.properties	Application and database configuration
src/main/resources/static/	Static frontend resources, if included


Author
Github Repository:
https://github.com/thenameiskavya/TheatreManagementSystem

Live Website:

https://theatremanagementsystem-production-b56df431.up.railway.app/

Theatre Ticket Booking Management System
Developed as a Java Spring Boot REST API project using MySQL and an HTML/JavaScript frontend.


<img width="1777" height="757" alt="Screenshot 2026-12-03 153844" src="https://github.com/user-attachments/assets/c134f7ef-acfd-47f3-9b7d-266d6f3fc258" />  

<img width="1760" height="898" alt="Screenshot 2026-12-03 153906" src="https://github.com/user-attachments/assets/d2faaff6-431e-4f80-b2da-335fdb3b9476" />  

<img width="1870" height="590" alt="Screenshot 2026-12-03 153803" src="https://github.com/user-attachments/assets/1a97a8f0-e18f-410e-b243-1c8951ee5204" />  

<img width="1892" height="885" alt="Screenshot 2026-12-03 153727" src="https://github.com/user-attachments/assets/c3a53a16-2fbf-490b-891c-

