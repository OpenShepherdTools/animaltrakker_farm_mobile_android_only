## animal_horn_type_table
```SQL
CREATE TABLE "animal_horn_type_table"
	("id_animalhorntypeid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_horntypeid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```