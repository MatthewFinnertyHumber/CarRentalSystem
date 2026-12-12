# CPAN 228 Group 5 – Car Rental Management System
Yasser Geelle and Matthew Finnerty

## Run locally
Install Java 21 and MySQL Server 8 (not Oracle Live SQL). Execute vehicle.sql in MySQL Workbench. Set your MySQL username and password in application.properties. Open the project in IntelliJ and run VehiclerentalApplication, or use `mvnw.cmd spring-boot:run` on Windows. Open http://localhost:8080/vehicles.

## Changes added to Matthew's project
Admin inventory add/edit/delete, date availability filtering, REST endpoints, JDBC fleet summary, responsive CSS, JavaScript confirmation, transactional booking protection and complete schema. Existing fleet search, pagination, booking and history are retained. Admin is a demonstration page without authentication; vehicles with bookings cannot be deleted to preserve history.

## Screenshot checklist (capture after running)
1. Fleet and brand/type search.
2. Date availability search.
3. Reservation form and successful booking in history.
4. Attempt overlapping booking and capture rejection.
5. Admin add, edit and delete a vehicle without bookings.
6. Open /api/summary and /api/vehicles to show JSON.
Expected initial fleet: 30 vehicles, 22 enabled. Toyota Corolla at $49.99/day costs $149.97 for three inclusive days. These are expected results, not live test evidence.

## GitHub
Apply the supplied patch from the root of Matthew's repository, on a new branch. Review the changes before committing. Do not commit database passwords, target or IDE files. AI assisted with the added implementation; review and test it before submission.
