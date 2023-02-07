---
publish: false
aliases: 
tags:
- 
---
## predefined_notes_table
Predefined notes are associated  with individuals, registries, veterinarians and labs. They are general purpose and can be used for all sorts of thing. They are generally for when the same type of note is going to be used frequently to avoid differences in spelling, capitalization etc. 
```SQL
CREATE TABLE "predefined_notes_table" 
	("id_predefinednotesid" INTEGER PRIMARY KEY 
	, "predefined_note_text" TEXT NOT NULL
	, "id_contactid" INTEGER NOT NULL
	, "predefined_note_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults. 
```SQL
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (1,'Cull',11,4, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (2,'Dilute Sample',11,1, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (3,'Retest or Cull',11,3, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (4,'Urine in Sample',11,2, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (5,'Retest',11,5, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (6,'Excellent Semen',11,6, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (7,'Shorts',11,7, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (8,'Good Semen',11,8, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (9,'Slightly Thin',11,9, '', '');
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactid,predefined_note_display_order, created, modified) 
VALUES (10,'Small Scrotum',11,10, '', '');

```