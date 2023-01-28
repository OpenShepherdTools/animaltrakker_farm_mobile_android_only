## registry_info_table
```SQL
CREATE TABLE "registry_info_table" 
	("id_registryinfoid" INTEGER PRIMARY KEY
	, "id_contactsid" INTEGER NOT NULL
	, "registry_founded_date" TEXT NOT NULL
	, "registry_closed_date" TEXT NOT NULL
	, "registry_abbrev" TEXT NOT NULL
	, "id_speciesid" INTEGER NOT NULL
	);
```