## animal_tissue_test_request_table
```SQL
CREATE TABLE "animal_tissue_test_request_table"
	( "id_animaltissuetestrequestid" INTEGER PRIMARY KEY
	, "id_animaltissuesampletakenid" INTEGER NOT NULL
	, "id_tissuetestid" INTEGER NOT NULL
	, "id_lab_id_contactsid" INTEGER NOT NULL
	, "tissue_sample_lab_accession_id" TEXT NOT NULL
	, "tissue_test_results" TEXT NOT NULL
	, "tissue_test_results_date" TEXT NOT NULL
	, "tissue_test_results_time" TEXT NOT NULL
	, "id_tissue_test_results_id_animalexternalfileid" INTEGER NOT NULL
	);
```