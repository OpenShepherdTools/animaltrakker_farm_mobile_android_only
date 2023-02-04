---
publish: false
---
## contact_address_table
```SQL
CREATE TABLE "contact_address_table" 
	("id_contactaddressid" INTEGER PRIMARY KEY
	, "contact_physical_address1" TEXT NOT NULL
	, "contact_physical_address2" TEXT NOT NULL
	, "contact_physical_city" TEXT NOT NULL
	, "contact_physical_state" INTEGER NOT NULL 
	, "contact_physical_postcode" TEXT NOT NULL
	, "id_contacts_physical_id_countyid" INTEGER NOT NULL 
	, "id_contacts_physical_id_countryid" INTEGER NOT NULL
	);
```

#wip Do I need a flag for physical vs mailing addresses?