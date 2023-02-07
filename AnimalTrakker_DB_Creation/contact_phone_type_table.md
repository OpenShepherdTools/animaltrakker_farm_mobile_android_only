---
publish: false
---
# contacts_phone_type_table
```SQL
CREATE TABLE "contact_phone_type_table" 
	("id_contactphonetypeid" INTEGER PRIMARY KEY
	, "phone_type" TEXT NOT NULL
	, "phone_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (1,'Primary',1, '', '');
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (2,'Work',2, '', '');
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (3,'Home',3, '', '');
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (4,'Mobile',4, '', '');
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (5,'Home Fax',5, '', '');
INSERT INTO
contact_phone_type_table (id_contactphonetypeid, phone_type, phone_type_display_order, created, modified)
VALUES (6,'Work Fax',6, '', '');

```