---
publish: false
aliases: 
tags:
- 
---
## tissue_sample_container_type_table
```SQL
CREATE TABLE "tissue_sample_container_type_table"
	( "id_tissuesamplecontainertypeid" INTEGER PRIMARY KEY
	, "tissue_sample_container_name" TEXT NOT NULL
	, "tissue_sample_container_abbrev" TEXT NOT NULL
	, "tissue_sample_container_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

![[../09_Attachments/2021-11-16_tissue_sample_container_type_table.png]]
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (1,1,'Purple Top Tube','Purple Top', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (2,2,'Red Top Tube','Red Top', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (3,3,'AllFlex TSU','TSU', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (4,4,'Formalin Preservative','Formalin', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (5,5,'Sample Bag','Bag', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (6,6,'Trich Tube','Trich', '', '');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev, created, modified)VALUES (7,7,'Plain Tube','Plain', '', '');

```