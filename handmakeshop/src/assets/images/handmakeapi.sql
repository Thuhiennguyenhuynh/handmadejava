-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Nov 15, 2025 at 10:39 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.16

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `handmakeapi`
--

-- --------------------------------------------------------

--
-- Table structure for table `banners`
--

CREATE TABLE `banners` (
  `id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `link` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `banners`
--

INSERT INTO `banners` (`id`, `created_at`, `image_url`, `link`, `title`, `updated_at`) VALUES
(1, '2025-11-15 07:33:59.022678', 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192039/banners/brvs2m68qv8znqzgoero.webp', '', 'banner', '2025-11-15 07:33:59.022678'),
(2, '2025-11-15 07:34:29.877306', 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192069/banners/w8y9yljibewyyftetddp.jpg', '', '.', '2025-11-15 07:34:29.877306');

-- --------------------------------------------------------

--
-- Table structure for table `carts`
--

CREATE TABLE `carts` (
  `id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `user_id` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `cart_items`
--

CREATE TABLE `cart_items` (
  `id` bigint NOT NULL,
  `quantity` int NOT NULL,
  `cart_id` bigint DEFAULT NULL,
  `product_id` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `categories`
--

CREATE TABLE `categories` (
  `id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `categories`
--

INSERT INTO `categories` (`id`, `created_at`, `description`, `name`, `updated_at`) VALUES
(1, '2025-11-15 14:08:01.000000', 'Đàn guitar thủ công chất lượng cao', 'Guitar Handmade', '2025-11-15 14:08:01.000000'),
(2, '2025-11-15 14:08:01.000000', 'Ukulele làm thủ công', 'Ukulele Handmade', '2025-11-15 14:08:01.000000'),
(3, '2025-11-15 14:08:01.000000', 'Sản phẩm decor thủ công', 'Đồ trang trí handmade', '2025-11-15 14:08:01.000000'),
(4, '2025-11-15 14:08:01.000000', 'Capo, dây đàn, pick handmade', 'Phụ kiện nhạc cụ', '2025-11-15 14:08:01.000000'),
(5, '2025-11-15 14:08:01.000000', 'Sản phẩm nhỏ, thủ công làm quà', 'Quà tặng handmade', '2025-11-15 14:08:01.000000');

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `total_price` double NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `user_id` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `order_items`
--

CREATE TABLE `order_items` (
  `id` bigint NOT NULL,
  `price` double NOT NULL,
  `quantity` int NOT NULL,
  `order_id` bigint DEFAULT NULL,
  `product_id` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `posts`
--

CREATE TABLE `posts` (
  `id` bigint NOT NULL,
  `content` varchar(5000) COLLATE utf8mb4_unicode_ci NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `title` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `id` bigint NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(500) COLLATE utf8mb4_unicode_ci NOT NULL,
  `discount` double DEFAULT NULL,
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `price` double NOT NULL,
  `quantity` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `category_id` bigint NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`id`, `created_at`, `description`, `discount`, `image_url`, `name`, `price`, `quantity`, `updated_at`, `category_id`) VALUES
(1, '2025-11-15 14:13:15.000000', 'Âm trầm ấm, phù hợp fingerstyle handmade.', 0.1, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191541/products/fluzzqto22gc4tsu8bzh.jpg', 'Guitar Gỗ Hồng Đào 41 inch', 2500000, '5', '2025-11-15 07:25:41.949767', 1),
(2, '2025-11-15 14:13:15.000000', 'Chế tác thủ công 100%, tiếng dày vang.', 0.15, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191691/products/cdj7f51umu8cz1a0qelo.jpg', 'Guitar Gỗ Gụ Full Handmade', 3200000, '3', '2025-11-15 07:28:11.582819', 1),
(3, '2025-11-15 14:13:15.000000', 'Mặt thông spruce, âm sáng, dễ chơi.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191703/products/mcs3rrybk8x02boreh2j.jpg', 'Guitar Spruce 41 Handmade', 2100000, '6', '2025-11-15 07:28:23.405979', 1),
(4, '2025-11-15 14:13:15.000000', 'Gỗ mahogany handmade, âm vang chắc.', 0.05, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191716/products/k3wbwbtutm0wexfnotlh.jpg', 'Guitar Mahogany 40 inch', 2700000, '4', '2025-11-15 07:28:36.613491', 1),
(5, '2025-11-15 14:13:15.000000', 'Dây nylon êm tay, phù hợp đệm hát.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191731/products/c3kjhtc1kbdmj5tqwrrj.jpg', 'Guitar Classic Nylon Handmade', 1900000, '8', '2025-11-15 07:28:51.616583', 1),
(6, '2025-11-15 14:13:15.000000', 'Size nhỏ gọn tiện du lịch.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192858/products/xjq76kikhomsybv7qqe9.jpg', 'Guitar Mini Travel Handmade', 1500000, '10', '2025-11-15 07:47:37.971635', 1),
(7, '2025-11-15 14:13:15.000000', 'Gỗ xoan tự nhiên, tiếng dày.', 0.1, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192982/products/yvekjnne3dpydtpoj2ji.jpg', 'Guitar Gỗ Xoan 41 inch', 2300000, '4', '2025-11-15 07:49:42.320686', 1),
(8, '2025-11-15 14:13:15.000000', 'Ukulele soprano âm sáng, phù hợp người mới.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191798/products/m66at2lhq3cwtjxpcpmn.jpg', 'Ukulele Soprano Handmade', 650000, '12', '2025-11-15 07:29:58.457655', 2),
(9, '2025-11-15 14:13:15.000000', 'Âm dày, size concert phổ thông.', 0.1, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763200009/products/h3zmz9yi1r4aqeywktpg.jpg', 'Ukulele Concert Handmade', 850000, '10', '2025-11-15 09:46:49.083963', 2),
(10, '2025-11-15 14:13:15.000000', 'Tenor handmade âm ấm chắc.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763200021/products/wyrkdxnbkknmtnm1tdlo.jpg', 'Ukulele Tenor Gỗ Gụ', 1200000, '5', '2025-11-15 09:47:00.778379', 2),
(11, '2025-11-15 14:13:15.000000', 'Gỗ mahogany cho âm mộc, đẹp.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763199990/products/l7t0f0oml2u2sdoqbl37.jpg', 'Ukulele Mahogany Handmade', 900000, '8', '2025-11-15 09:46:29.914288', 2),
(12, '2025-11-15 14:13:15.000000', 'Ukulele mini trang trí handmade.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763199976/products/xuu8h7pfhfs2vdsahi6s.jpg', 'Ukulele Mini Decor', 350000, '15', '2025-11-15 09:46:16.936839', 2),
(13, '2025-11-15 14:13:15.000000', 'Phong cách cổ vintage, họa tiết đốt.', 0.05, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763199959/products/duog70vhlkh0omtkblb0.jpg', 'Ukulele Vintage Handmade', 1100000, '4', '2025-11-15 09:45:59.247640', 2),
(14, '2025-11-15 14:13:15.000000', 'Vẽ tay thủ công từng họa tiết.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763199945/products/tm4yu6dg1ehcutdtqpt8.jpg', 'Ukulele Thổ Cẩm Vẽ Tay', 750000, '7', '2025-11-15 09:45:45.005650', 2),
(20, '2025-11-15 14:13:15.000000', 'Khung ảnh mini decor gỗ tự nhiên.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763191046/products/ivv2vutz5fn5qvkynh6n.jpg', 'Khung Ảnh Gỗ Handmade', 85000, '22', '2025-11-15 07:17:25.972452', 3),
(21, '2025-11-15 14:13:15.000000', 'Pick gỗ mun, âm ấm, bền.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192755/products/jad1msrfwzwnlrxlumrx.webp', 'Pick Gỗ Handmade', 40000, '40', '2025-11-15 07:45:54.987620', 4),
(22, '2025-11-15 14:13:15.000000', 'Capo gỗ thủ công, nhẹ và đẹp.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192670/products/mlwcur7i3tbd6oguhits.webp', 'Capo Gỗ Handmade', 150000, '15', '2025-11-15 07:44:30.487657', 4),
(23, '2025-11-15 14:13:15.000000', 'Dệt cotton thủ công chắc chắn.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192613/products/ovm1gsmlmbdzl2vppx1p.webp', 'Dây Đeo Guitar Dệt Tay', 130000, '12', '2025-11-15 07:43:33.780139', 4),
(24, '2025-11-15 14:13:15.000000', 'Túi mút dày, may thủ công.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192544/products/m6jffafidnelq5ns3fao.webp', 'Túi Đệm Guitar Handmade', 350000, '5', '2025-11-15 07:42:24.534011', 4),
(25, '2025-11-15 14:13:15.000000', 'Hộp gỗ mini khắc họa tiết.', NULL, 'https://res.cloudinary.com/dy9nromm1/image/upload/v1763192472/products/n1da18hynzbuze2phxz4.webp', 'Hộp Gỗ Đựng Pick Handmade', 90000, '18', '2025-11-15 07:41:12.206915', 4);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` bigint NOT NULL,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone_number` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `role` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `username` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `address`, `email`, `name`, `password`, `phone_number`, `role`, `username`) VALUES
(1, 'Head Office', 'admin@store.com', NULL, '$2a$10$Wwud7o1SziAEYs5/f9zIHekxCcPnNV/jrcNq/gyZ7unc/eRZZB4JC', '0000000000', 'ADMIN', 'admin');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `banners`
--
ALTER TABLE `banners`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKnvv4iifuee3r4dcmxtfpmmfjc` (`title`);

--
-- Indexes for table `carts`
--
ALTER TABLE `carts`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKb5o626f86h46m4s7ms6ginnop` (`user_id`);

--
-- Indexes for table `cart_items`
--
ALTER TABLE `cart_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKpcttvuq4mxppo8sxggjtn5i2c` (`cart_id`),
  ADD KEY `FK1re40cjegsfvw58xrkdp6bac6` (`product_id`);

--
-- Indexes for table `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKt8o6pivur7nn124jehx7cygw5` (`name`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK32ql8ubntj5uh44ph9659tiih` (`user_id`);

--
-- Indexes for table `order_items`
--
ALTER TABLE `order_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKbioxgbv59vetrxe0ejfubep1w` (`order_id`),
  ADD KEY `FKocimc7dtr037rh4ls4l95nlfi` (`product_id`);

--
-- Indexes for table `posts`
--
ALTER TABLE `posts`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKmchce1gm7f6otpphxd6ixsdps` (`title`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKo61fmio5yukmmiqgnxf8pnavn` (`name`),
  ADD KEY `FKog2rp4qthbtt2lfyhfo32lsw9` (`category_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
  ADD UNIQUE KEY `UKr43af9ap4edm43mmtq01oddj6` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `banners`
--
ALTER TABLE `banners`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `carts`
--
ALTER TABLE `carts`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `cart_items`
--
ALTER TABLE `cart_items`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `categories`
--
ALTER TABLE `categories`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `order_items`
--
ALTER TABLE `order_items`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `posts`
--
ALTER TABLE `posts`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `carts`
--
ALTER TABLE `carts`
  ADD CONSTRAINT `FKb5o626f86h46m4s7ms6ginnop` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `cart_items`
--
ALTER TABLE `cart_items`
  ADD CONSTRAINT `FK1re40cjegsfvw58xrkdp6bac6` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`),
  ADD CONSTRAINT `FKpcttvuq4mxppo8sxggjtn5i2c` FOREIGN KEY (`cart_id`) REFERENCES `carts` (`id`);

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `FK32ql8ubntj5uh44ph9659tiih` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `order_items`
--
ALTER TABLE `order_items`
  ADD CONSTRAINT `FKbioxgbv59vetrxe0ejfubep1w` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`),
  ADD CONSTRAINT `FKocimc7dtr037rh4ls4l95nlfi` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`);

--
-- Constraints for table `products`
--
ALTER TABLE `products`
  ADD CONSTRAINT `FKog2rp4qthbtt2lfyhfo32lsw9` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
