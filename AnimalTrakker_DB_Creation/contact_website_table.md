---
publish: false
---
# contact_website_table
```SQL
CREATE TABLE "contact_website_table" 
	("id_contactwebsiteid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "contact_website" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table(id_contactid)
	);
```

Insert statements to pre-fill the table with defaults

```SQL
INSERT INTO contact_website_table(id_contactwebsiteid,id_contactid,contact_website, created, modified) VALUES (1,2,'www.animaltrakker.com', '', '');
INSERT INTO contact_website_table(id_contactwebsiteid,id_contactid,contact_website, created, modified) VALUES (2,12,'www.GeneCheck.com', '', '');
INSERT INTO contact_website_table(id_contactwebsiteid,id_contactid,contact_website, created, modified) VALUES (3,13,'https://www.flock54.co', '', '');

```