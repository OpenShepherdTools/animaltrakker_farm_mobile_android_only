## contact_laboratory_table
```SQL
CREATE TABLE "contact_laboratory_table" 
	("id_contactlaboratoryid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, "laboratory_display_order" INTEGER NOT NULL
	, "lab_license_number" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (1,4,3,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (2,5,2,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (3,6,4,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (4,7,1,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (5,11,5,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (6,12,6,'');
INSERT INTO contact_laboratory_table (id_contactlaboratoryid, id_contactid, laboratory_display_order, lab_license_number) VALUES (7,13,7,'');
```