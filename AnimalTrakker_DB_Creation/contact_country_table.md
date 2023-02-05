## contact_country_table
```SQL
CREATE TABLE "contact_country_table" 
	("id_contactcountryid" INTEGER PRIMARY KEY
	, "country_name" TEXT NOT NULL
	, "country_abbrev" TEXT NOT NULL
	, "country_name_display_order" INTEGER NOT NULL 
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_name_display_order) VALUES (1,'United States','US',1);
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_name_display_order) VALUES (2,'Canada','Can',2);
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_name_display_order) VALUES (3,'United Kingdom','UK',3);
INSERT INTO contact_country_table(id_contactcountryid,country_name,country_abbrev,country_name_display_order) VALUES (4,'Mexico','Mex',4);
```