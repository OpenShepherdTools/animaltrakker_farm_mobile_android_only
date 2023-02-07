---
publish: false
aliases: 
tags:
- 
---
## evaluation_trait_table
```SQL
CREATE TABLE "evaluation_trait_table" 
	("id_evaluationtraitid" INTEGER PRIMARY KEY
	, "trait_name" TEXT NOT NULL
	, "id_evaluationtraittypeid" INTEGER NOT NULL
	, "evaluation_trait_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_evaluationtraittypeid) REFERENCES evaluation_trait_type_table (id_evaluationtraittypeid)
	);
```

Insert statements to pre-fill the table with defaults 
```SQL
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (1,'Scrotal Circumference in cm',2,1, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (2,'Sperm Motility % Motile',2,2, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (3,'Sperm Morphology % Normal',2,3, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (4,'Breeding Soundness Exam',3,1, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (5,'Weight',2,4, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (6,'Body Condition Score',2,5, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (7,'Optimal Ag Ram Test',3,2, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (8,'Simple Sort',3,3, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (9,'DEADS',1,1, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (10,'DetAbHeads',1,2, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (11,'KA',1,3, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (12,'LCOILS',1,4, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (13,'MPRs',1,5, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (14,'MPRs w/dr',1,6, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (15,'PD',1,7, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (16,'Pyriform',1,8, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (17,'Round',1,9, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (18,'Teratoid',1,10, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (19,'WBCs',1,11, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (20,'Epithelial Cells',1,12, '', '');
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order, created, modified) VALUES (21,'Scrotal Palpation',1,13, '', '');

```