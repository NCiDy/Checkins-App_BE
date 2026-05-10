SELECT r.code
FROM user_roles ur
JOIN roles r
    ON ur.role_id = r.id
WHERE ur.user_id = :userId
  AND ur.delete_flag = 0
  AND r.delete_flag = 0;