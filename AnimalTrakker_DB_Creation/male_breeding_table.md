---
publish: false
---
## male_breeding_table
```SQL
CREATE TABLE "male_breeding_table" 
	("id_malebreedingid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL
	, "date_male_in" TEXT NOT NULL
	, "time_male_in" TEXT NOT NULL
	, "date_male_out" TEXT NOT NULL
	, "time_male_out" TEXT NOT NULL
	, "id_servicetypeid" INTEGER NOT NULL
	, "id_storedsemenid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```
