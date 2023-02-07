---
publish: false
---
# contact_email_type_table
```SQL
CREATE TABLE "contact_email_type_table" 
	("id_contactemailtypeid" INTEGER PRIMARY KEY
	, "email_type" TEXT NOT NULL
	, "email_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO
contact_email_type_table (id_contactemailtypeid, email_type, email_type_display_order, created, modified)
VALUES (1,'Primary',1, '', '');
INSERT INTO
contact_email_type_table (id_contactemailtypeid, email_type, email_type_display_order, created, modified)
VALUES (2,'Work',2, '', '');
INSERT INTO
contact_email_type_table (id_contactemailtypeid, email_type, email_type_display_order, created, modified)
VALUES (3,'Home',3, '', '');

```