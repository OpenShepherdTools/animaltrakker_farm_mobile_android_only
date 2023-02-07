---
publish: false
aliases: 
tags:
- 
---
## custom_evaluation_number_options_table
```SQL
CREATE TABLE "custom_evaluation_number_options_table"
	("id_customevaluationnumberoptionsid" INTEGER PRIMARY KEY
	, "id_evaluationtraitid" INTEGER NOT NULL
	, "custom_eval_number" Integer NOT NULL --Number of choices for the custom evaluation
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_evaluationtraitid) REFERENCES evaluation_trait_table(id_evaluationtraitid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_evaluationtraitid,custom_eval_number, created, modified) VALUES (1,4,3, '', '');
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_evaluationtraitid,custom_eval_number, created, modified) VALUES (2,7,4, '', '');
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_evaluationtraitid,custom_eval_number, created, modified) VALUES (3,8,2, '', '');

```

