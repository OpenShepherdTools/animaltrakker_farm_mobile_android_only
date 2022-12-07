---
publish: false
---
This gets Codon 171 data on all lambs born in a single year no matter the owner or whether they are still alive or not.

```SQL
SELECT
	sheep_table.sheep_name
	, sheep_table.birth_date
	, codon171_table.codon171_alleles
	, sex_table.sex_name
FROM sheep_table
LEFT JOIN codon171_table ON sheep_table.codon171 = codon171_table.id_codon171id
INNER JOIN sex_table ON sex_table.sex_sheepid = sheep_table.sex
WHERE 
	sheep_table.birth_date LIKE "2022%" 
ORDER BY 
	sex_table.sex_name
	, sheep_table.birth_date ASC
	
```
