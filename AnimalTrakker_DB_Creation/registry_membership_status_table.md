---
publish: false
aliases: 
tags:
- 
---
## registry_membership_status_table
```SQL
--	id_contactid is for the registry that this membership status applies to
CREATE TABLE "registry_membership_status_table" 
	("id_registrymembershipstatusid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "membership_status" TEXT NOT NULL
	, "membership_status_abbrev" TEXT NOT NULL
	, "membership_status_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults 
```SQL
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactid,membership_status,membership_status_abbrev, membership_status_display_order, created, modified)
VALUES (1,1,'On Hold','H',2, '', '');
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactid,membership_status,membership_status_abbrev, membership_status_display_order, created, modified)
VALUES (2,1,'Active','A',1, '', '');
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactid,membership_status,membership_status_abbrev, membership_status_display_order, created, modified)
VALUES (3,1,'Resigned','R',3, '', '');

```

![[../09_Attachments/2021-11-16_registry_membership_status_table.png]]