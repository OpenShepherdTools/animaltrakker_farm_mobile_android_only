---
publish: false
aliases: 
tags:
- 
---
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
	, "owner_at_collection_id_contactid" INTEGER NOT NULL
	, "owner_id_contactid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (sire_id) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (dam_id) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_locationcollectedid) REFERENCES premise_table (id_premiseid)
	, FOREIGN KEY (id_embryofreezingmethodid) REFERENCES embryo_freezing_method_table (id_embryofreezingmethodid) 
	, FOREIGN KEY (id_embryogradeid) REFERENCES embryo_grade_table (id_embryogradeid)
	, FOREIGN KEY (id_embryostageid) REFERENCES embryo_stage_table (id_embryostageid)
	, FOREIGN KEY (id_vetcollectedid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_femalebreedingid) REFERENCES female_breeding_table (id_femalebreedingid)
	, FOREIGN KEY (owner_at_collection_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (owner_id_contactid) REFERENCES contact_table (id_contactid)
	);
```

May need to remove the breed to allow for percentage breed embryos.