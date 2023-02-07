## animal_breed_table
Animals can have multiple breed entries each with a percentage for composites.
Coding to edit or insert a breed should ensure that the sum of the percentages never exceeds 100%

```SQL
CREATE TABLE "animal_breed_table" (
	"id_animalbreedid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_breedid" TEXT NOT NULL 
	, "breed_percentage" REAL  NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_breedid) REFERENCES breed_table(id_breedid)
	);
```