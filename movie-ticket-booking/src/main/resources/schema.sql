-- Create database
CREATE DATABASE IF NOT EXISTS movie_db;
USE movie_db;

-- Create user table
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER'
);

-- Create theatre table
CREATE TABLE IF NOT EXISTS theatre (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(200) NOT NULL
);

-- Create movie table
CREATE TABLE IF NOT EXISTS movie (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    genre VARCHAR(50) NOT NULL,
    theatre_id BIGINT NOT NULL,
    FOREIGN KEY (theatre_id) REFERENCES theatre(id) ON DELETE CASCADE
);

-- Create seat table
CREATE TABLE IF NOT EXISTS seat (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    seat_number VARCHAR(10) NOT NULL,
    is_booked BOOLEAN DEFAULT FALSE,
    movie_id BIGINT NOT NULL,
    FOREIGN KEY (movie_id) REFERENCES movie(id) ON DELETE CASCADE
);

-- Create booking table
CREATE TABLE IF NOT EXISTS booking (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    seat_id BIGINT NOT NULL,
    booking_time DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (seat_id) REFERENCES seat(id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO theatre (name, location) VALUES 
('Cineplex Downtown', '123 Main Street, Downtown'),
('Mega Theatre', '456 Oak Avenue, Uptown'),
('Star Cinema', '789 Pine Road, Midtown');

INSERT INTO movie (title, genre, theatre_id) VALUES 
('The Avengers', 'Action', 1),
('Inception', 'Sci-Fi', 1),
('Titanic', 'Romance', 2),
('The Dark Knight', 'Action', 2),
('Interstellar', 'Sci-Fi', 3);

INSERT INTO seat (seat_number, movie_id) VALUES 
('A1', 1), ('A2', 1), ('A3', 1), ('A4', 1), ('A5', 1),
('B1', 1), ('B2', 1), ('B3', 1), ('B4', 1), ('B5', 1),
('A1', 2), ('A2', 2), ('A3', 2), ('A4', 2), ('A5', 2),
('B1', 2), ('B2', 2), ('B3', 2), ('B4', 2), ('B5', 2),
('A1', 3), ('A2', 3), ('A3', 3), ('A4', 3), ('A5', 3),
('B1', 3), ('B2', 3), ('B3', 3), ('B4', 3), ('B5', 3),
('A1', 4), ('A2', 4), ('A3', 4), ('A4', 4), ('A5', 4),
('B1', 4), ('B2', 4), ('B3', 4), ('B4', 4), ('B5', 4),
('A1', 5), ('A2', 5), ('A3', 5), ('A4', 5), ('A5', 5),
('B1', 5), ('B2', 5), ('B3', 5), ('B4', 5), ('B5', 5);
