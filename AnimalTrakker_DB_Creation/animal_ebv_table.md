## animal_ebv_table
Animals may have more than one system being used to calculate their EBVs. This table allows a single animal to have links to multiple systems. However, most will only be using one system to calculate the EBVs. The animal_ebv_id_number is the unique identifier used by the EBV system to identify an animal and is the link between the tables. 
```SQL
CREATE TABLE "animal_ebv_table"
	("id_animalebvid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "animal_ebv_id_number" TEXT NOT NULL
	, "id_ebvcalculationmethodid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_ebvcalculationmethodid) REFERENCES ebv_calculation_method_table(id_ebvcalculationmethodid)
	);
```
