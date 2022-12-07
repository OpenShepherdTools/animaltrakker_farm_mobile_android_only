---
publish: false
---

```SQL
--	Get Gestation lengths for all breedings

SELECT 
	id_lambinghistoryid
	, dam_table.sheep_name as dam
	, sire_table.sheep_name as sire
	, ram_breeding_table.date_ram_in
	, lambing_date
	, julianday(lambing_date) - julianday(ram_breeding_table.date_ram_in) AS gestation_length
	, lambing_history_table.id_breedingid
FROM lambing_history_table
	INNER JOIN sheep_table AS sire_table ON lambing_history_table.sire_id = sire_table.sheep_id
	INNER JOIN sheep_table AS dam_table ON lambing_history_table.dam_id = dam_table.sheep_id
	INNER JOIN ram_breeding_table ON lambing_history_table.id_breedingid = ram_breeding_table.id_rambreedingid
ORDER BY 
	gestation_length
	, lambing_date
```
