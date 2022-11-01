## predefined_notes_table
```SQL
CREATE TABLE "predefined_notes_table" 
	("id_predefinednotesid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "predefined_note_text" TEXT NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "predefined_note_display_order" INTEGER NOT NULL
	);
```

Insert statements to pre-fill the table with defaults. 
```SQL
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (1,'Cull',11,4);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (2,'Dilute Sample',11,1);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (3,'Retest or Cull',11,3);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (4,'Urine in Sample',11,2);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (5,'Retest',11,5);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (6,'Excellent Semen',11,6);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (7,'Shorts',11,7);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (8,'Good Semen',11,8);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (9,'Slightly Thin',11,9);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (10,'Small Scrotum',11,10);
```