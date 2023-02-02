## birthing_history_table
This was the lambing_history_table
```SQL
CREATE TABLE "birthing_history_table" 
	("id_birthinghistoryid" INTEGER PRIMARY KEY
	, "birthing_date" TEXT NOT NULL
	, "birthing_time" TEXT NOT NULL
	, "dam_id" INTEGER NOT NULL FOREIGN KEY (dam_id) REFERENCES animal_table(id_animalid)
	, "sire_id" INTEGER NOT NULL FOREIGN KEY (sire_id) REFERENCES animal_table(id_animalid)
	, "birthing_notes" TEXT NOT NULL
	, "animals_born" INTEGER NOT NULL
	, "animals_weaned" INTEGER NOT NULL
	, "gestation_length" INTEGER NOT NULL
	, "birthing_id_contactsid" INTEGER NOT NULL
	, "id_malebreedingid" INTEGER NOT NULL
	);
```