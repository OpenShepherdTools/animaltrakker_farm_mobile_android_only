## animal_registration_table
```SQL
CREATE TABLE "animal_registration_table" 
	("id_animalregistrationid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "registration_number" TEXT NOT NULL
	, "registry_id_contactsid" INTEGER NOT NULL
	, "id_animalregistrationtypeid" INTEGER NOT NULL
	, "id_flockbookid" INTEGER NOT NULL
	, "registration_date" TEXT NOT NULL
	, "registration_description" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```