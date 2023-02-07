---
publish: false 
---
## contact_premise_table

```SQL
CREATE TABLE "contact_premise_table" 
	("id_contactpremiseid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "id_premiseid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_premiseid) REFERENCES premise_table (id_premiseid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (1,2,1, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (2,3,2, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (3,4,3, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (4,5,4, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (5,6,5, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (6,7,6, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (7,8,7, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (8,9,8, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (9,10,9, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (10,11,10, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (11,12,11, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (12,13,12, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (13,14,13, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (14,15,14, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (15,16,15, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (16,17,16, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (17,18,17, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (18,10,18, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (19,18,19, '', '');
INSERT INTO contact_premise_table(id_contactpremiseid,id_contactid,id_premiseid, created, modified) VALUES (20,3,20, '', '');

```