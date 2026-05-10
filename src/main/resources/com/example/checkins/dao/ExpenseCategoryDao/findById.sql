SELECT *
FROM expense_categories
WHERE id = :id
  AND delete_flag = 0;