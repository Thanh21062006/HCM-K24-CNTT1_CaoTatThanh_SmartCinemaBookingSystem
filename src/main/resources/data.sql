INSERT INTO genres(id, name) VALUES
(1, 'Hành động'), (2, 'Tình cảm'), (3, 'Hài'), (4, 'Kinh dị'), (5, 'Hoạt hình'), (6, 'Khoa học viễn tưởng')
ON DUPLICATE KEY UPDATE name = VALUES(name);

INSERT INTO rooms(id, name, total_seats) VALUES
(1, 'Phòng 1', 40), (2, 'Phòng 2', 40), (3, 'Phòng VIP', 30)
ON DUPLICATE KEY UPDATE name = VALUES(name), total_seats = VALUES(total_seats);

INSERT IGNORE INTO seats(id, room_id, seat_name, seat_type) VALUES
(1,1,'A1','NORMAL'),(2,1,'A2','NORMAL'),(3,1,'A3','NORMAL'),(4,1,'A4','NORMAL'),(5,1,'A5','NORMAL'),(6,1,'A6','NORMAL'),(7,1,'A7','NORMAL'),(8,1,'A8','NORMAL'),
(9,1,'B1','NORMAL'),(10,1,'B2','NORMAL'),(11,1,'B3','NORMAL'),(12,1,'B4','NORMAL'),(13,1,'B5','NORMAL'),(14,1,'B6','NORMAL'),(15,1,'B7','NORMAL'),(16,1,'B8','NORMAL'),
(17,1,'C1','VIP'),(18,1,'C2','VIP'),(19,1,'C3','VIP'),(20,1,'C4','VIP'),(21,1,'C5','VIP'),(22,1,'C6','VIP'),(23,1,'C7','VIP'),(24,1,'C8','VIP'),
(25,1,'D1','VIP'),(26,1,'D2','VIP'),(27,1,'D3','VIP'),(28,1,'D4','VIP'),(29,1,'D5','VIP'),(30,1,'D6','VIP'),(31,1,'D7','VIP'),(32,1,'D8','VIP'),
(33,1,'E1','NORMAL'),(34,1,'E2','NORMAL'),(35,1,'E3','NORMAL'),(36,1,'E4','NORMAL'),(37,1,'E5','NORMAL'),(38,1,'E6','NORMAL'),(39,1,'E7','NORMAL'),(40,1,'E8','NORMAL'),
(41,2,'A1','NORMAL'),(42,2,'A2','NORMAL'),(43,2,'A3','NORMAL'),(44,2,'A4','NORMAL'),(45,2,'A5','NORMAL'),(46,2,'A6','NORMAL'),(47,2,'A7','NORMAL'),(48,2,'A8','NORMAL'),
(49,2,'B1','NORMAL'),(50,2,'B2','NORMAL'),(51,2,'B3','NORMAL'),(52,2,'B4','NORMAL'),(53,2,'B5','NORMAL'),(54,2,'B6','NORMAL'),(55,2,'B7','NORMAL'),(56,2,'B8','NORMAL'),
(57,2,'C1','VIP'),(58,2,'C2','VIP'),(59,2,'C3','VIP'),(60,2,'C4','VIP'),(61,2,'C5','VIP'),(62,2,'C6','VIP'),(63,2,'C7','VIP'),(64,2,'C8','VIP'),
(65,2,'D1','VIP'),(66,2,'D2','VIP'),(67,2,'D3','VIP'),(68,2,'D4','VIP'),(69,2,'D5','VIP'),(70,2,'D6','VIP'),(71,2,'D7','VIP'),(72,2,'D8','VIP'),
(73,2,'E1','NORMAL'),(74,2,'E2','NORMAL'),(75,2,'E3','NORMAL'),(76,2,'E4','NORMAL'),(77,2,'E5','NORMAL'),(78,2,'E6','NORMAL'),(79,2,'E7','NORMAL'),(80,2,'E8','NORMAL'),
(81,3,'A1','VIP'),(82,3,'A2','VIP'),(83,3,'A3','VIP'),(84,3,'A4','VIP'),(85,3,'A5','VIP'),(86,3,'A6','VIP'),
(87,3,'B1','VIP'),(88,3,'B2','VIP'),(89,3,'B3','VIP'),(90,3,'B4','VIP'),(91,3,'B5','VIP'),(92,3,'B6','VIP'),
(93,3,'C1','VIP'),(94,3,'C2','VIP'),(95,3,'C3','VIP'),(96,3,'C4','VIP'),(97,3,'C5','VIP'),(98,3,'C6','VIP'),
(99,3,'D1','VIP'),(100,3,'D2','VIP'),(101,3,'D3','VIP'),(102,3,'D4','VIP'),(103,3,'D5','VIP'),(104,3,'D6','VIP'),
(105,3,'E1','VIP'),(106,3,'E2','VIP'),(107,3,'E3','VIP'),(108,3,'E4','VIP'),(109,3,'E5','VIP'),(110,3,'E6','VIP');

