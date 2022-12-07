---
publish: false
---
```SQL
--	Gets all drugs given on a specific date with the sheep name, drug ID number,
--	drug task and both date and time given.

SELECT 
	sheep_drug_table.id_sheepdrugid
	, sheep_table.sheep_id
	, sheep_table.sheep_name
	,sheep_table.birth_date
	, sheep_drug_table. drug_id
	, drug_table.user_task_name
	, sheep_drug_table.drug_date_on
	, sheep_drug_table.drug_time_on  
	, sheep_table.alert01
FROM sheep_table 
INNER JOIN sheep_drug_table ON sheep_table.sheep_id = sheep_drug_table.sheep_id
INNER JOIN drug_table ON sheep_drug_table. drug_id = drug_table.id_drugid
WHERE 
	sheep_drug_table.drug_date_on LIKE "2022-07-24%" 
--	Uncomment this to get a specific drug using the proper drug ID number
--	AND sheep_drug_table.drug_id = 53
--	Uncomment this to get all at a specific location 5 is by mouth
--	AND sheep_drug_table.drug_location = 5
--	Uncomment this to get all of a specific type of drug
--	AND drug_table.drug_type = 1
ORDER BY 
	sheep_drug_table.drug_time_on ASC
```
