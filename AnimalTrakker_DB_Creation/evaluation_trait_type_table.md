---
publish: false
aliases: 
tags:
- 
---
## evaluation_trait_type_table
```SQL
CREATE TABLE "evaluation_trait_type_table" 
	("id_evaluationtraittypeid" INTEGER PRIMARY KEY
	, "trait_type" TEXT NOT NULL
	, "trait_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults

```SQL
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order, created, modified) VALUES (1,'Score 1 to 5',1, '', '');
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order, created, modified) VALUES (2,'Real Value',2, '', '');
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order, created, modified) VALUES (3,'User List',3, '', '');
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order, created, modified) VALUES (4,'Calculated Real Value',4, '', '');

```