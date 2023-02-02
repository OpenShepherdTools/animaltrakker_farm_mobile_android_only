#wip lots of changes need to be made here. Need rev 4 inserts added but they will all change when this table gets refactored so decided to hold off for now. I need to decide whether to insert the other alpha tester people or not. It would be easier to do if we had the UUID as primary key implemented. 

## contacts_table
```SQL
CREATE TABLE "contacts_table" 
	("id_contactsid" INTEGER PRIMARY KEY
	, "contact_last_name" TEXT NOT NULL
	, "contact_first_name" TEXT NOT NULL
	, "contact_middle_name" TEXT NOT NULL
	, "contact_title" INTEGER NOT NULL
	, "contact_company" TEXT NOT NULL
	, "contact_physical_address1" TEXT NOT NULL
	, "contact_physical_address2" TEXT NOT NULL
	, "contact_physical_city" TEXT NOT NULL
	-- state is a pointer into the contacts_state_table 
	-- It's named here because of the different physical and mailing addresses
	, "contact_physical_state" INTEGER NOT NULL 
	, "contact_physical_postcode" TEXT NOT NULL
	-- country is a pointer into the contacts_country_table 
	-- It's named here because of the different physical and mailing addresses
	, "id_contacts_physical_id_countryid" INTEGER NOT NULL
	, "id_contacts_physical_id_countyid" INTEGER NOT NULL 
	, "contact_mailing_address1" TEXT NOT NULL
	, "contact_mailing_address2" TEXT NOT NULL
	, "contact_mailing_city" TEXT NOT NULL
	, "contact_mailing_state" INTEGER NOT NULL
	, "contact_mailing_postcode" TEXT NOT NULL
	, "id_contacts_mailing_id_countryid" INTEGER NOT NULL
	, "id_contacts_mailing_id_countyid" INTEGER NOT NULL
	, "contact_main_phone" TEXT NOT NULL
	, "contact_cell_phone" TEXT NOT NULL
	, "contact_fax" TEXT NOT NULL
	, "contact_email1" TEXT NOT NULL
	, "contact_email2" TEXT NOT NULL
	, "contact_website" TEXT NOT NULL
	);
```

Add an Unknown contact for animal breed table. Add in all current vet contacts and AnimalTrakker support. 

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contacts_table(id_contactsid,contact_last_name) 
VALUES (1,'Unknown','','','',''
		,''.''.''.''.''.''.''
		,''.''.''.''.''.''.''
		,'','',''
		,'','','');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (2,'Love','Dan','',5,''
		,'1109 Ridge St.','','Montrose',6,'81401',1,44
		,'1109 Ridge St.','','Montrose',6,'81401',1,44
		,'','970-201-0799',''
		,'drdal2008@gmail.com','','');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (3,'McGuire','Oogie','',2,'Weyr Associates, LLC'
		,'16870 Garvin Mesa Rd.','','Paonia',6,'81428',1,16
		,'16870 Garvin Mesa Rd.','','Paonia',6,'81428',1,16
		,'','970-527-3572',''
		,'support@animaltrakker.com','oogiem@animaltrakker.com'
		,'www.animaltrakker.com');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (4,'Brigner','Tiffany','','','CO Animal Health Laboratory'
		,'300 S. Technology Ct.','','Broomfield',6,'80021',1,8
		,'300 S. Technology Ct.','','Broomfield',6,'80021',1,8
		,'303-869-9230','','303-869-9232'
		,'',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (5,'','','','','CSU Fort Collins Laboratory'
		,'2450 Gilette Drive','','Fort Collins',6,'80526',1,36
		,'2450 Gilette Drive','','Fort Collins',6,'80526',1,36
		,'970-297-1281','','970-297-0320'
		,'dlab@colostate.edu',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (6,'','','','','Rocky Ford Vet. Diag. Lab.'
		,'27847 Road 21','','Rocky Ford',6,'81067',1,46
		,'27847 Road 21','','Rocky Ford',6,'81067',1,46
		,'719-254-6382','','719-254-6055'
		,'cvmbs-vdl_rockyford@colostate.edu',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (7,'','','','','CSU Western Slope Vet. Diag. Lab.'
		,'3164 B 1/2 Road','','Grand Junction',6,'81503',1,40
		,'3164 B 1/2 Road','','Grand Junction',6,'81503',1,40
		,'970-243-0673','','970-242-0003'
		,'vdl_western_slope@colostate.edu',''
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (8,'Rolfe','Pete','','5',''
		,'4856 Old Wagon Rd.','','Delta',6,'81416',1,16
		,'4856 Old Wagon Rd.','','Delta',6,'81416',1,16
		,'','970-261-0799',''
		,'pete.rolfe@state.co.us',''
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (11,'Parsons','Geri','','','Optimal Livestock'
		,'','','','','','',''
		,'1001-A East Harmony Rd','Number 522','Ft. Collins',6,'80525',1,36
		,'','970-231-2477',''
		,'geri.parsons@optimalag.com','geriparsons2@gmail.com'
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (12,'','','','','Gene Check, Inc.'
		,'1175 58th Ave.','Suite 100','Greeley',6,'80634',1,63
		,'1175 58th Ave.','Suite 100','Greeley',6,'80634',1,63
		,'970-472-9951','',''
		,'genecheck@genecheck.com',''
		,'www.GeneCheck.com');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_company,contact_physical_address1,contact_physical_address2,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (13,'Isaacs','Karissa','','','Flock 54 Superior Farms'
		,'2530 River Plaza Drive','Suite 200','Sacramento',5,'95833',1,''
		,'2530 River Plaza Drive','Suite 200','Sacramento',5,'95833',1,''
		,'970-629-1539','',''
		,'Karissa.Isaacs@SuperiorFarms.com',''
		,'https://www.flock54.com');	
		
```

