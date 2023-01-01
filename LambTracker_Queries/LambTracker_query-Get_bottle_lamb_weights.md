---
publish: false
---
This gets weights for Ken's bottle lambs from 2020. 

It can be adapted to track bottle lambs from other years.

```SQL
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name AS name
	, sex_table.sex_abbrev AS SEX
	, sheep_table.birth_date AS DOB
	, sire_table.sheep_name AS SIRE
	, dam_table.sheep_name AS DAM
	, sheep_table.birth_weight AS BWT
	, sheep_evaluation_table.age_in_days
	, sheep_evaluation_table.eval_date
      ,sheep_evaluation_table.trait_score11
FROM sheep_table
INNER JOIN sheep_table AS sire_table ON sheep_table.sire_id = sire_table.sheep_id
INNER JOIN sheep_table AS dam_table ON sheep_table.dam_id = dam_table.sheep_id
INNER JOIN sheep_evaluation_table on sheep_table.sheep_id = sheep_evaluation_table.sheep_id
LEFT JOIN sex_table ON sheep_table.sex = sex_table.sex_sheepid 
WHERE 
--	Set this to be the range that includes the evaluation dates for the lambs for this year
	sheep_evaluation_table.eval_date > "2020-01%" 
	 
--	Get only the records that record a weight in the trait_name11
--	This will need to match whatever location you used for the weights
	AND  sheep_evaluation_table.trait_name11 = 16 

	AND (sheep_table.sheep_id = "1574" 
			OR sheep_table.sheep_id = "1575"  
			OR sheep_table.sheep_id = "1586" 
			OR sheep_table.sheep_id = "1587" )
ORDER BY 
--	Can add other sorting as desired. Watch out for having proper ,  in the query or it won't run
--	sheep_table.nsip_id
--	, sheep_table.birth_date
--	, adg desc
--	, sire
--	,  
	sheep_table.sheep_name
	, sheep_evaluation_table.eval_date
	
```

This one gets the Canadian Sheep and eliminates some fields that cause their records not to be found

```SQL
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name AS name
	, sheep_evaluation_table.eval_date
      ,sheep_evaluation_table.trait_score11
FROM sheep_table

INNER JOIN sheep_evaluation_table on sheep_table.sheep_id = sheep_evaluation_table.sheep_id

WHERE 
--	Set this to be the range that includes the evaluation dates for the lambs for this year
	sheep_evaluation_table.eval_date > "2022-11%" 
--	AND sheep_table.sex = 
	 
--	Get only the records that record a weight in the trait_name11
--	This will need to match whatever location you used for the weights
	AND  sheep_evaluation_table.trait_name11 = 16 

	AND (sheep_table.sheep_id = "11692" 
			OR sheep_table.sheep_id = "11177"  
			OR sheep_table.sheep_id = "11553" 
			OR sheep_table.sheep_id = "11236"
                       OR sheep_table.sheep_id = "11256" 
                       OR sheep_table.sheep_id = "11530" 
                       OR sheep_table.sheep_id = "11255" 
                       OR sheep_table.sheep_id = "11253" 
                       OR sheep_table.sheep_id = "11681" 
                       OR sheep_table.sheep_id = "11675" 
                       OR sheep_table.sheep_id = "11685" 
                       OR sheep_table.sheep_id = "11676" 
                                              OR sheep_table.sheep_id = "10534" 
                       OR sheep_table.sheep_id = "11686" 
                       OR sheep_table.sheep_id = "11678" 
                       OR sheep_table.sheep_id = "10823" 
 )
ORDER BY 
--	Can add other sorting as desired. Watch out for having proper ,  in the query or it won't run
--	sheep_table.nsip_id
--	, sheep_table.birth_date
--	, adg desc
--	, sire
--	,  
	sheep_table.sheep_name
	, sheep_evaluation_table.eval_date
```