---
publish: false
aliases: 
tags:
- 
---
## premise_table
Mailing type addresses will not have a premise ID or  locations but it's easier to keep all address stuff in one place instead of splitting it across several additional tables. NOT NULL can be an empty field

```SQL
CREATE TABLE "premise_table" 
	("id_premiseid" INTEGER PRIMARY KEY
	, "id_premisetypeid" INTEGER NOT NULL 
	, "state_premise_id" INTEGER NOT NULL -- Boolean TRUE or 1 if the premise id is a state assigned id from the state listed below
	, "country_premise_id" INTEGER NOT NULL -- Boolean TRUE or 1 if the premise id is a federal assigned id from the country listed below
	, "premise_number" TEXT NOT NULL
	, "premise_latitude" REAL NOT NULL
	, "latitude_units" INTEGER NOT NULL
	, "premise_longitude" REAL NOT NULL
	, "longitude_units" INTEGER NOT NULL
	, "premise_address1" TEXT NOT NULL
	, "premise_address2" TEXT NOT NULL
	, "premise_city" TEXT NOT NULL
	, "premise_state" INTEGER NOT NULL 
	, "premise_postcode" TEXT NOT NULL
	, "premise_id_countyid" INTEGER NOT NULL 
	, "premise_id_countryid" INTEGER NOT NULL 
	, FOREIGN KEY (id_premisetypeid) REFERENCES premise_type_table (id_premisetypeid)
	, FOREIGN KEY (latitude_units) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (longitude_units) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (premise_state) REFERENCES contact_state_table (id_contactstateid)
	, FOREIGN KEY (premise_id_countyid) REFERENCES contact_county_table (id_contactcountyid)
	, FOREIGN KEY (premise_id_countryid) REFERENCES contact_country_table (id_contactcountryid)
	);
```

