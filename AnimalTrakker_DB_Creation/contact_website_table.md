---
publish: false
---
# contact_website_table
```SQL
CREATE TABLE "contact_website_table" 
	("id_contactwebsiteid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "contact_website" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table(id_contactid)
	);
```