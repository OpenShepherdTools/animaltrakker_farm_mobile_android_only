---
publish: false
aliases: 
tags:
- 
---
## embryo_stage_table
```SQL
CREATE TABLE "embryo_stage_table" 
	("id_embryostageid" INTEGER PRIMARY KEY
	, "embryo_stage_name" TEXT NOT NULL UNIQUE
	, "embryo_stage_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```