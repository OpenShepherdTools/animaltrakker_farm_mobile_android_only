---
publish: false
---
```SQL
--	Get notes for a specific sheep or group of sheep
--	Used to fill in the individual sheep record when we sell sheep
SELECT 
	sheep_table.sheep_id
	, sheep_table.sheep_name
	, sheep_note_table.note_date
	, sheep_note_table.note_time
	, sheep_note_table.note_text
	, predefined_notes_table.predefined_note_text  
FROM sheep_table 
JOIN sheep_note_table ON sheep_table.sheep_id = sheep_note_table.sheep_id
LEFT OUTER JOIN predefined_notes_table 
	ON sheep_note_table.id_predefinednotesid01 = predefined_notes_table.id_predefinednotesid
WHERE 
--	Edit the number to be the sheep_id of the sheep in question. 
	sheep_table.sheep_id = 1348
	OR sheep_table.sheep_id = 1530
	OR sheep_table.sheep_id = 1556
	OR sheep_table.sheep_id = 1561 
	OR sheep_table.sheep_id = 5252
 	OR sheep_table.sheep_id = 5255
	OR sheep_table.sheep_id = 5261
	OR sheep_table.sheep_id = 5262
	OR sheep_table.sheep_id = 5268
	OR sheep_table.sheep_id = 5285
	OR sheep_table.sheep_id = 5287
	OR sheep_table.sheep_id = 5288
	OR sheep_table.sheep_id = 5290
ORDER BY 
 	sheep_table.sheep_name ASC
	, sheep_note_table.note_date
	, sheep_note_table.note_time
```
