## animal_ownership_history_table
```SQL
CREATE TABLE "animal_ownership_history_table" 
	("id_animalownershiphistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "transfer_date" TEXT NOT NULL
	, "from_id_contactid" INTEGER NOT NULL
	, "to_id_contactid" INTEGER NOT NULL
	, "id_transferreasonid" INTEGER NOT NULL
	, "sell_price" REAL NOT NULL
	, "sell_price_id_unitsid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table (id_animalid)
	, FOREIGN KEY (from_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (to_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_transferreasonid) REFERENCES transfer_reason_table (id_transferreasonid)
	, FOREIGN KEY (sell_price_id_unitsid) REFERENCES units_table (id_unitsid)
	);
```