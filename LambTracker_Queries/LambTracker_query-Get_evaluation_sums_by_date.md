---
publish: false
---
This is a whole series of these queries that get details for specific years. Since the evaluation trait data are in the database it should be possible to get the column names from that but I haven't bothered to do it. I change my evaluations a lot from year to year and it's usually faster for me to just change the query rather than make it more generic or use code to figure out the header names. 

 ```SQL
SELECT
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sheep_table.nsip_id
	, sheep_table.birth_date
	, codon171_table.codon171_alleles
--	, sheep_evaluation_table.age_in_days
--	, sheep_evaluation_table.id_evaluationid
	, sheep_evaluation_table.eval_date
	, cluster_table.cluster_name
	, sheep_ebv_table.usa_maternal_index
	, sheep_ebv_table.self_replacing_carcass_index
	, sheep_evaluation_table.trait_score01 as Missing_Teeth
	, sheep_evaluation_table.trait_score02 as White_Nose
	, sheep_evaluation_table.trait_score03 as Head
	, sheep_evaluation_table.trait_score04 as Horn_Buds
	, sheep_evaluation_table.trait_score05 as Body
	, sheep_evaluation_table.trait_score06 as Legs
	, sheep_evaluation_table.trait_score07 as Fleece_Quality
	, sheep_evaluation_table.trait_score08 as Udder_Lumps
	, sheep_evaluation_table.trait_score09 as White_Britch
	, sheep_evaluation_table.trait_score10 as Mothering
	, (	
		sheep_table.birth_type
		+ sheep_table.codon171 
		+ sheep_evaluation_table.trait_score01 
		+ sheep_evaluation_table.trait_score02 
		+ sheep_evaluation_table.trait_score03 
		+ sheep_evaluation_table.trait_score04 
		+ sheep_evaluation_table.trait_score05 
		+ sheep_evaluation_table.trait_score06 
		+ sheep_evaluation_table.trait_score07 
		+ sheep_evaluation_table.trait_score08 
		+ sheep_evaluation_table.trait_score09 
		+ sheep_evaluation_table.trait_score10 
		) AS overall_score
	, sheep_evaluation_table.trait_score11 as Weight
	, sire_table.sheep_name as sire_name
	, dam_table.sheep_name as dam_name
	, sheep_table.alert01
FROM  sheep_evaluation_table 
INNER JOIN sheep_table ON sheep_evaluation_table.sheep_id = sheep_table.sheep_id 
INNER JOIN codon171_table ON sheep_table.codon171 = codon171_table.id_codon171id 
LEFT OUTER JOIN  sheep_cluster_table ON sheep_table.sheep_id = sheep_cluster_table.sheep_id
LEFT JOIN sheep_table AS sire_table ON sheep_table.sire_id = sire_table.sheep_id
LEFT JOIN sheep_table AS dam_table ON sheep_table.dam_id = dam_table.sheep_id
LEFT  JOIN cluster_table ON cluster_table.id_clusternameid = sheep_cluster_table.id_clusterid
LEFT OUTER JOIN sheep_ebv_table ON sheep_table.sheep_id = sheep_ebv_table.sheep_id 
WHERE 
	eval_date LIKE "2022-08-02" 
	AND sheep_table.birth_date < "2022%"
	--AND sheep_ebv_table.ebv_date LIKE "2021-10%"
	--AND sheep_table.alert01 not like "Butcher%"
ORDER BY 
	cluster_table.cluster_name
	, overall_score DESC
	, sheep_table.birth_date
	, sheep_evaluation_table.id_evaluationid  ASC
	
```


