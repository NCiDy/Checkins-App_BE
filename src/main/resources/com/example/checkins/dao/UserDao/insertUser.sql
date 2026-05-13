INSERT INTO users (
    username,
    full_name,
    avatar_url,
    bio
)
VALUES (
           :username,
           :full_name,
           :avatar_url,
           :bio
       )
    RETURNING id;