SELECT
    id,
    code,
    created_at,
    updated_at,
FROM expense_categories
WHERE id = :id
  AND delete_flag = 0;