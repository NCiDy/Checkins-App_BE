SELECT COUNT(*)
FROM expense_categories
WHERE delete_flag = 0
  AND (
        :keyword IS NULL
        OR code ILIKE '%' || :keyword || '%'
      );