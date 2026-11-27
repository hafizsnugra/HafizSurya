-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 27, 2026 at 02:59 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `kursus`
--

-- --------------------------------------------------------

--
-- Table structure for table `jadwal_kursus`
--

CREATE TABLE `jadwal_kursus` (
  `id_jadwal` int(11) NOT NULL,
  `tanggal` date NOT NULL,
  `hari` varchar(10) NOT NULL,
  `jam` time NOT NULL,
  `nama_peserta` varchar(100) NOT NULL,
  `nama_instruktur` varchar(100) NOT NULL,
  `jenis_mobil` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `jadwal_kursus`
--

INSERT INTO `jadwal_kursus` (`id_jadwal`, `tanggal`, `hari`, `jam`, `nama_peserta`, `nama_instruktur`, `jenis_mobil`) VALUES
(1, '2026-11-12', 'Kamis', '11:30:00', 'Hafiz Surya', 'Andri Rasya', 'Manual'),
(2, '2026-11-12', 'Kamis', '09:00:00', 'Zulfan Nur', 'Rafli Agas', 'Matic'),
(5, '2026-11-21', 'Sabtu', '11:00:00', 'Fabio', 'Carvalho', 'Manual'),
(6, '2026-11-26', 'Kamis', '10:00:00', 'tafta', 'Fandi', 'Matic'),
(7, '2026-11-28', 'Sabtu', '09:00:00', 'aji', 'vincent', 'Matic'),
(8, '2026-11-29', 'Minggu', '17:00:00', 'rahman', 'Bagus', 'VIP');

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `nama_lengkap` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('admin','peserta') NOT NULL DEFAULT 'peserta',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`id`, `username`, `nama_lengkap`, `password`, `role`, `created_at`) VALUES
(1, 'admin', 'Administrator Utama', 'admin123', 'admin', '2026-11-05 11:23:15'),
(2, 'budi_s', 'Budi Santoso', 'budiaja', 'peserta', '2026-11-05 11:23:15'),
(3, 'siti_a', 'Siti Aminah', 'sitis', 'peserta', '2026-11-05 11:23:15'),
(4, 'rizky_p', 'Rizky Pratama', 'rizkyp', 'peserta', '2026-11-05 11:23:15');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `jadwal_kursus`
--
ALTER TABLE `jadwal_kursus`
  ADD PRIMARY KEY (`id_jadwal`);

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `jadwal_kursus`
--
ALTER TABLE `jadwal_kursus`
  MODIFY `id_jadwal` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `pengguna`
--
ALTER TABLE `pengguna`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
