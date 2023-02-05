## contact_laboratory_table
```SQL
CREATE TABLE "contact_laboratory_table" 
	("id_contactlaboratoryid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, "laboratory_display_order" INTEGER NOT NULL
	, "lab_license_number" INTEGER NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```