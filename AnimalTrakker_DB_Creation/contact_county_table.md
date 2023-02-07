## contact_county_table
```SQL
CREATE TABLE "contact_county_table" 
	("id_contactcountyid" INTEGER PRIMARY KEY
	, "county_name" TEXT NOT NULL
	, "county_abbrev" TEXT NOT NULL
	, "id_contactstateid"  INTEGER NOT NULL
	, "contact_county_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (1,'Adams','AD',6,1, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (2,'Alamosa','AL',6,2, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (3,'Arapahoe','AR',6,3, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (4,'Archuleta','AU',6,4, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (5,'Baca','BC',6,5, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (6,'Bent','BN',6,6, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (7,'Boulder','BL',6,7, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (8,'Broomfield','BR',6,8, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (9,'Chaffee','CF',6,9, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (10,'Cheyenne','CY',6,10, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (11,'Clear Creek','CC',6,11, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (12,'Conejos','CN',6,12, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (13,'Costilla','CS',6,13, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (14,'Crowley','CR',6,14, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (15,'Custer','CT',6,15, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (16,'Delta','DL',6,16, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (17,'Denver','DN',6,17, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (18,'Dolores','DO',6,18, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (19,'Douglas','DG',6,19, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (20,'Eagle','EG',6,20, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (21,'El Paso','EP',6,21, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (22,'Elbert','EL',6,22, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (23,'Fremont','FR',6,23, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (24,'Garfield','GF',6,24, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (25,'Gilpin','GP',6,25, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (26,'Grand','GR',6,26, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (27,'Gunnison','GU',6,27, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (28,'Hinsdale','HN',6,28, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (29,'Huerfano','HF',6,29, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (30,'Jackson','JL',6,30, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (31,'Jefferson','JF',6,31, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (32,'Kiowa','KI',6,32, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (33,'Kit Carson','KC',6,33, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (34,'La Plata','LP',6,40, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (35,'Lake','LK',6,35, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (36,'Larimer','LR',6,36, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (37,'Las Animas','LA',6,37, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (38,'Lincoln','LN',6,38, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (39,'Logan','LO',6,39, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (40,'Mesa','ME',6,40, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (41,'Mineral','MN',6,41, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES (42,'Moffat','MO',6,42, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(43,'Montezuma','MZ',6,43, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(44,'Montrose','MO',6,44, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(45,'Morgan','MR',6,45, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(46,'Otero','OT',6,46, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(47,'Ouray','OU',6,47, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(48,'Park','PK',6,48, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(49,'Phillips','PH',6,49, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(50,'Pitkin','PT',6,50, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(51,'Prowers','PR',6,51, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(52,'Pueblo','PB',6,52, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(53,'Rio Blanco','RB',6,53, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(54,'Rio Grande','RG',6,54, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(55,'Routt','RT',6,55, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(56,'Saguache','SA',6,56, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(57,'San Juan','SJ',6,57, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(58,'San Miguel','SM',6,58, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(59,'Sedgwick','SE',6,59, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(60,'Summit','ST',6,60, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(61,'Teller','TL',6,61, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(62,'Washington','WA',6,62, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(63,'Weld','WE',6,63, '', '');
INSERT INTO contact_county_table(id_contactcountyid,county_name,county_abbrev,id_contactstateid,contact_county_display_order, created, modified) VALUES(64,'Yuma','YU',6,64, '', '');
 
 ```