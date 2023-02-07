---
publish: false
aliases: 
tags:
- 
---
## death_reason_table
```SQL
CREATE TABLE "death_reason_table" 
	("id_deathreasonid" INTEGER PRIMARY KEY
	, "death_reason" TEXT NOT NULL
	, "id_registry_id_contactid" INTEGER NOT NULL
	, "death_reason_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_registry_id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (1,'Died Unknown',12,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (2,'Died Old Age',8,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (3,'Died Predator',10,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (4,'Died Illness',5,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (5,'Died Injury',6,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (6,'Died Stillborn',11,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (7,'Died Birth Defect',1,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (8,'Died Meat',7,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (9,'Died Euthanized',4,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (10,'Died Dystocia',3,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (11,'Died Other',9,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (12,'Died Culled',2,25, '', '');
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactid, created, modified) VALUES (13,'Died Administrative',13,25, '', '');

```