---
publish: false
aliases: 
tags:
- 
---
# premise_type_table
```SQL
CREATE TABLE "premise_type_table"
	("id_premisetypeid" INTEGER PRIMARY KEY
	, "premise_type" TEXT NOT NULL
	, "premise_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO
premise_type_table(id_premisetypeid,premise_type,premise_display_order, created, modified)VALUES (1,'Physical',1, '', '');
INSERT INTO
premise_type_table(id_premisetypeid,premise_type,premise_display_order, created, modified)VALUES (2,'Mailing',2, '', '');
INSERT INTO
premise_type_table(id_premisetypeid,premise_type,premise_display_order, created, modified)VALUES (3,'Both',3, '', '');

```