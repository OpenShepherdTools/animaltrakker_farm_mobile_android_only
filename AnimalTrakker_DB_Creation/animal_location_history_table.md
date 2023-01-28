## animal_location_history_table
```SQL
CREATE TABLE "animal_location_history_table" 
	("id_animallocationhistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, "movement_date" TEXT NOT NUll
	, "from_id_contactsid" INTEGER NOT NUll
	, "to_id_contactsid" INTEGER NOT NUll
	)
```