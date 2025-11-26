-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307:4307
-- Generation Time: Jun 17, 2025 at 04:10 AM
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
('Nikita', 'chudel');

-- --------------------------------------------------------

--
-- Table structure for table `driver`
--

CREATE TABLE `driver` (
  `Name` varchar(30) NOT NULL,
  `Age` varchar(10) NOT NULL,
  `Gender` varchar(15) NOT NULL,
  `Car Company` varchar(50) NOT NULL,
  `Car_Name` varchar(20) NOT NULL,
  `Availble` varchar(10) NOT NULL,
  `Location` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `driver`
--

INSERT INTO `driver` (`Name`, `Age`, `Gender`, `Car Company`, `Car_Name`, `Availble`, `Location`) VALUES
('lokesh', '18', 'Male', 'Mhindra', 'Thar', 'Yes', 'Veraval'),
('raju', '25', 'Male', 'maruti suzuki', 'swift', 'Yes', 'bus station'),
('lakhan', '28', 'Male', 'mahindra', 'scorpio', 'Yes', 'bus station'),
('ketan', '22', 'Male', 'mahindra', 'thar', 'Yes', 'bus staion');

-- --------------------------------------------------------

--
-- Table structure for table `employee`
--

CREATE TABLE `employee` (
  `name` varchar(40) NOT NULL,
  `age` varchar(20) NOT NULL,
  `gender` varchar(20) NOT NULL,
  `job` varchar(50) NOT NULL,
  `salary` varchar(20) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `email` varchar(50) NOT NULL,
  `aadher` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employee`
--

INSERT INTO `employee` (`name`, `age`, `gender`, `job`, `salary`, `phone`, `email`, `aadher`) VALUES
('Ravi', '20', 'Male', 'Accountant', '100000', '154512544', 'ravi00@gmail.com', '1245 2567 2233'),
('punit', '20', 'Male', 'Manager', '100000', '926549455', 'punit@gmail.com', '1224 2554 5888'),
('ram', '25', 'Male', 'Manager', '100000', '9265434019', 'ram@gmail.com', '1222 2552 5555'),
('narender', '25', 'Male', 'Manager', '100000', '9574739652', 'narendra@hmail.com', '1244 2554 2565'),
('deepak', '17', 'Male', 'Room service', '20000', '9265434019', 'deepak@gmail.com', '1221 2555 2666'),
('Shivam', '25', 'Male', 'Room service', '20000', '9547586258', 'shivam@gmail.com', '1224 5584 6589');

-- --------------------------------------------------------

--
-- Table structure for table `info`
--

CREATE TABLE `info` (
  `username` varchar(60) NOT NULL,
  `password` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `info`
--

INSERT INTO `info` (`username`, `password`) VALUES
('', ''),
('', ''),
('sunil', 'voodoo');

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
('n9265', 'Availabel', '10000', 'Cleand', 'Double'),
('54555', 'Availabel', '20000', 'Cleand', 'Double'),
('sk9265', 'Availabel', '2000', 'Cleand', 'Double'),
('p9265', 'Availabel', '2000', 'Cleand', 'Double'),
('R9265', 'Availabel', '20000', 'Cleand', 'Double'),
('AC 3654', 'Availabel', '10000', 'Cleand', 'Double'),
('s6548', 'Availabel', '5000', 'Cleand', 'Double');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
