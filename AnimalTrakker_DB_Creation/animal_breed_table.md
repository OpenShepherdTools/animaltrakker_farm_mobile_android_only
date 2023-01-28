## animal_breed_table
Animals can have multiple breed entries each with a percentage for composites.
```SQL
CREATE TABLE "animal_breed_table" (
	"id_animalbreedid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, "id_breedid" TEXT NOT NULL FOREIGN KEY (id_breedid) REFERENCES breed_table(id_breedid)
	, "breed_percentage" REAL  NOT NULL
	)
```