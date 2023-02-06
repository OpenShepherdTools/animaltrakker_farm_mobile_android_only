---
publish: false 
---
## contact_premise_table

```SQL
CREATE TABLE "contact_premise_table" 
	("id_contactpremiseid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "id_premiseid" INTEGER NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_premiseid) REFERENCES premise_table (id_premiseid)
	);
```
