---
publish: false
aliases: 
tags:
- 
---
## animal_table
#wip Does the sex need to be in a separate table to account for castrations or spaying?

Per veterinarian and rancher inputs Where exact birthdates are not known we impute a birth date. For age and month data inputs the birth date is presumed to be the first day of that month. For year only inputs the birth date is assumes to be 01 January of that year. This is the standard practice for animal births. 

Obviously pedigree breeders are more likely to have more accurate birthdates but we have to account for the commercial folks as well. 

```SQL
--	The sire_id and dam_id are pointers into this table
-- 	id_breeder_id_contactsid is a pointer into the contact table of the person and location that is the breeder. 
CREATE TABLE "animal_table" 
	("id_animalid" INTEGER PRIMARY KEY
	, "animal_name" TEXT NOT NULL
	, "id_sexid" INTEGER NOT NULL
	, "birth_date" TEXT NOT NULL
	, "birth_time" TEXT NOT NULL
	, "id_birthtypeid" INTEGER NOT NULL
	, "birth_weight" REAL NOT NULL
	, "birth_weight_id_unitsid" INTEGER NOT NULL
	, "id_animal_birthinghistoryid" INTEGER NOT NULL
	, "birth_order" INTEGER NOT NULL 
	, "rear_type" INTEGER NOT NULL
	, "weaned_date" TEXT NOT NULL
	, "death_date" TEXT NOT NULL
	, "id_deathreasonid" INTEGER NOT NULL
	, "sire_id" INTEGER NOT NULL 
	, "dam_id" INTEGER NOT NULL 
	, "foster_dam_id" INTEGER NOT NULL -- after birth
	, "surrogate_dam_id" INTEGER NOT NULL --embryo transfer recipient dam
	, "hand_reared" INTEGER NOT NULL -- Boolean TRUE = 1 if the animal was hand reared
	, "id_breeder_id_contactid" INTEGER NOT NULL
	, "id_managementgroupid" INTEGER NOT NULL
	, "alert" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_birthtypeid) REFERENCES birth_type_table (id_birthtypeid)
	, FOREIGN KEY (birth_weight_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (birth_weight_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (id_animal_birthinghistoryid) REFERENCES animal_birthing_history_table (id_animal_birthinghistoryid)
	FOREIGN KEY (rear_type) REFERENCES birth_type_table (id_birthtypeid)
	FOREIGN KEY (id_deathreasonid) REFERENCES death_reason_table (id_deathreasonid)
	, FOREIGN KEY (sire_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (foster_dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (surrogate_dam_id) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (id_breeder_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_managementgroupid) REFERENCES management_group_table (id_managementgroupid)
	);
```