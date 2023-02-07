---
publish: false
aliases: 
tags:
- 
---
## female_breeding_table
```SQL
CREATE TABLE "female_breeding_table" 
	("id_femalebreedingid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_malebreedingid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_malebreedingid) REFERENCES male_breeding_table(id_malebreedingid)
	);
```