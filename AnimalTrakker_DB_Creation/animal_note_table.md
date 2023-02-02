## animal_note_table
```SQL
CREATE TABLE "animal_note_table" 
	("id_animalnoteid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "note_text" TEXT NOT NULL
	, "note_date" TEXT NOT NULL
	, "note_time" TEXT NOT NULL
	, "id_predefinednotesid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```