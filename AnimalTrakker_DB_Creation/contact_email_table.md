---
publish: false
---
# contact_email_table
```SQL
CREATE TABLE "contact_email_table" 
	("id_contactemailid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "id_contactemailtypeid"INTEGER NOT NULL
	, "contact_email" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_contactemailtypeid) REFERENCES contact_email_type_table (id_contactemailtypeid)
	);
```
