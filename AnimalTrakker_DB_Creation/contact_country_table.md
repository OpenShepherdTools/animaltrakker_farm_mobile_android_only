## contact_country_table
```SQL
CREATE TABLE "contact_country_table" 
	("id_contactcountryid" INTEGER PRIMARY KEY
	, "country_name" TEXT NOT NULL
	, "country_abbrev" TEXT NOT NULL
	, "country_eid_prefix" INTEGER NOT NULL
	, "country_name_display_order" INTEGER NOT NULL 
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_eid_prefix,country_name_display_order, created, modified) VALUES (1,'United States','US',840,1,'','');
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_eid_prefix,country_name_display_order, created, modified) VALUES (2,'Canada','Can',124,2,'','');
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_eid_prefix,country_name_display_order, created, modified) VALUES (3,'United Kingdom','UK',826,3,'','');
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_eid_prefix,country_name_display_order, created, modified) VALUES (4,'Mexico','Mex',484,4,'','');
```