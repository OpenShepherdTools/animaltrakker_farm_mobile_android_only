## contacs_veterinarian_license_table
```SQL
CREATE TABLE "contact_veterinarian_license_table" 
	("id_contactveterinarianlicenseid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, "vet_license_type" INTEGER NOT NULL
	, "vet_license_number" TEXT NOT NULL
	, "vet_license_state_submission_status" TEXT NOT NULL
	, "vet_license_state" INTEGER NOT NULL
	, "vet_license_expiration_date" TEXT NOT NULL
	);
```