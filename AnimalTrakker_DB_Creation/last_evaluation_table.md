---
publish: false
aliases: 
tags:
- 
---
## last_evaluation_table
place to store the last set of evaluation criteria so we can reload it faster.
```SQL
CREATE TABLE "last_evaluation_table" 
	("id_lastevaluationid" INTEGER PRIMARY KEY
	, "id_evaluationtraitid" INTEGER NOT NULL
	, "id_unitsid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_evaluationtraitid) REFERENCES evaluation_trait_table (id_evaluationtraitid)
	, FOREIGN KEY (id_unitsid) REFERENCES units_table (id_unitsid)
	);
```

Insert statements to pre-fill the table with defaults. Set everything to zeros. Only 20 entries allowed in this table. That's the total number of evaluation items.
```SQL
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (1,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (2,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (3,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (4,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (5,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (6,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (7,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (8,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (9,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (10,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (11,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (12,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (13,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (14,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (15,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (16,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (17,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (18,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (19,0,0, '', '');
INSERT INTO last_evaluation_table(id_lastevaluationid,id_evaluationtraitid,id_unitsid, created, modified) VALUES (20,0,0, '', '');

```