SELECT
    id,
    code,
    created_at,
    updated_at,
FROM expense_categories
WHERE delete_flag = 0
ORDER BY id DESC;