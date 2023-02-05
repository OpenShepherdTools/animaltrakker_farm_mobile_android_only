## coat_color_table
```SQL
CREATE TABLE "coat_color_table" 
	("id_coatcolorid" INTEGER PRIMARY KEY
	, "coat_color" TEXT NOT NULL
	, "coat_color_abbrev" TEXT NOT NULL
	, "registry_id_contactid" INTEGER NOT NULL
	, "coat_color_display_order" INTEGER NOT NULL
		, FOREIGN KEY (registry_id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Black','Blk',1,1);
INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Red','Red',2,2);
```