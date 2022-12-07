---
publish: false
---

```SQL
--	Get drugs given to a specific sheep or group of sheep
--	Used to fill in the individual sheep record when we sell sheep
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sheep_drug_table.drug_date_on
	, sheep_drug_table.drug_time_on
	, drug_table.user_task_name
 	, drug_table.drug_lot
	, drug_location_table.drug_location_name
FROM sheep_table 
INNER JOIN sheep_drug_table ON sheep_table.sheep_id = sheep_drug_table.sheep_id
INNER JOIN drug_table ON sheep_drug_table.drug_id = drug_table.id_drugid
INNER JOIN drug_location_table 
	ON sheep_drug_table.drug_location = drug_location_table.id_druglocationid
WHERE 
	sheep_table.sheep_id = 1348
	OR sheep_table.sheep_id = 1530
	OR sheep_table.sheep_id = 1556
	OR sheep_table.sheep_id = 1561 
	OR sheep_table.sheep_id = 5252
 	OR sheep_table.sheep_id = 5255
	OR sheep_table.sheep_id = 5261
	OR sheep_table.sheep_id = 5262
	OR sheep_table.sheep_id = 5268
	OR sheep_table.sheep_id = 5285
	OR sheep_table.sheep_id = 5287
	OR sheep_table.sheep_id = 5288
	OR sheep_table.sheep_id = 5290
ORDER BY 
	sheep_table.sheep_name ASC
	, sheep_drug_table.drug_date_on ASC
	, sheep_drug_table.drug_time_on ASC
```
