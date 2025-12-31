-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 18, 2025 at 05:21 AM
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
-- Database: `restaurant`
--

-- --------------------------------------------------------

--
-- Table structure for table `items`
--

CREATE TABLE `items` (
  `id` int(10) NOT NULL,
  `name` varchar(20) NOT NULL,
  `price` int(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `items`
--

INSERT INTO `items` (`id`, `name`, `price`) VALUES
(1, 'biryani', 100),
(2, 'Paneer Butter Masala', 200),
(3, 'Butter Chicken', 280),
(4, 'Masala Dosa', 150),
(5, 'Chole Bhature', 180),
(6, 'Pani Puri', 100),
(7, 'Samosa', 80),
(8, 'Rogan Josh', 300),
(9, 'Dhokla', 120),
(10, 'Aloo Paratha', 110),
(11, 'Tandoori Chicken', 270),
(13, 'Palak Paneer', 190),
(14, 'Pav Bhaji', 140),
(15, 'Gulab Jamun', 60),
(16, 'Jalebi', 70),
(17, 'Mutton Curry', 320),
(18, 'Vada Pav', 90),
(19, 'Chaat', 130),
(20, 'Kulfi', 50),
(21, 'Fish Curry', 280),
(22, 'Idli Sambhar', 120),
(23, 'Hyderabadi Biryani', 270),
(24, 'Dal Makhani', 200),
(25, 'Kebabs', 230),
(26, 'Rasgulla', 65),
(27, 'Bhindi Masala', 150),
(28, 'Pulao', 170),
(29, 'Poha', 100);

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id` int(11) NOT NULL,
  `order_time` timestamp NOT NULL DEFAULT current_timestamp(),
  `total_amount` double DEFAULT NULL,
  `payment_status` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`id`, `order_time`, `total_amount`, `payment_status`) VALUES
(1, '2025-12-18 03:36:23', 480, 'PAID'),
(2, '2025-12-18 03:37:26', 150, 'PAID');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
