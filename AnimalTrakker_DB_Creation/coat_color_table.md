## coat_color_table
```SQL
CREATE TABLE "coat_color_table" 
	("id_coatcolorid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "coat_color" TEXT
	, "coat_color_abbrev" TEXT
	, "id_registry_id_contactsid" INTEGER
	, "coat_color_display_order" INTEGER
	)
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Black','Blk',1,1);
INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Red','Red',2,2);
```