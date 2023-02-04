---
publish: false
---
# contact_phone_table
```SQL
CREATE TABLE "contact_phone_table" 
	("id_contactphoneid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "id_contactphonetypeid"INTEGER NOT NULL
	, "contact_phone" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table(id_contactid)
	, FOREIGN KEY (id_contactphonetypeid) REFERENCES contact_phone_type_table(id_contactphonetypeid)
	);
```
