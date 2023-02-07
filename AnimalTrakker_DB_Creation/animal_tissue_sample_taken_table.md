---
publish: false
aliases: 
tags:
- 
---
## animal_tissue_sample_taken_table
```SQL
CREATE TABLE "animal_tissue_sample_taken_table"
	( "id_animaltissuesampletakenid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_tissuesampletypeid" INTEGER NOT NULL
	, "tissue_sample_date" TEXT NOT NULL
	, "tissue_sample_time" TEXT NOT NULL
	, "id_tissuesamplecontainertypeid" INTEGER NOT NULL
	, "tissue_sample_container_id" TEXT NOT NULL
	, "tissue_sample_container_exp_date" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (id_tissuesampletypeid) REFERENCES tissue_sample_type_table (id_tissuesampletypeid)
	, FOREIGN KEY (id_tissuesamplecontainertypeid) REFERENCES tissue_sample_container_type_table (id_tissuesamplecontainertypeid)
	);
```