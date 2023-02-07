---
publish: false
aliases: 
tags:
- 
---
## id_color_table
```SQL
CREATE TABLE "id_color_table" 
	( "id_idcolorid" INTEGER PRIMARY KEY
	, "id_color_name" TEXT NOT NULL
	, "id_color_abbrev" TEXT NOT NULL
	, "id_color_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

![[../09_Attachments/2021-11-16_tag_colors_table.png]]
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (1,'Y','Yellow',2, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (2,'PR','Purple',9, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (3,'W','White',1, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (4,'MI','Mint',8, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified)
VALUES (5,'O','Orange',3, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (6,'P','Pink',4, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified)
VALUES (7,'BR','Brown',10, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (8,'R','Red',5, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (9,'G','Green',6, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (10,'B','Blue',7, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (11,'BK','Black',12, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (12,'GY','Grey',11, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (13,'M','Metal',13, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (14,'U','Unknown',14, '', '');
INSERT INTO id_color_table(id_idcolorid,id_color_abbrev,id_color_name,id_color_display_order, created, modified) 
VALUES (15,'NA','Not Applicable',15, '', '');

```

### Notes
#### Colors
The reason for the storage of different colors for the male and female portions of the tag is because the majority of livestock tags are 2 piece tags. The female and male portion can be and often are of different colors. 

Many ranchers use those options to code data on the animal in a clear visual way. 

For example I know one beef herd where each bull has a different color male part of the tag for his calves and the female part is a color for the year in which that calf was born. Just because my current dataset has few multicolor tags doesn’t mean that there won't be lots of them eventually.

Metal as a color is used so that for sheep that are shorn the fact there is a metal tag can be told to the shearers. Metal tags are hazardous to shearers and should be phased out but some flocks still use them. 