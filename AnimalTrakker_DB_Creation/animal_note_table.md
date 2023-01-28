## animal_note_table
```SQL
CREATE TABLE "animal_note_table" 
	("id_animalnoteid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, "note_text" TEXT NOT NUll
	, "note_date" TEXT NOT NUll
	, "note_time" TEXT NOT NUll
	, "id_predefinednotesid" INTEGER NOT NUll
	)
```