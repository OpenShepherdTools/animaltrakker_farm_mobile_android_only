---
publish: false
---
```SQL
SELECT 
	sheep_drug_table.sheep_id
	, sheep_table.sheep_name
	, sheep_table.birth_date
	, sheep_table.death_date
	, round(((julianday(sheep_table.death_date)-julianday(sheep_table.birth_date) ) /365) ) as age_in_years
	, drug_date_on
	, drug_time_on
	, drug_table.generic_drug_name
FROM sheep_drug_table 
	INNER JOIN sheep_table ON sheep_table.sheep_id = sheep_drug_table.sheep_id 
	INNER JOIN drug_table ON sheep_drug_table.drug_id = drug_table.id_drugid
WHERE 
	drug_type = 1
	AND sheep_table.birth_date > "2022%"
ORDER BY 
	sheep_table.birth_date
	, sheep_table.sheep_name
	, drug_date_on

```