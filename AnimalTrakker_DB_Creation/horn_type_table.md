---
publish: false
aliases: 
tags:
- 
---
## horn_type_table
```SQL
-- 	id_contactsid is a pointer to the registry that uses those horn types
-- Designed to allow different registries to have different names for various horn types.
CREATE TABLE "horn_type_table" 
	("id_horntypeid" INTEGER PRIMARY KEY
	, "id_contactsid" INTEGER NOT NULL
	, "horn_type" TEXT NOT NULL
	, "horn_type_abbrev" TEXT NOT NULL
	, "horn_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactsid) REFERENCES contacts_table(id_contactsid)
	);
```