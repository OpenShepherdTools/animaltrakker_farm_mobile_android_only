---
publish: false
---
```SQL
--	Gets a table of all the rams and their breeding info for a particular season

SELECT  
	ram_breeding_table.id_rambreedingid
	, sheep_table.sheep_id
	, sheep_table.sheep_name
	, ram_breeding_table.date_ram_in
	, ram_breeding_table.time_ram_in
	, service_type_table.service_type 
FROM sheep_table 
	LEFT OUTER JOIN ram_breeding_table ON sheep_table.sheep_id = ram_breeding_table.ram_id 
	INNER JOIN service_type_table ON ram_breeding_table.id_servicetypeid = service_type_table.id_servicetypeid
WHERE 
	ram_breeding_table.date_ram_in > "2022-12-01" 
ORDER BY  
	ram_breeding_table.date_ram_in
	, sheep_table.sheep_name
	
```
