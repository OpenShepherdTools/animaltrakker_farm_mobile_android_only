---
publish: false
aliases: 
tags:
- 
---
## inbreeding_calculation_type_table
```SQL
CREATE TABLE "inbreeding_calculation_type_table"
	("id_inbreedingcalculationtypeid" INTEGER PRIMARY KEY
	, "inbreeding_calculation_type" TEXT NOT NULL
	, "inbreeding_calculation_type_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO inbreeding_calculation_type_table(id_inbreedingcalculationtypeid, inbreeding_calculation_type,inbreeding_calculation_type_display_order, created, modified) VALUES (1,'8 Generation Path',1, '', '');
INSERT INTO inbreeding_calculation_type_table(id_inbreedingcalculationtypeid, inbreeding_calculation_type,inbreeding_calculation_type_display_order, created, modified) VALUES (2,'8 Generation Wright\s',2, '', '');
INSERT INTO inbreeding_calculation_type_table(id_inbreedingcalculationtypeid, inbreeding_calculation_type,inbreeding_calculation_type_display_order, created, modified) VALUES (3,'Full Path',3, '', '');

```

#wip Need to see what the standard term is for genomic inbreeding based on DNA analysis.