SELECT *
FROM expense_categories
WHERE delete_flag = 0
ORDER BY id DESC;