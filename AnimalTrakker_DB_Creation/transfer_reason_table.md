---
publish: false
aliases: 
tags:
- 
---
## transfer_reason_table
```SQL
CREATE TABLE "transfer_reason_table" 
	("id_transferreasonid" INTEGER PRIMARY KEY
	, "transfer_reason" TEXT NOT NULL
	, "id_contactid" INTEGER NOT NULL
	, "transfer_reason_display_order" INTEGER NOT NULL 
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

![[../09_Attachments/2021-11-16_transfer_reason_table.png]]
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactid, created, modified) VALUES (1,'Sold Breeding',1,1, '', '');
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactid, created, modified) VALUES (2,'Sold Meat',2,1, '', '');
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactid, created, modified) VALUES (3,'Sold Unregistered',3,1, '', '');
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactid, created, modified) VALUES (4,'Natural Addition',4,1, '', '');

```