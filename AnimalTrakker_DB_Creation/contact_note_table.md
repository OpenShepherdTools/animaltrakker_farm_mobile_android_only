## contact_note_table
```SQL
CREATE TABLE "contact_note_table" 
	("id_contactnoteid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "contact_note_date" TEXT NOT NULL
	, "contact_note_time" TEXT NOT NULL
	, "contact_note" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```