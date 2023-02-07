---
publish: false
aliases: 
tags:
- 
---
## scrapie_flock_table
Used for US sheep and goats for the official federal scrapie flock id number. 
```SQL
CREATE TABLE "scrapie_flock_table" 
	("id_scrapieflockid" INTEGER PRIMARY KEY
	, "scrapie_flockid" TEXT NOT NULL
	, "id_contactid" INTEGER NOT NULL
	, "scrapie_flock_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with beta test people their sheep
```SQL
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (1,'WY12002',1,5, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (2,'COGF03',1,1, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (3,'OR00431',1,3, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (4,'COWA67',1,2, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (5,'MT0151',1,4, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (6,'CA17415',1,6, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (7,'COMF20',1,7, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (8,'COSM08',1,8, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (9,'WY08020',1,9, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (10,'WY10004',1,10, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (11,'CODL54',14,11, '', '');
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactid,scrapie_flock_display_order, created, modified)VALUES (12,'CODL01',2,12, '', '');

```