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
	, "off_label" INTEGER NOT NULL
	, "off_label_vet_id_contactsid" INTEGER NOT NULL
	, "user_drug_dosage" TEXT NOT NULL
	, "user_task_name" TEXT NOT NULL
	);
```