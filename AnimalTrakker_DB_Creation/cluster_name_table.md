---
publish: false
aliases: 
tags:
- 
---
## cluster_name_table
```SQL
CREATE TABLE "cluster_name_table"
	("id_clusternameid" INTEGER PRIMARY KEY
	, "cluster_name" TEXT NOT NULL
	, "id_clustercalculationtypeid" INTEGER NOT NULL
	, "cluster_calculation_id_contactsid" INTEGER NOT NULL
	, "cluster_name_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_clustercalculationtypeid) REFERENCES cluster_calculation_type_table(id_clustercalculationtypeid)
	, FOREIGN KEY (cluster_calculation_id_contactsid) REFERENCES contact_table (id_contactid)
	);
```

#wip decide if I will include defaults or not here
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO

```