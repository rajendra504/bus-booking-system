# Bus Booking System

A full-stack bus ticket booking application built for the myPaisaa assessment. The system allows a bus conductor to book seats, manage bookings, and view an optimized boarding sequence for passengers.

## Tech Stack

Backend: Java 21, Spring Boot 3.5.1, Spring Data JPA, H2 in-memory database, Maven, Bean Validation

Frontend: Angular 20, TypeScript, SCSS, Reactive Forms, HttpClient, standalone components, lazy-loaded routes

## How to Run

### Backend

Make sure Java 21 and Maven are installed.


cd backend
mvn clean install
mvn spring-boot:run


Server starts at http://localhost:8080

H2 Console is available at http://localhost:8080/h2-console
Use JDBC URL jdbc:h2:mem:busbooking, username sa, and leave the password blank.

### Frontend

Make sure Node.js 20 and Angular CLI 20 are installed.


cd frontend/frontend
npm install
ng serve


App runs at http://localhost:4200

Start the backend before opening the frontend.

## What It Does

The booking screen lets a conductor select a travel date, enter a passenger mobile number, and pick seats from an interactive 2x2 bus layout with 15 rows and 60 seats total. A maximum of 6 seats can be booked per mobile number per day. On successful booking a confirmation popup shows the booking ID, date, mobile number, and selected seats.

The boarding list screen takes a travel date and returns all bookings sorted in optimal boarding order. The algorithm sorts passengers back-to-front by row number so passengers seated at the back board first, preventing aisle blocking and minimizing total boarding time.

## Time Taken

Completed in under 5 hours.
