## animal_location_history_table
```SQL
CREATE TABLE "animal_location_history_table" 
	("id_animallocationhistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "movement_date" TEXT NOT NULL
	, "from_id_premiseid" INTEGER NOT NULL
	, "to_id_premiseid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (from_id_premiseid) REFERENCES premise_table(id_premiseid)
	, FOREIGN KEY (to_id_premiseid) REFERENCES premise_table(id_premiseid)
	);
```