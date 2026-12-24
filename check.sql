USE dating_system;
SHOW TABLES;


DESC users;
DESC dishes;
DESC preferences;


SELECT
  (SELECT COUNT(*) FROM users) AS users_count,
  (SELECT COUNT(*) FROM dishes) AS dishes_count,
  (SELECT COUNT(*) FROM preferences) AS prefs_count,
  (SELECT COUNT(*) FROM preferences p LEFT JOIN users u ON p.user_id = u.id WHERE u.id IS NULL) AS orphan_prefs,
  (SELECT COUNT(*) FROM users u LEFT JOIN preferences p ON p.user_id = u.id WHERE p.user_id IS NULL) AS users_no_pref;


SELECT id, username, password, role FROM users ORDER BY id;

SELECT id, name, category, price, taste, stall, sales, intro FROM dishes ORDER BY id;

SELECT user_id, want_category, want_min_price, want_max_price, want_taste, want_stall
FROM preferences ORDER BY user_id;



SELECT u.username, p.want_category, p.want_min_price, p.want_max_price,
       p.want_taste, p.want_stall
FROM users u
JOIN preferences p ON p.user_id = u.id
ORDER BY u.id;




SELECT * FROM dishes WHERE category = '荤菜';
SELECT * FROM dishes WHERE price BETWEEN 8 AND 20;
SELECT * FROM dishes ORDER BY price DESC;
SELECT * FROM dishes ORDER BY sales DESC;

SELECT category, COUNT(*) AS n FROM dishes GROUP BY category;
SELECT taste, COUNT(*) AS n FROM dishes GROUP BY taste;
SELECT stall, COUNT(*) AS n FROM dishes GROUP BY stall;




