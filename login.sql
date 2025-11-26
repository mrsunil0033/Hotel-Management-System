-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3307:4307
-- Generation Time: Aug 04, 2025 at 06:31 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `login`
--

-- --------------------------------------------------------

--
-- Table structure for table `adlogin`
--

CREATE TABLE `adlogin` (
  `Admin_Name` varchar(30) NOT NULL,
  `Password` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `adlogin`
--

INSERT INTO `adlogin` (`Admin_Name`, `Password`) VALUES
('Nikita', 'topper');

-- --------------------------------------------------------

--
-- Table structure for table `customer`
--

CREATE TABLE `customer` (
  `Document` varchar(30) NOT NULL,
  `Number` varchar(30) NOT NULL,
  `Name` varchar(30) NOT NULL,
  `Gender` varchar(20) NOT NULL,
  `Country` varchar(30) NOT NULL,
  `Room` varchar(40) NOT NULL,
  `Check_In_Time` varchar(80) NOT NULL,
  `Deposite` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `customer`
--

INSERT INTO `customer` (`Document`, `Number`, `Name`, `Gender`, `Country`, `Room`, `Check_In_Time`, `Deposite`) VALUES
('Aadhar cart', '1245 5556 2020', 'Naresh', 'Male', 'india', 'sk5642', 'Mon Jul 14 12:51:36 IST 2025', '2000'),
('Aadhar cart', '2654 1254 0007', 'gautam', 'Male', 'India', 'sk0007', 'Mon Jul 14 12:55:03 IST 2025', '10000'),
('Aadhar cart', '2202 5565 2654', 'Rutiik', 'Male', 'India', 'sk0007', 'Mon Jul 14 23:38:04 IST 2025', '5000'),
('Aadhar cart', '1255 2565 6658', 'kishan', 'Male', 'indian', 'sk5642', 'Sat Jul 19 09:21:51 IST 2025', '2000'),
('Aadhar cart', '226665695596', 'hdsjnj', 'Male', 'india', '0007', 'Sat Jul 19 09:27:15 IST 2025', '10000'),
('Aadhar cart', '226665695596', 'hdsjnj', 'Male', 'india', '0007', 'Sat Jul 19 09:27:15 IST 2025', '10000'),
('Aadhar cart', '2654 2554 6658', 'Ravi', 'Male', 'india', '0001', 'Sat Jul 19 09:52:54 IST 2025', '20000'),
('Aadhar cart', '2551 2554 2654', 'gautam', 'Male', 'india', 'Y200', 'Fri Aug 01 09:21:27 IST 2025', '20000');

-- --------------------------------------------------------

--
-- Table structure for table `department`
--

CREATE TABLE `department` (
  `Department` varchar(50) NOT NULL,
  `Budget` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `department`
--

INSERT INTO `department` (`Department`, `Budget`) VALUES
('Office', '50000'),
('Housekeeping', '40000'),
('Food', '80000'),
('Kitchen', '40000'),
('Security', '60000');

-- --------------------------------------------------------

--
-- Table structure for table `driver`
--

CREATE TABLE `driver` (
  `Name` varchar(30) NOT NULL,
  `Age` varchar(20) NOT NULL,
  `Gender` varchar(20) NOT NULL,
  `Car_Company` varchar(50) NOT NULL,
  `Car_Name` varchar(30) NOT NULL,
  `Available` varchar(30) NOT NULL,
  `Location` varchar(80) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `driver`
--

INSERT INTO `driver` (`Name`, `Age`, `Gender`, `Car_Company`, `Car_Name`, `Available`, `Location`) VALUES
('rohit', '52', 'Male', 'mahindra', 'thar', 'Yes', 'veraval'),
('jayraj', '20', 'Male', 'Suzuki', 'Alto', 'Yes', 'BRS'),
('Ram', '20', 'Male', 'kia', 'sonet', 'Yes', 'ARS'),
('gautma', '20', 'Male', 'suzuki', 'alto', 'Yes', 'RST');

-- --------------------------------------------------------

--
-- Table structure for table `employee`
--

CREATE TABLE `employee` (
  `name` varchar(30) NOT NULL,
  `age` varchar(20) NOT NULL,
  `gender` varchar(20) NOT NULL,
  `job` varchar(30) NOT NULL,
  `salary` varchar(30) NOT NULL,
  `phone` varchar(30) NOT NULL,
  `email` varchar(100) NOT NULL,
  `aadhar` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employee`
--

INSERT INTO `employee` (`name`, `age`, `gender`, `job`, `salary`, `phone`, `email`, `aadhar`) VALUES
('Nikita', '22', 'Female', 'Manager', '20000', '96256462', 'Nikta001@gmail.com', '1254 6665 2254'),
('ravi', '20', 'Male', 'Room service', '20000', '9265464019', 'ravi@gmail.com', '1251 2552 6545'),
('keval', '20', 'Male', 'Accountant', '10000', '7016147291', 'keval@gmail.com', '1251 2552 6554'),
('partik', '20', 'Male', 'Room service', '10000', '9265434019', 'partik@gmail.com', '1220 2552 2554'),
('y.v ', '20', 'Male', 'Room service', '20000', '915146555', 'yuvraj@gmail.com', '1252 2552 2525'),
('pk', '20', 'Male', 'Manager', '10000', '545454454', 'pk@gmail.com', '1255 25456 2554');

-- --------------------------------------------------------

--
-- Table structure for table `room`
--

CREATE TABLE `room` (
  `room_number` varchar(30) NOT NULL,
  `availability` varchar(30) NOT NULL,
  `price` varchar(30) NOT NULL,
  `cleanig_status` varchar(40) NOT NULL,
  `bed_type` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `room`
--

INSERT INTO `room` (`room_number`, `availability`, `price`, `cleanig_status`, `bed_type`) VALUES
('n9265', 'occupied', '10000', 'Dirty', 'Double'),
('p3265', 'occupied', '2000', 'Cleand', 'Single'),
('sk5642', 'occupied', '2000', 'Dirty', 'Double'),
('ks2245', 'Available', '5000', 'Cleand', 'Double'),
('p5648', 'Available', '6000', 'Cleand', 'Single'),
('sk0007', 'occupied', '10000', 'Cleand', 'Double'),
('N0065', 'Available', '5000', 'Cleand', 'Single'),
('0007', 'occupied', '10000', 'Cleand', 'Double'),
('0001', 'occupied', '20000', 'Cleand', 'Double'),
('0005', 'Available', '10000', 'Cleand', 'Double'),
('Y200', 'occupied', '20000', 'Cleand', 'Double'),
('Pk007', 'occupied', '20000', 'Cleand', 'Single');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `UserName` varchar(60) NOT NULL,
  `Password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`UserName`, `Password`) VALUES
('sunil', 'voodoo');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
