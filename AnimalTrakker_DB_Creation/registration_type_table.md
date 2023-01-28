## registration_type_table
```SQL
--	id_contactsid is for the registry that this registration type applies to
CREATE TABLE "registration_type_table" 
	("id_registrationtypeid" INTEGER PRIMARY KEY
	, "id_contactsid" INTEGER NOT NULL
	, "registration_type" TEXT NOT NULL
	, "registration_type_abbrev" TEXT NOT NULL
	, "registration_type_display_order" INTEGER NOT NULL
	);
```