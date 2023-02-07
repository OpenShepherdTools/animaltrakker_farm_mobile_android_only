---
publish: false
aliases: 
tags:
- 
---
## custom_evaluation_traits_table
```SQL
CREATE TABLE "custom_evaluation_traits_table" 
	("id_custom_evaluationtraitsid" INTEGER PRIMARY KEY
	, "id_evaluationtraitid" INTEGER NOT NULL
	, "custom_evaluation_item" TEXT NOT NULL
	, "custom_evaluation_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_evaluationtraitid) REFERENCES evaluation_trait_table (id_evaluationtraitid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (1,4,'Satisfactory',1, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (2,4,'Unsatisfactory',2, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (3,4,'Recheck',3, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (4,7,'Excellent',1, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (5,7,'Satisfactory',2, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (6,7,'Questionable',3, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (7,7,'Unsatisfactory',4, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (8,8,'Keep',1, '', '');
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_evaluationtraitid,custom_evaluation_item,custom_evaluation_order, created, modified) 
VALUES (9,8,'Ship',2, '', '');

```