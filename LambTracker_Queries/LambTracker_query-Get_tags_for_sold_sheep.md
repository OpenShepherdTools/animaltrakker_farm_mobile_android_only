---
publish: false
---

```SQL
-- Get all tags that have been on a specific sheep or group of sheep

SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, id_info_table.id_infoid
	, id_type_table.idtype_name
	, tag_colors_table.tag_color_name
	, id_info_table.tag_number
	, id_location_table.id_location_name
	, id_info_table.tag_date_on  
	, id_info_table.tag_date_off  
	, id_remove_reason_table.id_remove_reason
FROM sheep_table 
	inner join id_info_table on sheep_table.sheep_id = id_info_table.sheep_id  
	left outer join tag_colors_table on id_info_table.tag_color_male = tag_colors_table.id_tagcolorsid 
	left outer join id_location_table on id_info_table.tag_location = id_location_table.id_locationid 
	inner join id_type_table on id_info_table.tag_type = id_type_table.id_typeid 
	LEFT OUTER JOIN id_remove_reason_table on id_info_table.id_removetagreasonid = id_remove_reason_table.id_idremovetagreasonid
		
WHERE 
	sheep_table.sheep_id = 10534
	OR sheep_table.sheep_id = 10823
	OR sheep_table.sheep_id = 11678
	OR sheep_table.sheep_id = 11686 
	OR sheep_table.sheep_id = 11236
 	OR sheep_table.sheep_id = 11253
	OR sheep_table.sheep_id = 11255
	OR sheep_table.sheep_id = 11256
	OR sheep_table.sheep_id = 11675
	OR sheep_table.sheep_id = 11676
	OR sheep_table.sheep_id = 11681
	OR sheep_table.sheep_id = 11685
	OR sheep_table.sheep_id = 11553
	OR sheep_table.sheep_id = 11530
	OR sheep_table.sheep_id = 11692

ORDER BY
	sheep_table.sheep_name
	, id_info_table.tag_date_on 
```
