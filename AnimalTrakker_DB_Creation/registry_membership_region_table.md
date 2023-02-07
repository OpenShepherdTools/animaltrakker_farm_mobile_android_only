---
publish: false
aliases: 
tags:
- 
---
## registry_membership_region_table
```SQL
--	id_contactid is for the registry that uses this region definition.
CREATE TABLE "registry_membership_region_table" 
	("id_registrymembershipregionid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "membership_region" TEXT NOT NULL
	, "membership_region_number" INTEGER NOT NULL
	, "membership_region_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults. Initially set as US timezones.
```SQL
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (1,1,'Eastern',1,1, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (2,1,'Central',2,2, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (3,1,'Mountain',3,3, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (4,1,'Pacific',4,4, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (5,1,'Alaskan',5,5, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (6,1,'Hawaii-Aleutian',6,6, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (7,1,'Canada',7,7, '', '');
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactid,membership_region,membership_region_number, membership_region_display_order, created, modified)
VALUES (8,1,'Overseas',8,8, '', '');

```