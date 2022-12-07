---
publish: false
---
```SQL
--	Get all the carcass weights for all sheep in the database
--	Includes sort by sex or by NSIP ID

SELECT 
	sheep_table.sheep_id
	, sheep_table.nsip_id
	, sheep_table.sheep_name
	, sex_table.sex_abbrev
	, sheep_table.birth_date
	, sheep_table.death_date
	, sheep_evaluation_table.age_in_days, age_in_days/365 AS years
-- 	For the weight in kg comment out the next 2 lines and then uncomment the line below
	, sheep_evaluation_table.trait_score11 AS carcass_weight
	, units_table.units_name
--	, ROUND(sheep_evaluation_table.trait_score11 / 2.2 ,2) as carcass_kg
FROM sheep_evaluation_table 
	INNER JOIN 	sheep_table 	ON sheep_evaluation_table.sheep_id 		= sheep_table.sheep_id 
	INNER JOIN 	units_table 	ON sheep_evaluation_table.trait_units11 	= units_table.id_unitsid
	INNER JOIN 	sex_table 		ON sheep_table.sex 					= sex_table.sex_sheepid
WHERE 
	trait_name11 = 27
ORDER BY 
	years
	, sheep_table.nsip_id
--	, sex_table.sex_abbrev
	, sheep_table.birth_date ASC
```


```SQL
--	This version gets carcass weights for sheep removed on a specific date or year
-- 	Get on a specific year/month of slaughter
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sex_table.sex_abbrev
	, sheep_table.birth_date
	, sheep_table.death_date
	, sheep_evaluation_table.age_in_days, age_in_days/365 AS years
	, sheep_evaluation_table.trait_score11 as carcass_weight
	, units_table.units_name
FROM sheep_evaluation_table 
	INNER JOIN sheep_table 		ON sheep_evaluation_table.sheep_id 		= sheep_table.sheep_id 
	INNER JOIN units_table 		ON sheep_evaluation_table.trait_units11 	= units_table.id_unitsid
	INNER JOIN 	sex_table 		ON sheep_table.sex 					= sex_table.sex_sheepid
WHERE 
	trait_name11 = 27
--	Change the date here to be what you want. Can use < > as well to limit the dates
	AND sheep_table.death_date LIKE "2018-09%"
ORDER BY 
	years
	, sex_table.sex_abbrev
	, sheep_table.birth_date ASC
```


```SQL
--	This version gets carcass weights for sheep born in a specific year or range of years
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name
--	, sheep_table.NSIP_ID
	, sex_table.sex_abbrev
	, sheep_table.birth_date
	, sheep_table.death_date
	, sheep_evaluation_table.age_in_days
	, age_in_days/365 AS years	
-- 	For the weight in kg comment out the next 2 lines and then uncomment the line below
	, sheep_evaluation_table.trait_score11 AS carcass_weight
	, units_table.units_name
--	, Round(sheep_evaluation_table.trait_score11 / 2.2 ,2) as carcass_kg

FROM sheep_evaluation_table 
	INNER JOIN sheep_table 		ON sheep_evaluation_table.sheep_id  		= sheep_table.sheep_id 
	INNER JOIN units_table 		ON sheep_evaluation_table.trait_units11 	= units_table.id_unitsid
	INNER JOIN 	sex_table 		ON sheep_table.sex 							= sex_table.sex_sheepid
WHERE 
	trait_name11 = 27
--	Change the date here to be what you want. Can use < > as well to limit the dates
	AND sheep_table.birth_date < "2013-%"

ORDER BY
	years
	, sheep_table.birth_date ASC
--	, sex_table.sex_abbrev
--	, sheep_table.NSIP_ID
```
