## coat_color_table
```SQL
CREATE TABLE "coat_color_table" 
	("id_coatcolorid" INTEGER PRIMARY KEY
	, "coat_color" TEXT NOT NULL
	, "coat_color_abbrev" TEXT NOT NULL
	, "id_registry_id_contactsid" INTEGER NOT NULL
	, "coat_color_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_registry_id_contactsid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO coat_color_table(id_coatcolorid, coat_color,coat_color_abbrev, id_registry_id_contactsid, coat_color_display_order, created, modified) VALUES (1,'Black','Blk',1,1,'','');
INSERT INTO coat_color_table(id_coatcolorid, coat_color,coat_color_abbrev, id_registry_id_contactsid, coat_color_display_order, created, modified) VALUES  (2,'Red','Red',2,2,'','');
```