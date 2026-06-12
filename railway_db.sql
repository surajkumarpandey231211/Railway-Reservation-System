CREATE DATABASE railway_db;

USE railway_db;

CREATE TABLE trains(
    train_id INT PRIMARY KEY,
    train_name VARCHAR(50),
    source VARCHAR(50),
    destination VARCHAR(50)
);

CREATE TABLE passengers(
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(50),
    age INT,
    train_id INT,
    FOREIGN KEY(train_id) REFERENCES trains(train_id)
);