## contacts_premise_table
```SQL
CREATE TABLE "contacts_premise_table" 
	("id_contactspremiseid" INTEGER PRIMARY KEY
	, "id_contactsid" TEXT NOT NULL
	, "id_contactsstateid" TEXT NOT NULL
	, "state_premise_id" INTEGER NOT NULL -- Boolean TRUE or 1 if the premise id is a state assigned id
	, "id_contactscountryid" TEXT NOT NULL
	, "country_premise_id" INTEGER NOT NULL -- Boolean TRUE or 1 if the premise id is a federal assigned id
	, "premise_number" TEXT NOT NULL
	, "premise_latitude" REAL NOT NULL
	, "latitude_units" INTEGER NOT NULL
	, "premise_longitude" REAL NOT NULL
	, "longitude_units" INTEGER NOT NULL
	, "premise_altitude" REAL NOT NULL
	, "altitude_units" INTEGER NOT NULL
	);
```