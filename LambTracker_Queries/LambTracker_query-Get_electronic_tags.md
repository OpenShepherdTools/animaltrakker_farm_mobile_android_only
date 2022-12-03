---
publish: false
---
```SQL

SELECT 
	sheep_table.sheep_id
	,sheep_table.sheep_name
	, id_type_table.idtype_name
	, tag_colors_table.tag_color_name
	,id_info_table.id_infoid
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
	tag_type = 2
ORDER BY
 tag_date_off DESC
```