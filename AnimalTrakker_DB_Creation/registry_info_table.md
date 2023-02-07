---
publish: false
aliases: 
tags:
- 
---
## registry_info_table
```SQL
CREATE TABLE "registry_info_table" 
	("id_registryinfoid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "registry_founded_date" TEXT NOT NULL
	, "registry_closed_date" TEXT NOT NULL
	, "registry_abbrev" TEXT NOT NULL
	, "id_speciesid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_speciesid) REFERENCES species_table (id_speciesid)
	);
```