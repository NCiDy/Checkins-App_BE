INSERT INTO user_auth(
    user_id,
    email,
    password
)
VALUES (
           :userId,
           :email,
           :password
       );