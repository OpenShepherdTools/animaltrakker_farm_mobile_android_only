---
publish: false
aliases: 
tags:
- 
---
## stored_semen_table
```SQL
CREATE TABLE "stored_semen_table" 
	("id_storedsemenid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "number_straws" INTEGER NOT NULL
	, "straws_per_insemination" TEXT NOT NULL 
	, "id_semenextenderid" INTEGER NOT NULL
	, "post_thaw_motility" REAL NOT NULL
	, "post_thaw_progressive_motility" REAL NOT NULL
	, "motile_sperm_per_insemination" INTEGER NOT NULL
	, "goblet_identifier" TEXT NOT NULL
	, "id_locationcollectedid" INTEGER NOT NULL
	, "date_collected" TEXT NOT NULL
	, "time_collected" TEXT NOT NULL
	, "owner_at_collection_id_contactid" INTEGER NOT NULL
	, "owner_id_contactid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (id_semenextenderid) REFERENCES semen_extender_table (id_semenextenderid)
	, FOREIGN KEY (id_locationcollectedid) REFERENCES premise_table (id_premiseid)
	, FOREIGN KEY (owner_at_collection_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (owner_id_contactid) REFERENCES contact_table (id_contactid)
	);
```

May need to remove the breed to allow for percentage breed semen.