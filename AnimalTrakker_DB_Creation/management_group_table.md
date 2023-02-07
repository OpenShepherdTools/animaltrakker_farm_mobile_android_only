---
publish: false
aliases: 
tags:
- 
---
## management_group_table
```SQL
CREATE TABLE "management_group_table" 
	("id_managementgroupid" INTEGER PRIMARY KEY 
	, "management_group" TEXT NOT NULL
	, "management_group_display_order" INTEGER NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactsid) REFERENCES contact_table (id_contactid)
	);
```