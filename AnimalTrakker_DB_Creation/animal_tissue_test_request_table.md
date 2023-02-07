---
publish: false
aliases: 
tags:
- 
---
## animal_tissue_test_request_table
```SQL
CREATE TABLE "animal_tissue_test_request_table"
	( "id_animaltissuetestrequestid" INTEGER PRIMARY KEY
	, "id_animaltissuesampletakenid" INTEGER NOT NULL
	, "id_tissuetestid" INTEGER NOT NULL
	, "id_contactlaboratoryid" INTEGER NOT NULL
	, "tissue_sample_lab_accession_id" TEXT NOT NULL
	, "tissue_test_results" TEXT NOT NULL
	, "tissue_test_results_date" TEXT NOT NULL
	, "tissue_test_results_time" TEXT NOT NULL
	, "id_tissue_test_results_id_animalexternalfileid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animaltissuesampletakenid) REFERENCES animal_tissue_sample_taken_table (id_animaltissuesampletakenid)
	, FOREIGN KEY (id_tissuetestid) REFERENCES tissue_test_table (id_tissuetestid)
	, FOREIGN KEY (id_contactlaboratoryid) REFERENCES contact_laboratory_table (id_contactlaboratoryid)
	, FOREIGN KEY (id_tissue_test_results_id_animalexternalfileid) REFERENCES animal_external_file_table (id_animalexternalfileid)
	);
```