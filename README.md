# Vehicle Rental Fleet - Assignment 3 (CPAN 228)

Student: Matthew Finnerty

## What it does
A Spring Boot web app that shows vehicle rental records from a MySQL
database. It has pagination, sorting, searching and filtering.

## What you need
- Java 21
- XAMPP, with Apache and MySQL running
- IntelliJ IDEA

## How to set up the database
1. Start Apache and MySQL in XAMPP.
2. Open http://localhost/phpmyadmin
3. Create an empty database called `vehicle_rental`.
4. Run the app once (see below). It creates the `vehicle` table by itself.
5. In phpMyAdmin, click the `vehicle_rental` database, open the SQL tab,
   paste the contents of `vehicle.sql`, and click Go.
   This adds 30 vehicles.

## Database settings
These are in `src/main/resources/application.properties`:
- URL: jdbc:mysql://localhost:3306/vehicle_rental
- Username: root
- Password: (empty)

## How to run
1. Open the project in IntelliJ.
2. Run `VehiclerentalApplication`.
3. Go to http://localhost:8080/vehicles

## Features
- 5, 10 or 20 vehicles per page
- Sort by make, model, category, year or daily rate (ascending or descending)
- Search by make or model
- Filter by category, availability, daily rate range and model year
- All filters work together with sorting and pagination

## AI use
I used AI tools to assist with this assignment,
including explaining concepts, helping structure and write parts of the
code (the filter query, service class and Thymeleaf template), creating
sample data, and checking my work against the brief. I set up the
database, reviewed and corrected the code, and tested the application
myself.