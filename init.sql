-- 校园食堂外卖点餐推荐系统 数据库初始化脚本
-- MySQL 8.0+, 账号 admin/1234567, user01/1234567, user02~user20/123456
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS dating_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE dating_system;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS preferences;
DROP TABLE IF EXISTS dishes;
DROP TABLE IF EXISTS users;
SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `role` varchar(20) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (1, 'admin', '1234567', 'admin');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (2, 'user01', '1234567', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (3, 'user02', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (4, 'user03', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (5, 'user04', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (6, 'user05', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (7, 'user06', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (8, 'user07', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (9, 'user08', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (10, 'user09', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (11, 'user10', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (12, 'user11', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (13, 'user12', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (14, 'user13', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (15, 'user14', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (16, 'user15', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (17, 'user16', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (18, 'user17', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (19, 'user18', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (20, 'user19', '123456', 'member');
INSERT INTO users (`id`, `username`, `password`, `role`) VALUES (21, 'user20', '123456', 'member');
-- users: 21 rows

CREATE TABLE `dishes` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `category` varchar(10) NOT NULL,
  `price` int NOT NULL,
  `taste` varchar(20) DEFAULT NULL,
  `stall` varchar(50) DEFAULT NULL,
  `sales` int DEFAULT NULL,
  `intro` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (1, '红烧肉盖饭', '荤菜', 18, '不辣', '1号窗口', 860, '肥瘦相间，酱香浓郁，食堂招牌');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (2, '宫保鸡丁', '荤菜', 16, '微辣', '2号窗口', 730, '鸡丁嫩滑，花生酥脆，下饭神器');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (3, '清炒时蔬', '素菜', 8, '清淡', '3号窗口', 540, '当日时令蔬菜，少油少盐');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (4, '兰州牛肉面', '主食', 15, '微辣', '4号窗口', 920, '汤清味浓，面条筋道，牛肉足量');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (5, '糖醋里脊', '荤菜', 20, '甜', '1号窗口', 680, '外酥里嫩，酸甜可口');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (6, '麻婆豆腐', '素菜', 10, '辣', '2号窗口', 590, '麻辣鲜香，豆腐滑嫩');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (7, '扬州炒饭', '主食', 12, '不辣', '4号窗口', 810, '粒粒分明，配料丰富');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (8, '柠檬水', '饮品', 5, '甜', '5号窗口', 430, '鲜柠檬现切，清爽解腻');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (9, '珍珠奶茶', '饮品', 9, '甜', '5号窗口', 760, '奶香浓郁，珍珠Q弹');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (10, '香辣鸡腿堡', '荤菜', 17, '辣', '6号窗口', 640, '鸡腿肉厚实，香辣过瘾');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (11, '番茄鸡蛋面', '主食', 11, '不辣', '4号窗口', 520, '酸甜开胃，营养均衡');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (12, '蒜蓉西兰花', '素菜', 9, '清淡', '3号窗口', 380, '清脆爽口，健康低脂');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (13, '红烧排骨', '荤菜', 22, '不辣', '1号窗口', 700, '排骨软烂，酱汁入味');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (14, '酸辣粉', '主食', 13, '辣', '2号窗口', 880, '酸辣开胃，粉条爽滑');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (15, '红豆糕', '甜点', 7, '甜', '5号窗口', 310, '软糯香甜，饭后小食');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (16, '水煮牛肉', '荤菜', 24, '辣', '6号窗口', 560, '麻辣鲜香，牛肉嫩滑');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (17, '紫菜蛋花汤', '素菜', 4, '清淡', '3号窗口', 450, '清淡爽口，搭配主食');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (18, '鸡蛋灌饼', '主食', 9, '不辣', '4号窗口', 690, '外皮酥脆，内里松软');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (19, '抹茶蛋糕', '甜点', 12, '甜', '5号窗口', 290, '抹茶清香，口感绵密');
INSERT INTO dishes (`id`, `name`, `category`, `price`, `taste`, `stall`, `sales`, `intro`) VALUES (20, '香烤鸡翅', '荤菜', 19, '微辣', '6号窗口', 580, '外焦里嫩，香气扑鼻');
-- dishes: 20 rows

CREATE TABLE `preferences` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `want_category` varchar(10) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `want_min_price` int DEFAULT NULL,
  `want_max_price` int DEFAULT NULL,
  `want_taste` varchar(20) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `want_stall` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_id` (`user_id`),
  CONSTRAINT `fk_pref_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (1, 2, '荤菜', 10, 25, '不辣', '1号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (2, 3, '荤菜', 10, 22, '微辣', '2号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (3, 4, '素菜', 6, 15, '清淡', '3号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (4, 5, '主食', 10, 20, '微辣', '4号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (5, 6, '荤菜', 12, 25, '甜', '1号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (6, 7, '素菜', 6, 18, '辣', '2号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (7, 8, '主食', 8, 18, '不辣', '4号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (8, 9, '饮品', 3, 10, '甜', '5号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (9, 10, '饮品', 5, 15, '甜', '5号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (10, 11, '荤菜', 10, 22, '辣', '6号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (11, 12, '主食', 8, 16, '不辣', '4号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (12, 13, '素菜', 6, 14, '清淡', '3号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (13, 14, '荤菜', 15, 30, '不辣', '1号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (14, 15, '主食', 8, 18, '辣', '2号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (15, 16, '甜点', 5, 12, '甜', '5号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (16, 17, '荤菜', 15, 30, '辣', '6号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (17, 18, '素菜', 3, 10, '清淡', '3号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (18, 19, '主食', 6, 15, '不辣', '4号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (19, 20, '甜点', 8, 18, '甜', '5号窗口');
INSERT INTO preferences (`id`, `user_id`, `want_category`, `want_min_price`, `want_max_price`, `want_taste`, `want_stall`) VALUES (20, 21, '荤菜', 12, 25, '微辣', '6号窗口');
-- preferences: 20 rows

SET FOREIGN_KEY_CHECKS = 1;
