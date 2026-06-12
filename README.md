# Railway Reservation System

## Overview

Railway Reservation System is a Java-based console application developed using JDBC and MySQL. The project allows users to manage train information and passenger reservations through a menu-driven interface.

This project demonstrates Core Java, Object-Oriented Programming (OOP), JDBC Connectivity, MySQL Database Operations, and CRUD functionality.

## Features

* Add Train Details
* View Available Trains
* Book Train Tickets
* View Passenger Details
* MySQL Database Integration
* JDBC Connectivity
* Menu-Driven Console Application

## Technologies Used

* Java
* JDBC
* MySQL
* VS Code
* MySQL Connector/J
* Git & GitHub

## Project Structure

RailwayReservationSystem

├── lib

│   └── mysql-connector-j-9.7.0.jar

├── src

│   ├── model

│   │   ├── Train.java

│   │   └── Passenger.java

│   │

│   ├── dao

│   │   ├── TrainDAO.java

│   │   └── PassengerDAO.java

│   │

│   ├── util

│   │   └── DBConnection.java

│   │

│   └── main

│       └── RailwayReservationSystem.java

│

└── railway_db.sql

## Database Setup

```sql
CREATE DATABASE railway_db;

USE railway_db;

CREATE TABLE trains(
    train_id INT PRIMARY KEY,
    train_name VARCHAR(50),
    source_station VARCHAR(50),
    destination_station VARCHAR(50)
);

CREATE TABLE passengers(
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(50),
    age INT,
    train_id INT,
    FOREIGN KEY(train_id) REFERENCES trains(train_id)
);
```

## How to Run

### Compile

```bash
javac -cp "lib/mysql-connector-j-9.7.0.jar" -d bin src/model/*.java src/util/*.java src/dao/*.java src/main/*.java
```

### Run

```bash
java -cp "bin;lib/mysql-connector-j-9.7.0.jar" main.RailwayReservationSystem
```

## Sample Output

```text
===== RAILWAY RESERVATION SYSTEM =====

1. Add Train
2. View Trains
3. Book Ticket
4. View Passengers
5. Exit

Enter Choice: 1

Train ID: 101
Train Name: Rajdhani Express
Source: Delhi
Destination: Mumbai

Train Added Successfully
```

### View Trains

```text
101 Rajdhani Express Delhi Mumbai
102 Shatabdi Express Delhi Lucknow
```

### Book Ticket

```text
Passenger ID: 1
Passenger Name: Suraj Pandey
Age: 22
Train ID: 101

Ticket Booked Successfully
```

### View Passengers

```text
1 Suraj Pandey 22 Rajdhani Express
```

## Concepts Covered

* Java Classes and Objects
* Constructors
* Encapsulation
* JDBC Connectivity
* MySQL Database
* CRUD Operations
* Foreign Keys
* SQL JOIN Queries
* Exception Handling
* Package Structure
* Menu-Driven Programming

## Learning Outcomes

Through this project, I learned:

* Core Java Development
* JDBC and Database Connectivity
* SQL Queries and Relationships
* Object-Oriented Programming
* Git and GitHub Project Management
* Debugging Real-World Java Errors

## Future Enhancements

* PNR Number Generation
* Seat Availability Tracking
* Ticket Cancellation
* Train Search Feature
* Admin Login System
* Passenger Search by ID
* GUI using Java Swing

Skills: Java | JDBC | MySQL | Git | GitHub
