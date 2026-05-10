SELECT
    id,
    code,
    created_at,
    updated_at,
FROM expense_categories
WHERE delete_flag = 0
  AND (
        :keyword IS NULL
        OR code ILIKE '%' || :keyword || '%'
      )
ORDER BY id DESC
LIMIT :limit OFFSET :offset;