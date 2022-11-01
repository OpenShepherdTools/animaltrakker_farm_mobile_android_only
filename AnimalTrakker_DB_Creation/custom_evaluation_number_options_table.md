## custom_evaluation_number_options_table
```SQL
CREATE TABLE "custom_evaluation_number_options_table"
	("id_customevaluationnumberoptionsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_traitid" INTEGER NOT NULL
	, "custom_eval_number" Integer NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (1,4,3);
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (2,7,4);
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (3,8,2);
```

