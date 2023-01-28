## animal_inbreeding_table
```SQL
CREATE TABLE "animal_inbreeding_table" 
	("id_animalinbreedingid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, "inbreeding" REAL NOT NULL
	, "inbreeding_date" TEXT NOT NULL
	, "inbreeding_time" TEXT NOT NULL
	, "id_inbreedingcalculationtypeid" INTEGER NOT NULL REFERENCES inbreeding_calculation_type_table
	)
```
