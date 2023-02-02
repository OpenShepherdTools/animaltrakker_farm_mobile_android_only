## animal_location_history_table
```SQL
CREATE TABLE "animal_location_history_table" 
	("id_animallocationhistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "movement_date" TEXT NOT NULL
	, "from_id_contactsid" INTEGER NOT NULL
	, "to_id_contactsid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (from_id_contactsid) REFERENCES contacts_table(id_contactsid)
	, FOREIGN KEY (to_id_contactsid) REFERENCES contacts_table(id_contactsid)
	);
```