SELECT
    id,
    user_id,
    email,
    password
FROM user_auth
WHERE email = :email
  AND delete_flag = 0
LIMIT 1;