# 2022-08-02 Ewe Evals
```SQL
SELECT
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sheep_table.birth_date
	, codon171_table.codon171_alleles
--	, sheep_evaluation_table.age_in_days
--	, sheep_evaluation_table.id_evaluationid
	, cluster_table.cluster_name
	, sheep_ebv_table.usa_maternal_index
	, sheep_ebv_table.self_replacing_carcass_index
	, sheep_evaluation_table.trait_score01 as Missing_Teeth
	, sheep_evaluation_table.trait_score02 as White_Nose
	, sheep_evaluation_table.trait_score03 as Head
	, sheep_evaluation_table.trait_score04 as Horn_Buds
	, sheep_evaluation_table.trait_score05 as Body
	, sheep_evaluation_table.trait_score06 as Legs
	, sheep_evaluation_table.trait_score07 as Fleece_Quality
	, sheep_evaluation_table.trait_score08 as Udder_Lumps
	, sheep_evaluation_table.trait_score09 as White_Britch
	, sheep_evaluation_table.trait_score10 as Mothering
	, (	
		sheep_table.birth_type
		+ sheep_table.codon171 
		+ sheep_evaluation_table.trait_score01 
		+ sheep_evaluation_table.trait_score02 
		+ sheep_evaluation_table.trait_score03 
		+ sheep_evaluation_table.trait_score04 
		+ sheep_evaluation_table.trait_score05 
		+ sheep_evaluation_table.trait_score06 
		+ sheep_evaluation_table.trait_score07 
		+ sheep_evaluation_table.trait_score08 
		+ sheep_evaluation_table.trait_score09 
		+ sheep_evaluation_table.trait_score10 
		) AS overall_score
	, sheep_evaluation_table.trait_score11 as Weight
	, sire_table.sheep_name as sire_name
	, dam_table.sheep_name as dam_name
	, sheep_table.alert01
FROM  sheep_evaluation_table 
INNER JOIN sheep_table ON sheep_evaluation_table.sheep_id = sheep_table.sheep_id 
INNER JOIN codon171_table ON sheep_table.codon171 = codon171_table.id_codon171id 
LEFT OUTER JOIN  sheep_cluster_table ON sheep_table.sheep_id = sheep_cluster_table.sheep_id
LEFT JOIN sheep_table AS sire_table ON sheep_table.sire_id = sire_table.sheep_id
LEFT JOIN sheep_table AS dam_table ON sheep_table.dam_id = dam_table.sheep_id
LEFT  JOIN cluster_table ON cluster_table.id_clusternameid = sheep_cluster_table.id_clusterid
 LEFT OUTER JOIN sheep_ebv_table ON sheep_table.sheep_id = sheep_ebv_table.sheep_id 
WHERE 
	eval_date LIKE "2022-08-02" 
	AND sheep_table.birth_date < "2022%"
	 AND sheep_ebv_table.ebv_date LIKE "2021-10%"
	--AND sheep_table.alert01 not like "Butcher%"
ORDER BY 
	 overall_score DESC
	, sheep_table.birth_date
	, sheep_evaluation_table.id_evaluationid  ASC
```

# 2022 Ram Evals
```SQL

SELECT
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sheep_table.nsip_id
	, sheep_table.birth_date
	, codon171_table.codon171_alleles
--	, sheep_evaluation_table.age_in_days
--	, sheep_evaluation_table.id_evaluationid
	, sheep_evaluation_table.eval_date
	, cluster_table.cluster_name
	, sheep_ebv_table.usa_maternal_index
	, sheep_ebv_table.self_replacing_carcass_index
	, sheep_evaluation_table.trait_score01 as Teeth_Alignment
	, sheep_evaluation_table.trait_score02 as Missing_Teeth
	, sheep_evaluation_table.trait_score03 as White_Nose
	, sheep_evaluation_table.trait_score04 as Head
	, sheep_evaluation_table.trait_score05 as Horns
	, sheep_evaluation_table.trait_score06 as Body
	, sheep_evaluation_table.trait_score07 as Legs
	, sheep_evaluation_table.trait_score08 as Fleece_Quality
	, sheep_evaluation_table.trait_score09 as White_Britch
	, sheep_evaluation_table.trait_score10 as Tail_length
	, (	
		sheep_table.birth_type
		+ sheep_table.codon171 
		+ sheep_evaluation_table.trait_score01 
		+ sheep_evaluation_table.trait_score02 
		+ sheep_evaluation_table.trait_score03 
		+ sheep_evaluation_table.trait_score04 
		+ sheep_evaluation_table.trait_score05 
		+ sheep_evaluation_table.trait_score06 
		+ sheep_evaluation_table.trait_score07 
		+ sheep_evaluation_table.trait_score08 
		+ sheep_evaluation_table.trait_score09 
		+ sheep_evaluation_table.trait_score10    
                + ( sheep_evaluation_table.trait_score12/10)
		) AS overall_score
	, sheep_evaluation_table.trait_score11 as Weight
        , sheep_evaluation_table.trait_score12 as Scrotal_Circ 
	, sire_table.sheep_name as sire_name
	, dam_table.sheep_name as dam_name
	, sheep_table.alert01
FROM  sheep_evaluation_table 
INNER JOIN sheep_table ON sheep_evaluation_table.sheep_id = sheep_table.sheep_id 
INNER JOIN codon171_table ON sheep_table.codon171 = codon171_table.id_codon171id 
LEFT OUTER JOIN  sheep_cluster_table ON sheep_table.sheep_id = sheep_cluster_table.sheep_id
LEFT JOIN sheep_table AS sire_table ON sheep_table.sire_id = sire_table.sheep_id
LEFT JOIN sheep_table AS dam_table ON sheep_table.dam_id = dam_table.sheep_id
LEFT  JOIN cluster_table ON cluster_table.id_clusternameid = sheep_cluster_table.id_clusterid
LEFT OUTER JOIN sheep_ebv_table ON sheep_table.sheep_id = sheep_ebv_table.sheep_id 
WHERE 
	eval_date LIKE "2022-09-%" 
	AND sheep_table.birth_date < "2022%"
	 AND sheep_ebv_table.ebv_date LIKE "2021-10%"
	--AND sheep_table.alert01 not like "Butcher%"
AND sheep_table.sex = 1
ORDER BY 
	cluster_table.cluster_name
	, overall_score DESC
	, sheep_table.birth_date
	, sheep_evaluation_table.id_evaluationid  ASC
```