---
publish: false
aliases: 
tags:
- 
---
## animal_registration_table
```SQL
CREATE TABLE "animal_registration_table" 
	("id_animalregistrationid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "animal_name" TEXT NOT NULL
	, "registration_number" TEXT NOT NULL
	, "id_registry_id_contactid" INTEGER NOT NULL
	, "id_animalregistrationtypeid" INTEGER NOT NULL
	, "id_flockbookid" INTEGER NOT NULL
	, "registration_date" TEXT NOT NULL
	, "registration_description" TEXT NOT NULL
	, "id_breeder_id_contactid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_registry_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_animalregistrationtypeid) REFERENCES registration_type_table (id_registrationtypeid)
	, FOREIGN KEY (id_flockbookid) REFERENCES flock_book_table (id_flockbookid)
	, FOREIGN KEY (id_breeder_id_contactid) REFERENCES contact_table (id_contactid)
	);
```

### Notes
Animals can be registered in several different registries. The names may be different among those registries. The definition of the breeder may also be different so we link to it here. 