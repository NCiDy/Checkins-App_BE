SELECT *
FROM users
WHERE id = :id
AND delete_flag = 0;