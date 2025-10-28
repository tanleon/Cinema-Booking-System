# Cineplex ABC - Movie Ticket Booking System

A comprehensive Java-based movie ticket booking system for Cineplex ABC that handles user authentication, showtime management, seat booking, and payment processing with dynamic pricing based on various categories.

## Table of Contents
- [Overview](#overview)
- [Features](#features)
- [System Architecture](#system-architecture)
- [Installation](#installation)
- [Usage](#usage)
- [Class Documentation](#class-documentation)
- [Testing](#testing)
- [File Formats](#file-formats)
- [Pricing Rules](#pricing-rules)

## Overview

Cineplex ABC Movie Ticket Booking System is a Java application that allows users to:
- Search for movies and available showtimes
- Book tickets for different user categories (Adult, Student, Senior, Children, OKU)
- Calculate dynamic pricing based on showtime categories and user types
- Process payments and manage seat availability
- Handle cancellations and email notifications

## Features

- **User Management**: Member registration with age-based category assignment
- **Movie Catalog**: Support for Normal, 3D, and IMAX movie categories
- **Dynamic Pricing**: Complex pricing rules based on:
  - User category (Adult, Student, Senior, Children, OKU)
  - Showtime category (Weekday, Wednesday, Weekend, Public Holidays)
  - Time of day
  - Movie type (Normal, 3D, IMAX)
- **Seat Management**: Real-time seat availability tracking
- **Payment Processing**: Support for multiple payment methods
- **Email Notifications**: Booking confirmations and payment status updates
- **Comprehensive Testing**: JUnit tests with parameterized test data

## System Architecture

### Core Classes

1. **Booking** - Manages ticket bookings, pricing calculations, and payment processing
2. **CinemaHall** - Handles seat management and availability status
3. **Showtime** - Manages movie showtimes and category determination
4. **Member** - Stores user information and calculates age-based categories
5. **Movie** - Represents movie entities with categories
6. **Payment** - Processes payments and updates booking status
7. **UI** - Command-line interface for user interactions

### Key Interfaces
- **PaymentProcessor** - Defines contract for payment processing implementations

## Installation

### Prerequisites
- Java JDK 8 or higher
- JUnit 4
- JUnitParams
- Mockito (for integration tests)

### Setup
1. Clone the repository
2. Compile all Java files in the `CineplexABC` package
3. Ensure test data files are in the project root directory
4. Run the application using `UI.main()`

## Usage

### Running the Application
1. Execute the `UI` class
2. Login with registered email from `members.txt`
3. Search for available movies
4. Select showtime and ticket quantities
5. Proceed with payment
6. Receive email confirmation

### Example Session
```
Cineplex ABC: Movie ticket booking system
Enter your email to login: john@gmail.com
Enter movie name to search: Avatar
Available showtimes for Avatar (Normal):
1. 2024-08-26 12:00 Hall: 1 Available Seats: 120
2. 2024-08-26 14:00 Hall: 2 Available Seats: 120
Select a showtime (1-2): 1
Enter number of Adult tickets: 2
Enter number of Student tickets: 1
Total tickets: 3
Total price: RM27.00
Do you want to proceed with payment (yes/no)? yes
```

## Class Documentation

### Booking Class
**Responsibilities**: Ticket booking management, price calculation, payment processing
**Key Methods**:
- `calculatePrice()` - Computes individual ticket price
- `calculateTotalPrice()` - Calculates total booking cost
- `processPayment()` - Handles payment transactions
- `cancelBooking()` - Releases seats and updates status

### CinemaHall Class
**Responsibilities**: Seat inventory management, status tracking
**Key Methods**:
- `bookSeats()` - Reserve seats for booking
- `releaseSeats()` - Free up seats on cancellation
- `updateStatus()` - Update hall availability status

### Showtime Class
**Responsibilities**: Showtime management, category determination
**Key Methods**:
- `determineShowtimeCategory()` - Classifies showtime based on date
- `isPublicHoliday()` - Checks if date is a public holiday

### Member Class
**Responsibilities**: User information management
**Key Methods**:
- `getAge()` - Calculates member's age from birthdate

## Testing

### Test Structure
The project includes comprehensive unit and integration tests:

- **BookingTest** - Tests price calculation and booking logic
- **CinemaHallTest** - Tests seat management and status updates
- **ShowtimeTest** - Tests showtime categorization
- **CinemaIntegrationTest** - End-to-end integration tests

### Running Tests
Execute test classes using JUnit runner. Tests use parameterized data from text files:

- `calculatePriceTestData.txt` - Individual ticket pricing scenarios
- `calculateTotalPriceTestData.txt` - Total booking price calculations
- `statusTestData.txt` - Cinema hall status scenarios
- `showtimeCategoryTestData.txt` - Showtime classification tests

### Test Data Files
Test data is organized in CSV format with expected results and edge cases including exception scenarios.

## File Formats

### members.txt
```
email, birthdate (YYYY-MM-DD), category
john@gmail.com,1990-05-12,Adult
jane@gmail.com,1985-09-23,OKU
```

### movies.txt
```
movieName, category (Normal/3D/IMAX)
Avatar,Normal
Batman,3D
```

### showtimes.txt
```
movieName, date (YYYY-MM-DD), time (HH:MM), hallNumber, totalSeats
Avatar,2024-08-26,12:00,1,120
```

## Pricing Rules

### Base Pricing Structure
- **Normal Price**: RM10.00
- **3D/IMAX Surcharge**: +RM4.00
- **Weekend/Public Holiday Surcharge**: +RM2.00

### User Category Discounts
- **Adult**: Standard pricing
- **Student**: RM9.00 before 6pm, standard after
- **Senior**: RM9.00 standard, RM8.00 on Wednesdays
- **Children**: RM9.00 standard, RM8.00 on Wednesdays
- **OKU**: 5% discount on all tickets

### Special Day Pricing
- **Wednesday**: RM8.00 for all categories
- **Weekday before 1pm**: RM9.00
- **Public Holidays**: Weekend pricing rules apply

### Example Calculations
- Adult, Weekend, 3D: RM10.00 + RM2.00 + RM4.00 = RM16.00
- Student, Weekday 2pm, Normal: RM10.00
- OKU, Wednesday, Normal: RM8.00 × 0.95 = RM7.60

## Error Handling
- Input validation for all user inputs
- Exception handling for file operations
- Seat availability checks
- Payment failure scenarios
- Comprehensive error messages

## Limitations and Future Enhancements
- Current implementation uses file-based storage
- Email notifications are simulated with stubs
- Payment processing uses simplified logic
- No persistent database integration
- Single-threaded command-line interface

This system provides a robust foundation for movie ticket booking with extensible architecture for future enhancements.
