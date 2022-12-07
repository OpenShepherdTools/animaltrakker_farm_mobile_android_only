---
publish: false
---

```SQL

SELECT lambing_history_table.id_lambinghistoryid as _id 
	, sheep_table.sheep_name
	, lambing_history_table.lambing_date
	, lambing_history_table.lambing_notes  
	,sire_table.sheep_name as sire_name
FROM lambing_history_table 
INNER JOIN sheep_table on sheep_table.sheep_id = lambing_history_table.dam_id
LEFT JOIN sheep_table AS sire_table ON lambing_history_table.sire_id = sire_table.sheep_id
WHERE 
	lambing_date > "2022%"
-- 	Can use these to get only history for specific ewes
-- 	lambing_history_table.dam_id = 1348
-- 	OR lambing_history_table.dam_id = 1530
-- 	OR lambing_history_table.dam_id = 1556
-- 	OR lambing_history_table.dam_id = 1561 
ORDER BY
	sheep_table.sheep_name
	, lambing_date
```