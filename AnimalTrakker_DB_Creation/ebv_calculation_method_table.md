---
publish: false
aliases: 
tags:
- 
---
## ebv_calculation_method_table
This stores the table names for where the various EBV data are located for each type of EMB data. The reason is that different systems report things differently and different things so we need to know what the options are. The species is defined by the animals that link to this table for their data. 
```SQL
CREATE TABLE "ebv_calculation_method_table"
	("id_ebvcalculationmethodid" INTEGER PRIMARY KEY
	, "ebv_table_name" TEXT NOT NULL
	, "ebv_calculation_method_abbreviation" TEXT NOT NULL
	, "ebv_calculation_method_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_table_name,ebv_calculation_method_abbreviation,ebv_calculation_method_display_order, created, modified) 
VALUES (1,'sheep_nsip_ebv_table','NSIP',3, '', '');
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_table_name,ebv_calculation_method_abbreviation,ebv_calculation_method_display_order, created, modified) 
VALUES (2,'sheep_lambplan_ebv_table','LambPlan',2, '', '');
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_table_name,ebv_calculation_method_abbreviation,ebv_calculation_method_display_order, created, modified) 
VALUES (3,'sheep_bvest_ebv_table','BVest',1, '', '');
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_table_name,ebv_calculation_method_abbreviation,ebv_calculation_method_display_order, created, modified) 
VALUES (4,'sheep_signet_ebv_table','Signet',4, '', '');

```