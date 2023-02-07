## animal_drug_table
```SQL
CREATE TABLE "animal_drug_table"
	("id_animaldrugid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_drugid" INTEGER NOT NULL 
	, "drug_date_on" TEXT NOT NULL
	, "drug_time_on" TEXT NOT NULL
	, "drug_date_off" TEXT NOT NULL
	, "drug_time_off" TEXT NOT NULL
	, "drug_dosage" TEXT NOT NULL
	, "id_druglocationid" INTEGER NOT NULL 
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_drugid) REFERENCES drug_table(id_drugid)
	, FOREIGN KEY (id_druglocationid) REFERENCES drug_ocation_table(id_druglocationid)
	);
```