## contacts_title_table
```SQL
CREATE TABLE "contact_title_table" 
	("id_contacttitleid" INTEGER PRIMARY KEY
	, "contact_title" TEXT NOT NULL
	, "contact_title_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO 
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified) 
VALUES (1,'Mr.',3, '', '');
INSERT INTO
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified)
VALUES (2,'Ms.',1, '', '');
INSERT INTO 
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified)
VALUES (3,'Mrs.',2, '', '');
INSERT INTO 
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified) 
VALUES (4,'Mr. and Mrs.',4, '', '');
INSERT INTO 
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified) 
VALUES (5,'Dr.',5, '', '');
INSERT INTO
contact_title_table(id_contacttitleid,contact_title,contact_title_display_order, created, modified)
VALUES (6,'Unknown',6, '', '');

```