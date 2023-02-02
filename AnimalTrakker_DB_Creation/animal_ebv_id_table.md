## animal_ebv_id_table
```SQL
CREATE TABLE "animal_ebv_id_table"
	("id_animalebvid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "animal_ebv_id" TEXT NOT NULL
	, "id_ebvcalculationtypeid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```

#wip Need to figure out why I had animal_ebv_id in here. There can be different EBV tables for each species so we need not only the name of the method used to calculate it but which is the actual table to use for this animal as well. I need to think on this a bit more. 