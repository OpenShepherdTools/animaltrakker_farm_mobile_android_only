---
publish: false
aliases: 
tags:
- 
---
## farm_location_table
```SQL
CREATE TABLE "farm_location_table" 
	("id_farmlocationid" INTEGER PRIMARY KEY
	, "farm_location_name" TEXT NOT NULL
	, "farm_location_abbreviation" TEXT NOT NULL
	, "id_premiseid" INTEGER NOT NULL
	, "farm_location_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_premiseid) REFERENCES premise_table (id_premiseid)
	);
```