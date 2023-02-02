## stored_embryo_table
```SQL
CREATE TABLE "stored_embryo_table" 
	("id_storedembryoid" INTEGER PRIMARY KEY
	, "sire_id" INTEGER NOT NULL
	, "dam_id" INTEGER NOT NULL
	, "number_embryos_total" INTEGER NOT NULL
	, "goblet_identifier" TEXT NOT NULL
	, "id_locationcollectedid" INTEGER NOT NULL
	, "date_collected" TEXT NOT NULL
	, "time_collected" TEXT NOT NULL
	, "date_female_estrus" TEXT NOT NULL
	, "id_embryofreezingmethodid" INTEGER NOT NULL
	, "id_embryogradeid" INTEGER NOT NULL
	, "id_embryostageid" INTEGER NOT NULL
	, "id_vetcollectedid" INTEGER NOT NULL
	, "number_embryos_per_straw" INTEGER NOT NULL
	, "id_femalebreedingid" INTEGER NOT NULL
	, "owner_id_contactsid" INTEGER NOT NULL
	, FOREIGN KEY (sire_id) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (dam_id) REFERENCES animal_table(id_animalid)
	);
```

May need to remove the breed to allow for percentage breed embryos.