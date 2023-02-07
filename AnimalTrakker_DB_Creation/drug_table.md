---
publish: false
aliases: 
tags:
- 
---
## drug_table
```SQL
CREATE TABLE "drug_table" 
	("id_drugid" INTEGER PRIMARY KEY
	, "id_drugtypeid" INTEGER NOT NULL
	, "official_drug_name" TEXT NOT NULL
	, "generic_drug_name" TEXT NOT NULL
	, "drug_lot" TEXT NOT NULL
	, "drug_expire_date" TEXT NOT NULL
	, "drug_purchase_date" TEXT NOT NULL
	, "drug_amount_purchased" TEXT NOT NULL
	, "drug_cost" REAL NOT NULL
	, "id_drug_cost_id_unitsid" INTEGER NOT NULL
	, "drug_dispose_date" TEXT NOT NULL
	, "drug_gone" INTEGER NOT NULL
	, "drug_removable" INTEGER NOT NULL
	, "drug_meat_withdrawal" INTEGER NOT NULL
	, "id_meat_withdrawal_id_unitsid" INTEGER NOT NULL
	, "user_meat_withdrawal" INTEGER NOT NULL
	, "drug_milk_withdrawal" INTEGER NOT NULL
	, "id_milk_withdrawal_id_unitsid" INTEGER NOT NULL
	, "user_milk_withdrawal" INTEGER NOT NULL
	, "official_drug_dosage" TEXT NOT NULL
	, "off_label" INTEGER NOT NULL --BOOLEAN TRUE = 1 for has an off label prescription 
	, "off_label_vet_id_contactsid" INTEGER NOT NULL
	, "user_drug_dosage" TEXT NOT NULL
	, "user_task_name" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_drugtypeid) REFERENCES drug_type_table (id_drugtypeid)
	, FOREIGN KEY (id_drug_cost_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (id_meat_withdrawal_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (id_milk_withdrawal_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (off_label_vet_id_contactsid) REFERENCES contact_table (id_contactid)	
	);
```