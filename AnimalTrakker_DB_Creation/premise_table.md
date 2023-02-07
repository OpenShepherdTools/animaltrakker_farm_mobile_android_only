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
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_premisetypeid) REFERENCES premise_type_table (id_premisetypeid)
	, FOREIGN KEY (latitude_units) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (longitude_units) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (premise_state) REFERENCES contact_state_table (id_contactstateid)
	, FOREIGN KEY (premise_id_countyid) REFERENCES contact_county_table (id_contactcountyid)
	, FOREIGN KEY (premise_id_countryid) REFERENCES contact_country_table (id_contactcountryid)
	);
```

Insert statements to pre-fill the table with defaults. 
```SQL
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (1,3,'','','','','','','','1109 Ridge St.','','Montrose',6,81401,44,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (2,3,0,1,'00BTHWG',38.89631,26,-107.5762,26,'16870 Garvin Mesa Rd.','','Paonia',6,81428,16,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (3,3,'','','','','','','','300 S. Technology Ct.','','Broomfield',6,80021,8,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (4,3,'','','','','','','','2450 Gilette Drive','','Fort Collins',6,80526,36,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (5,3,'','','','','','','','27847 Road 21','','Rocky Ford',6,81067,46,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (6,3,'','','','','','','','3164 B 1/2 Road','','Grand Junction',6,81503,40,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (7,3,'','','','','','','','4856 Old Wagon Rd.','','Delta',6,81416,16,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (8,3,'','','','','','','','1040 Stock Drive','','Craig',6,81625,42,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (9,1,'','','','','','','','3031 Y43','','Norwood',6,81423,58,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (10,2,'','','','','','','','1001-A East Harmony Rd','Number 522','Ft. Collins',6,80525,36,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (11,1,'','','','','','','','1175 58th Ave.','Suite 100','Greeley',6,80634,63,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (12,1,'','','','','','','','2530 River Plaza Drive','Suite 200','Sacramento',5,95833,'',1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (13,1,'','','','','','','','20215 F Road','','Delta',6,81416,16,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (14,1,'','','','','','','','13621 5875 Road','','Montrose',6,81403,44,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (15,1,'','','','','','','','884 Danby Mountain Rd','','Danby',46,05739,'',1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (16,1,'','','','','','','','28053 Buffalo Road','','Hotchkiss',6,81419,16,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (17,1,'','','','','','','','62687 Jay Jay Rd','','Montrose',6,81401,44,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (18,2,'','','','','','','','PO Box 363','','Norwood',6,81423,58,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (19,2,'','','','','','','','55784 Holly Rd','','Olathe',6,81425,44,1, '', '');
INSERT INTO premise_table(id_premiseid,id_premisetypeid,state_premise_id,country_premise_id,premise_number,premise_latitude,latitude_units,premise_longitude,longitude_units,premise_address1,premise_address2,premise_city,premise_state,premise_postcode,premise_id_countyid,premise_id_countryid, created, modified)VALUES (20,3,1,0,'CO0064ES',38.89631,26,-107.5762,26,'16870 Garvin Mesa Rd.','','Paonia',6,81428,16,1, '', '');

```