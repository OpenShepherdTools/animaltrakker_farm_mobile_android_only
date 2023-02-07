## animal_inbreeding_table
```SQL
CREATE TABLE "animal_inbreeding_table" 
	("id_animalinbreedingid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "inbreeding" REAL NOT NULL
	, "inbreeding_date" TEXT NOT NULL
	, "inbreeding_time" TEXT NOT NULL
	, "id_inbreedingcalculationtypeid" INTEGER NOT NULL 
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_inbreedingcalculationtypeid) REFERENCES inbreeding_calculation_type_table(id_inbreedingcalculationtypeid)
	);
```
