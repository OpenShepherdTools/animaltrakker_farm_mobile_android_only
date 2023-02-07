---
publish: false
aliases: 
tags:
- 
---
## registration_type_table
```SQL
--	id_contactsid is for the registry that this registration type applies to
CREATE TABLE "registration_type_table" 
	("id_registrationtypeid" INTEGER PRIMARY KEY
	, "registry_id_contactid" INTEGER NOT NULL
	, "registration_type" TEXT NOT NULL
	, "registration_type_abbrev" TEXT NOT NULL
	, "registration_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (registry_id_contactid) REFERENCES contact_table (id_contactid)
	);
```