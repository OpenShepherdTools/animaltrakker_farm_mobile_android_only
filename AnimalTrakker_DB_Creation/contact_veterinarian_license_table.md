## contact_veterinarian_license_table
```SQL
CREATE TABLE "contact_veterinarian_license_table" 
	("id_contactveterinarianlicenseid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, "id_contactveterinarianlicensetypeid" INTEGER NOT NULL
	, "vet_license_number" TEXT NOT NULL
	, "vet_license_state_submission_status" TEXT NOT NULL
	, "vet_license_state" INTEGER NOT NULL
	, "vet_license_expiration_date" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)	
	, FOREIGN KEY (id_contactveterinarianlicensetypeid) REFERENCES contact_veterinarian_license_type_table (id_contactveterinarianlicensetypeid)	
	, FOREIGN KEY (vet_license_state) REFERENCES contact_state_table (id_contactstateid)
	);
```