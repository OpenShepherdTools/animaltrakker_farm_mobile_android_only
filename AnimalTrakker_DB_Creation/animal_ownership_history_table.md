## animal_ownership_history_table
```SQL
CREATE TABLE "animal_ownership_history_table" 
	("id_animalownershiphistoryid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "transfer_date" TEXT NOT NULL
	, "from_id_contactsid" INTEGER NOT NULL
	, "to_id_contactsid" INTEGER NOT NULL
	, "id_transferreasonid" INTEGER NOT NULL
	, "sell_price" REAL NOT NULL
	, "sell_price_id_unitsid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```