## animal_farm_location_history_table
```SQL
CREATE TABLE "animal_farm_location_history_table"
	("id_animalfarmlocationhistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_farmlocationid" INTEGER NOT NULL 
	, "farm_location_date_in" TEXT NOT NULL 
	, "farm_location_date_out" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_farmlocationid) REFERENCES farm_location_table(id_farmlocationid)
	);
```