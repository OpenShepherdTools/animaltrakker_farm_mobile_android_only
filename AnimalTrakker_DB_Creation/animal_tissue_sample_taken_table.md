## animal_tissue_sample_taken_table
```SQL
CREATE TABLE "animal_tissue_sample_taken_table"
	( "id_animaltissuesampletakenid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_tissuesampletypeid" INTEGER NOT NULL
	, "tissue_sample_date" TEXT NOT NULL
	, "tissue_sample_time" TEXT NOT NULL
	, "id_tissuecontainertypeid" INTEGER NOT NULL
	, "tissue_sample_container_id" TEXT NOT NULL
	, "tissue_sample_container_exp_date" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```