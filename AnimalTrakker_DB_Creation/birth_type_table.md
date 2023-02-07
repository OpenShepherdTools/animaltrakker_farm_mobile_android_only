## birth_type_table
```SQL
CREATE TABLE "birth_type_table" 
	( "id_birthtypeid" INTEGER PRIMARY KEY
	, "birth_type" TEXT NOT NULL
	, "birth_type_abbrev" TEXT NOT NULL
	, "birth_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (1,'Single','S',1,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (2,'Twin','T',2,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (3,'Triplet','Tr',3,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (4,'Quadruplet','4',4,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (5,'Quintuplet','5',5,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (6,'Sextuplet','6',6,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (7,'Seven','7',7,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (8,'Eight','8',8,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (9,'Nine','9',9,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (10,'Ten','10',10,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (11,'Eleven','11',11,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (12,'Twelve','12',12,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (13,'Thirteen','13',13,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (14,'Fourteen','14',14,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (15,'Fifteen','15',15,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (16,'Sixteen','16',16,'','');
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (42,'Unknown','U',42,'','');
```