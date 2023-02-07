---
publish: false
aliases: 
tags:
- 
---
## id_remove_reason_table
```SQL
CREATE TABLE "id_remove_reason_table" 
	("id_idremovereasonid" INTEGER PRIMARY KEY
	, "id_remove_reason" TEXT NOT NULL
	, "id_remove_reason_display_order" INTEGER NOT NULL
	, "id_contactid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

![[../09_Attachments/2021-11-16_id_remove_reason_table.png]]
Insert statements to pre-fill the table with defaults. 
```SQL
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (1,'Lost',1,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (2,'Unreadable',2,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (3,'Infection',3,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (4,'Malfunction',4,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (5,'Incompatible with Management System',5,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (6,'Wore Off',6,1, '', '');
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactid, created, modified) VALUES (7,'Replaced',7,1, '', '');

```