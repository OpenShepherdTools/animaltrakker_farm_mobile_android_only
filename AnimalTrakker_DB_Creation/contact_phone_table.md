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
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table(id_contactid)
	, FOREIGN KEY (id_contactphonetypeid) REFERENCES contact_phone_type_table(id_contactphonetypeid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (1,2,4,'970-201-0799', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (2,3,4,'970-527-3573', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (3,4,1,'303-869-9230', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (4,4,6,'303-869-9232', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (5,5,1,'970-297-1281', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (6,5,6,'970-297-0320', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (7,6,1,'719-254-6382', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (8,6,6,'719-254-6055', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (9,7,1,'970-243-0673', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (10,7,6,'970-242-0003', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (11,8,4,'970-261-0799', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (12,9,1,'970-824-6821', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (13,9,4,'970-326-8614', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (14,9,6,'970-824-7736', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (15,10,1,'970-327-0271', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (16,10,4,'970-708-9906', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (17,11,4,'970-231-2477', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (18,12,1,'970-472-9951', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (19,13,1,'970-629-1539', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (20,14,1,'970-874-8803', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (21,15,1,'970-249-0686', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (22,15,4,'970-209-0420', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (23,15,6,'970-249-0686', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (24,16,1,'802-353-6017', '', '');
INSERT INTO contact_phone_table(id_contactphoneid,id_contactid,id_contactphonetypeid,contact_phone, created, modified) VALUES (25,17,1,'970-640-7851', '', '');

```