## animal_inbreeding_table
```SQL
CREATE TABLE "animal_inbreeding_table" 
	("id_animalinbreedingid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, "inbreeding" REAL NOT NUll
	, "inbreeding_date" TEXT NOT NUll
	, "inbreeding_time" TEXT NOT NUll
	, "id_inbreedingcalculationtypeid" INTEGER NOT NULL REFERENCES inbreeding_calculation_type_table
	)
```
