---
publish: false
aliases: 
tags:
- 
---
## contact_table

```SQL
CREATE TABLE "contact_table" 
	("id_contactid" INTEGER PRIMARY KEY
	, "contact_last_name" TEXT NOT NULL
	, "contact_first_name" TEXT NOT NULL
	, "contact_middle_name" TEXT NOT NULL
	, "contact_title" INTEGER NOT NULL
	, "contact_company" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults 

This would be so much easier if the UUID was already implemented but I am not sure I should do it all at once.

```SQL
INSERT INTO contact_table
	(id_contactid
	, contact_last_name
	, contact_first_name
	, contact_middle_name
	, contact_title
	, contact_company
	, created
	, modified)
	VALUES (1, "Unknown", "", "", "", "Unknown", '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (2,'Love','Dan','',5,'', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (3,'McGuire','Oogie','',2,'Weyr Associates, LLC', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (4,'Brigner','Tiffany','','','CO Animal Health Laboratory', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (5,'','','','','CSU Fort Collins Laboratory', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (6,'','','','','Rocky Ford Vet. Diag. Lab.', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (7,'','','','','CSU Western Slope Vet. Diag. Lab.', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (8,'Rolfe','Pete','',5,'', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (9,'Raftopoulos','Steve and Toni','','','Two Bar Sheep Company', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (10,'Lamers','Terri','','','Snyder Ranches, LLC', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (11,'Parsons','Geri','','','Optimal Livestock', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (12,'','','','','Gene Check, Inc.', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (13,'Isaacs','Karissa','','','Flock 54 Superior Farms', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (14,'Sperry','Joe','','','Sperry Livestock Corporation', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (15,'Etchart','Ernie and George','','','Etchart Livestock, Inc', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (16,'Smith','Caleb','','','', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (17,'Kuntz DVM','David','',5,'', '', '');
INSERT INTO contact_table(id_contactid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company, created, modified) VALUES (18,'','','','','Pot of Gold', '', '');

```