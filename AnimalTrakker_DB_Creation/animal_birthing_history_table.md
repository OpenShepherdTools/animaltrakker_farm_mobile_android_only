---
publish: false
aliases: 
tags:
- 
---
## animal_birthing_history_table

```SQL
CREATE TABLE "animal_birthing_history_table" 
	("id_animal_birthinghistoryid" INTEGER PRIMARY KEY
	, "birthing_date" TEXT NOT NULL
	, "birthing_time" TEXT NOT NULL
	, "sire_id" INTEGER NOT NULL 
	, "dam_id" INTEGER NOT NULL 
	, "foster_dam_id" INTEGER NOT NULL -- after birth
	, "surrogate_dam_id" INTEGER NOT NULL --embryo transfer recipient dam
	, "birthing_notes" TEXT NOT NULL
	, "animals_born" INTEGER NOT NULL
	, "animals_weaned" INTEGER NOT NULL
	, "gestation_length" INTEGER NOT NULL
	, "id_birthing_id_contactsid" INTEGER NOT NULL
	, "id_malebreedingid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (sire_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (foster_dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (surrogate_dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (id_birthing_id_contactsid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_malebreedingid) REFERENCES male_breeding_table (id_malebreedingid)
	);
```
### Notes
This was originally called the lambing history table. 