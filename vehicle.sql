-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Nov 07, 2026 at 11:37 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.0.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `vehicle_rental`
--

-- --------------------------------------------------------

--
-- Table structure for table `vehicle`
--

CREATE TABLE `vehicle` (
  `id` int(11) NOT NULL,
  `available` bit(1) NOT NULL,
  `category` varchar(255) NOT NULL,
  `daily_rate` double NOT NULL,
  `make` varchar(255) NOT NULL,
  `model` varchar(255) NOT NULL,
  `model_year` int(11) NOT NULL
) ;

--
-- Dumping data for table `vehicle`
--

INSERT INTO `vehicle` (`id`, `available`, `category`, `daily_rate`, `make`, `model`, `model_year`) VALUES
(1, b'1', 'Sedan', 49.99, 'Toyota', 'Corolla', 2022),
(2, b'1', 'Sedan', 54.99, 'Honda', 'Civic', 2023),
(3, b'0', 'Sedan', 45, 'Hyundai', 'Elantra', 2021),
(4, b'1', 'Sedan', 42.5, 'Nissan', 'Sentra', 2020),
(5, b'1', 'Sedan', 58, 'Mazda', 'Mazda3', 2024),
(6, b'0', 'Sedan', 44, 'Volkswagen', 'Jetta', 2019),
(7, b'1', 'Sedan', 47.5, 'Kia', 'Forte', 2022),
(8, b'1', 'SUV', 89.99, 'Toyota', 'RAV4', 2023),
(9, b'0', 'SUV', 85, 'Honda', 'CR-V', 2022),
(10, b'1', 'SUV', 78, 'Ford', 'Escape', 2021),
(11, b'1', 'SUV', 92.5, 'Hyundai', 'Tucson', 2024),
(12, b'1', 'SUV', 75, 'Subaru', 'Forester', 2020),
(13, b'0', 'SUV', 80, 'Chevrolet', 'Equinox', 2022),
(14, b'1', 'SUV', 72, 'Jeep', 'Cherokee', 2019),
(15, b'1', 'SUV', 95, 'Mazda', 'CX-5', 2023),
(16, b'1', 'SUV', 79.5, 'Kia', 'Sportage', 2021),
(17, b'1', 'Hatchback', 38, 'Toyota', 'Yaris', 2021),
(18, b'1', 'Hatchback', 36.5, 'Honda', 'Fit', 2020),
(19, b'0', 'Hatchback', 55, 'Volkswagen', 'Golf', 2022),
(20, b'1', 'Hatchback', 35, 'Hyundai', 'Accent', 2019),
(21, b'1', 'Hatchback', 48, 'Mazda', 'Mazda2', 2023),
(22, b'0', 'Hatchback', 34, 'Ford', 'Fiesta', 2018),
(23, b'1', 'Hatchback', 40, 'Kia', 'Rio', 2022),
(24, b'1', 'Van', 110, 'Ford', 'Transit', 2022),
(25, b'1', 'Van', 95, 'Dodge', 'Grand Caravan', 2020),
(26, b'0', 'Van', 120, 'Chrysler', 'Pacifica', 2023),
(27, b'1', 'Van', 125, 'Toyota', 'Sienna', 2024),
(28, b'1', 'Van', 105, 'Honda', 'Odyssey', 2021),
(29, b'1', 'Van', 150, 'Mercedes-Benz', 'Sprinter', 2022),
(30, b'0', 'Van', 115, 'Kia', 'Carnival', 2023);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `vehicle`
--
ALTER TABLE `vehicle`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `vehicle`
--
ALTER TABLE `vehicle`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
