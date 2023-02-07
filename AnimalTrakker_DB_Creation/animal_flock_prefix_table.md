## animal_flock_prefix_table
```SQL
CREATE TABLE "animal_flock_prefix_table"
	("id_animalflockprefixid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_flockprefixid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_flockprefixid) REFERENCES flock_prefix_table(id_flockprefixid)
	);
```