INSERT INTO users(id, username, email, password, role, status) VALUES
(1, 'admin', 'admin@cinema.local', '$2a$10$2riaLZRBYkWnE.18vk2Ck.F/0bwvxQBEiAMKC8ZhQYW1uz31MvbAy', 'ADMIN', true),
(2, 'staff', 'staff@cinema.local', '$2a$10$2riaLZRBYkWnE.18vk2Ck.F/0bwvxQBEiAMKC8ZhQYW1uz31MvbAy', 'STAFF', true),
(3, 'customer', 'customer@cinema.local', '$2a$10$2riaLZRBYkWnE.18vk2Ck.F/0bwvxQBEiAMKC8ZhQYW1uz31MvbAy', 'CUSTOMER', true)
ON DUPLICATE KEY UPDATE password = VALUES(password), role = VALUES(role), status = VALUES(status);

INSERT INTO user_profiles(id, user_id, full_name, phone, address) VALUES
(1, 1, 'Quản trị viên', '0900000001', 'Cinema Office'),
(2, 2, 'Nhân viên quầy vé', '0900000002', 'Cinema Counter'),
(3, 3, 'Khách hàng mẫu', '0900000003', 'TP.HCM')
ON DUPLICATE KEY UPDATE full_name = VALUES(full_name), phone = VALUES(phone), address = VALUES(address);

INSERT INTO movies(id, title, description, duration, release_date, poster, trailer_url, language, age_rating, status) VALUES
(1, 'Đường Đua Ánh Sáng', 'Một đội kỹ sư trẻ bước vào cuộc đua công nghệ tốc độ cao.', 120, '2026-05-01', 'https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=900&q=80', '', 'Tiếng Việt', 'T13', 'NOW_SHOWING'),
(2, 'Bí Mật Rạp Cũ', 'Những sự kiện kỳ lạ xảy ra trong một rạp chiếu bỏ hoang.', 105, '2026-04-20', 'https://images.unsplash.com/photo-1505686994434-e3cc5abf1330?auto=format&fit=crop&w=900&q=80', '', 'Tiếng Việt', 'T16', 'NOW_SHOWING')
ON DUPLICATE KEY UPDATE title = VALUES(title), description = VALUES(description), duration = VALUES(duration), release_date = VALUES(release_date), poster = VALUES(poster), trailer_url = VALUES(trailer_url), language = VALUES(language), age_rating = VALUES(age_rating), status = VALUES(status);

INSERT IGNORE INTO movie_genres(movie_id, genre_id) VALUES (1,1),(1,6),(2,4);

INSERT IGNORE INTO showtimes(id, movie_id, room_id, start_time, end_time, price, status) VALUES
(1, 1, 1, '2026-12-01 18:00:00', '2026-12-01 20:15:00', 90000, 'AVAILABLE'),
(2, 2, 2, '2026-12-01 20:30:00', '2026-12-01 22:30:00', 85000, 'AVAILABLE');
