---
publish: false
aliases: 
tags:
- 
---
```SQL
CREATE TABLE "animal_breed_table" (
	"id_animalbreedid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "id_breedid" TEXT NOT NULL
	, "breed_percentage" REAL  NOT NULL
	);
CREATE TABLE "animal_cluster_table" (
	"id_animalclusterid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "cluster_date" TEXT NOT NULL
	, "id_clusternameid" INTEGER  NOT NULL
	);
CREATE TABLE "animal_drug_table"
	("id_animaldrugid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "id_drugid" INTEGER NOT NULL
	, "drug_date_on" TEXT NOT NULL
	, "drug_time_on" TEXT NOT NULL
	, "drug_date_off" TEXT NOT NULL
	, "drug_time_off" TEXT NOT NULL
	, "drug_dosage" TEXT NOT NULL
	, "id_druglocationid" INTEGER NOT NULL
	);
CREATE TABLE "animal_ebv_id_table"
	("id_animalebvid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "animal_ebv_id" TEXT NOT NULL
	, "id_ebvcalculationtypeid" INTEGER NOT NULL
	);
--	There are 3 types of traits that can be evaluated.
--		Scored Traits
--		Real Traits
--		Custom Traits
-- 	trait_name01 through trait_name20 fields are links into the evaluation_trait_table
-- 	trait_score16 through trait_score20 are links into the custom_evaluation_traits_table
--	Scored traits are subjective and have a range from 1 to 5 with 5 being best
-- 	Example: White nose 5 is a black nose 1 is a terrible white nose
--	Real traits are measured and the answers are numerical
--	Example: scrotal circumference is measured in centimeters
--	Real traits also have a units associated with them. 
--	Example: inches, pounds, centimeters or eggs per gram
-- 	Custom traits have answers that are determined by the set-up
--	Example: Trait is Udder Size 
--		Options are No Udder, Small Udder, Medium Udder and Large Udder
CREATE TABLE "animal_evaluation_table" 
	("id_animalevaluationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL 
	, "trait_name01" INTEGER NOT NULL
	, "trait_score01" REAL NOT NULL
	, "trait_name02" INTEGER NOT NULL
	, "trait_score02" REAL NOT NULL
	, "trait_name03" INTEGER NOT NULL
	, "trait_score03" REAL NOT NULL
	, "trait_name04" INTEGER NOT NULL
	, "trait_score04" REAL NOT NULL
	, "trait_name05" INTEGER NOT NULL
	, "trait_score05" REAL NOT NULL
	, "trait_name06" INTEGER NOT NULL
	, "trait_score06" REAL NOT NULL
	, "trait_name07" INTEGER NOT NULL
	, "trait_score07" REAL NOT NULL
	, "trait_name08" INTEGER NOT NULL
	, "trait_score08" REAL NOT NULL
	, "trait_name09" INTEGER NOT NULL
	, "trait_score09" REAL NOT NULL
	, "trait_name10" INTEGER NOT NULL
	, "trait_score10" REAL NOT NULL
	, "trait_name11" INTEGER NOT NULL
	, "trait_score11" REAL NOT NULL
	, "trait_name12" INTEGER NOT NULL
	, "trait_score12" REAL NOT NULL
	, "trait_name13" INTEGER NOT NULL
	, "trait_score13" REAL NOT NULL
	, "trait_name14" INTEGER NOT NULL
	, "trait_score14" REAL NOT NULL
	, "trait_name15" INTEGER NOT NULL
	, "trait_score15" REAL NOT NULL
	, "trait_units11" INTEGER NOT NULL
	, "trait_units12" INTEGER NOT NULL
	, "trait_units13" INTEGER NOT NULL
	, "trait_units14" INTEGER NOT NULL
	, "trait_units15" INTEGER NOT NULL
	, "trait_name16" INTEGER NOT NULL
	, "trait_score16" INTEGER NOT NULL
	, "trait_name17" INTEGER NOT NULL
	, "trait_score17" INTEGER NOT NULL
	, "trait_name18" INTEGER NOT NULL
	, "trait_score18" INTEGER NOT NULL
	, "trait_name19" INTEGER NOT NULL
	, "trait_score19" INTEGER NOT NULL
	, "trait_name20" INTEGER NOT NULL
	, "trait_score20" INTEGER NOT NULL
	, "animal_rank" INTEGER NOT NULL
	, "number_animals_ranked" INTEGER NOT NULL
	, "eval_date" TEXT NOT NULL
	, "eval_time" TEXT NOT NULL
	, "age_in_days" INTEGER NOT NULL
	);
CREATE TABLE "animal_external_file_table" 
	( "id_animalexternalfileid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "animal_external_file_name" TEXT NOT NULL
	, "animal_external_file_path_from_root" TEXT NOT NULL
	, "animalexternal_file_absolute_path" TEXT NOT NULL
	, "animalexternal_file_hash" TEXT NOT NULL
	, "animalexternal_file_date" TEXT NOT NULL
	, "animalexternal_file_time" TEXT NOT NULL
	, "id_animalexternalfiletypeid" INTEGER NOT NULL
	);
CREATE TABLE "animal_farm_location_history_table"
	("id_animalfarmlocationhistoryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "id_farmlocationid" INTEGER NOT NULL
	, "farm_location_date_in" TEXT NOT NULL 
	, "farm_location_date_out" TEXT NOT NULL
	);
	CREATE TABLE "animal_feed_table" 
	("id_animalfeedid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL 
	, "id_feedingredientid" INTEGER NOT NULL 
	, "start_date_feed" TEXT NOT NULL 
	, "end_date_feed" TEXT NOT NULL
	, "feed_serving_size" REAL NOT NULL
	, "feed_serving_size_id_unitsid" INTEGER NOT NULL
	);
CREATE TABLE "animal_flock_prefix_table"
	("id_animalflockprefixid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "id_flockprefixid" INTEGER NOT NULL
	);
CREATE TABLE "animal_genetic_characteristic_table"
	("id_animalgeneticcharacteristicid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL
	, "id_geneticcharacteristictableid" INTEGER NOT NULL
	, "id_geneticcharacteristicvalueid" INTEGER NOT NULL
	, "id_geneticcharacteristiccalculationmethodid" INTEGER NOT NULL
	, "genetic_characteristic_date" TEXT NOT NULL
	, "genetic_characteristic_time" TEXT NOT NULL
	);
CREATE TABLE "animal_horn_type_table"
	("id_animalhorntypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NULL 
	, "id_horntypeid" INTEGER NOT NUll
	);
CREATE TABLE "animal_id_info_table" 
	("id_animalidinfoid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_animalid" INTEGER NOT NUll
	, "id_tagtypeid" INTEGER NOT NUll
	, "id_male_id_tagcolorid" INTEGER NOT NUll
	, "id_female_id_tagcolorid" INTEGER NOT NUll
	, "id_taglocationid" INTEGER NOT NUll
	, "tag_date_on" TEXT NOT NUll
	, "tag_time_on" TEXT NOT NUll
	, "tag_date_off" TEXT NOT NUll
	, "tag_time_off" TEXT NOT NUll
	, "tag_number" TEXT NOT NUll
	, "id_flockid" INTEGER NOT NUll
	, "official_id" INTEGER NOT NUll
	, "id_removetagreasonid" INTEGER NOT NUll
	);
CREATE TABLE "animal_location_history_table" 
	("id_animallocationhistoryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "movement_date" TEXT NOT NUll
	, "from_id_contactsid" INTEGER NOT NUll
	, "to_id_contactsid" INTEGER NOT NUll
	);
CREATE TABLE "animal_note_table" 
	("id_animalnoteid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "note_text" TEXT NOT NUll
	, "note_date" TEXT NOT NUll
	, "note_time" TEXT NOT NUll
	, "id_predefinednotesid" INTEGER NOT NUll
	);
CREATE TABLE "animal_ownership_history_table" 
	("id_animalownershiphistoryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "transfer_date" TEXT NOT NUll
	, "from_id_contactsid" INTEGER NOT NUll
	, "to_id_contactsid" INTEGER NOT NUll
	, "id_transferreasonid" INTEGER NOT NUll
	, "sell_price" REAL NOT NUll
	, "sell_price_id_unitsid" INTEGER NOT NUll
	);
CREATE TABLE "animal_registration_table" 
	("id_animalregistrationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "registration_number" TEXT NOT NUll
	, "registry_id_contactsid" INTEGER NOT NUll
	, "id_animalregistrationtypeid" INTEGER NOT NUll
	, "id_flockbookid" INTEGER NOT NUll
	, "registration_date" TEXT NOT NUll
	, "registration_description" TEXT NOT NUll
	);
--	The sire_id and dam_id are pointers into this table
-- 	id_breeder_id_contactsid is a pointer into the contacts table of the person and location that is the breeder. 
CREATE TABLE "animal_table" 
	("id_animalid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "animal_name" TEXT NOT NULL
	, "id_sexid" INTEGER NOT NULL
	, "birth_date" TEXT NOT NULL
	, "birth_time" TEXT NOT NULL
	, "id_birthtypeid" INTEGER NOT NULL
	, "birth_weight" REAL NOT NULL
	, "birth_weight_id_unitsid" INTEGER NOT NULL
	, "id_birthinghistoryid" INTEGER NOT NULL
	, "rear_type" INTEGER NOT NULL
	, "weaned_date" TEXT NOT NULL
	, "death_date" TEXT NOT NULL
	, "id_deathreasonid" INTEGER NOT NULL
	, "sire_id" INTEGER NOT NULL
	, "dam_id" INTEGER NOT NULL
	, "inbreeding" REAL NOT NULL
	, "id_breeder_id_contactsid" INTEGER NOT NULL
	, "id_managementgroupid" INTEGER NOT NULL
	, "alert" TEXT NOT NULL
	);
CREATE TABLE "animal_tissue_sample_taken_table"
	( "id_animaltissuesampletakenid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "id_tissuesampletypeid" INTEGER NOT NUll
	, "tissue_sample_date" TEXT NOT NUll
	, "tissue_sample_time" TEXT NOT NUll
	, "id_tissuecontainertypeid" INTEGER NOT NUll
	, "tissue_sample_container_id" TEXT NOT NUll
	, "tissue_sample_container_exp_date" TEXT NOT NUll
	);
CREATE TABLE "animal_tissue_test_request_table"
	( "id_animaltissuetestrequestid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animaltissuesampletakenid" INTEGER NOT NUll
	, "id_tissuetestid" INTEGER NOT NUll
	, "id_lab_id_contactsid" INTEGER NOT NUll
	, "tissue_sample_lab_accession_id" TEXT NOT NUll
	, "tissue_test_results" TEXT NOT NUll
	, "tissue_test_results_date" TEXT NOT NUll
	, "tissue_test_results_time" TEXT NOT NUll
	, "id_tissue_test_results_id_animalexternalfileid" INTEGER NOT NUll
	);
CREATE TABLE "animals_born_table" 
	("id_animalsbornid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_birthinghistoryid" INTEGER NOT NUll
	, "id_animalid" INTEGER NOT NULL 
	, "birth_order" INTEGER NOT NULL 
	, "id_fosterdamid" INTEGER NOT NUll
	, "hand_reared" INTEGER NOT NUll
	);
--	Most of these are pointers into the referenced table
--  All the color fields are pointers into the tag_color_table
--	All the location fields are pointers into the id_location_table
--  All the contact fields are pointers into the contacts_table
CREATE TABLE "animaltrakker_default_settings_table" 
	("id_animaltrakkerdefaultsettingsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "owner_id_contactsid" INTEGER NOT NULL
	, "vet_id_contactsid" INTEGER NOT NULL
	, "lab_id_contactsid" INTEGER NOT NULL
	, "id_registry_id_contactsid" INTEGER NOT NULL
	, "id_contactsstateid" INTEGER NOT NULL
	, "id_flockprefixid" INTEGER NOT NULL	
	, "id_speciesid" INTEGER NOT NULL
	, "id_breedid" INTEGER NOT NULL
	, "id_sexid" INTEGER NOT NULL	
	, "early_gestation_length" INTEGER NOT NULL
	, "late_gestation_length" INTEGER NOT NULL
	, "typical_gestation_length" INTEGER NOT NULL
	, "id_idtypeid" INTEGER NOT NULL 
	, "id_eid_tag_male_color_female_color_same" INTEGER NOT NULL
	, "eid_tag_color_male" INTEGER NOT NULL
	, "eid_tag_color_female" INTEGER NOT NULL
	, "eid_tag_location" INTEGER NOT NULL	
	, "id_farm_tag_male_color_female_color_same" INTEGER NOT NULL
	, "farm_tag_based_on_eid_tag" INTEGER NOT NULL
	, "farm_tag_number_digits_from_eid" INTEGER NOT NULL
	, "farm_tag_color_male" INTEGER NOT NULL
	, "farm_tag_color_female" INTEGER NOT NULL
	, "farm_tag_location" INTEGER NOT NULL 
	, "id_fed_tag_male_color_female_color_same" INTEGER NOT NULL
	, "fed_tag_color_male" INTEGER NOT NULL
	, "fed_tag_color_female" INTEGER NOT NULL
	, "fed_tag_location" INTEGER NOT NULL 	
	, "id_nues_tag_male_color_female_color_same" INTEGER NOT NULL
	, "nues_tag_color_male" INTEGER NOT NULL
	, "nues_tag_color_female" INTEGER NOT NULL
	, "nues_tag_location" INTEGER NOT NULL 	 
	, "id_trich_tag_male_color_female_color_same" INTEGER NOT NULL
	, "trich_tag_color_male" INTEGER NOT NULL
	, "trich_tag_color_female" INTEGER NOT NULL
	, "trich_tag_location" INTEGER NOT NULL 
	, "trich_tag_auto_increment" INTEGER NOT NULL
	, "trich_tag_next_tag_number" INTEGER NOT NULL
	, "use_paint_marks" INTEGER NOT NULL
	, "paint_tag_color" INTEGER NOT NULL
	, "paint_tag_location" INTEGER NOT NULL 	
	, "id_idremovereasonid" INTEGER NOT NULL	
	, "tattoo_color" INTEGER NOT NULL
	, "tattoo_location" INTEGER NOT NULL 	 
	, "freeze_brand_location" INTEGER NOT NULL 	 
	, "id_tissuesampletypeid" INTEGER NOT NULL
	, "id_tissuetestid" INTEGER NOT NULL
	, "id_tissuesamplecontainertypeid" INTEGER NOT NULL	
	, "evaluation_update_alert" INTEGER NOT NULL
	, "weight_id_unitsid" INTEGER NOT NULL
	, "birth_type" INTEGER NOT NULL
	, "birth_weight_id_unitsid" INTEGER NOT NULL
	, "rear_type" INTEGER NOT NULL	 
	, "sale_price_id_unitsid" INTEGER NOT NULL
	, "bangs_tag_color_male" INTEGER NOT NULL
	, "bangs_tag_color_female" INTEGER NOT NULL
	, "bangs_tag_location" INTEGER NOT NULL 
	, "id_contactscountyid" INTEGER NOT NULL
	, "breeder_id_contactsid" INTEGER NOT NULL
	, "id_deathreasonid" INTEGER NOT NULL
	, "id_transferreasonid" INTEGER NOT NULL
	, "user_system_serial_number" INTEGER NOT NULL
	);
CREATE TABLE "birth_type_table" 
	( "id_birthtypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "birth_type" TEXT NOT NULL
	, "birth_type_abbrev" TEXT NOT NULL
	, "birth_type_display_order" INTEGER NOT NULL
	);

INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (1,'Single','S',1);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (2,'Twin','T',2);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (3,'Triplet','Tr',3);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (4,'Quadruplet','4',4);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (5,'Quintuplet','5',5);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (6,'Sextuplet','6',6);
INSERT INTO birth_type_table(id_birthtypeid,birth_type,birth_type_abbrev,birth_type_display_order) VALUES (42,'Unknown','U',42);

CREATE TABLE "birthing_history_table" 
	("id_birthinghistoryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "birthing_date" TEXT NOT NUll
	, "birthing_time" TEXT NOT NUll
	, "dam_id" INTEGER NOT NUll
	, "sire_id" INTEGER NOT NUll
	, "birthing_notes" TEXT NOT NUll
	, "animals_born" INTEGER NOT NUll
	, "animals_weaned" INTEGER NOT NUll
	, "gestation_length" INTEGER NOT NUll
	, "birthing_id_contactsid" INTEGER NOT NUll
	, "id_malebreedingid" INTEGER NOT NUll
	);

CREATE TABLE "breed_table" 
	("id_breedid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "breed_name" TEXT NOT NULL
	, "breed_abbrev" TEXT NOT NULL
	, "breed_display_order" INTEGER NOT NULL
	, "registry_id_contactsid" INTEGER NOT NULL
	, "id_speciesid" INTEGER NOT NULL
	);

INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (1,'Black Welsh Mountain','BW',1,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (2,'Crossbred','X',5,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (3,'Shetland','SL',6,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (4,'Chocolate Welsh Mountain','CH',3,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (5,'White Welsh Mountain','WW',4,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (6,'Unknown','UN',7,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (7,'Black Welsh Mountain-UK','BW-UK',2,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (8,'Black Angus','AN',1,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (9,'Red Angus','AR',2,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (10,'Charolais','CH',3,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (11,'Gelbvieh','GV',4,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (12,'Hereford Polled','HP',5,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (13,'Holstein','HO',6,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (14,'Simmental','SM',7,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (15,'Limousin','LM',8,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (16,'Black Baldy','Bk Baldy',9,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (17,'Composite','Comp',10,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (18,'Balancer','Bal',11,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (19,'Unknown','UNK',12,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (20,'Pinzgauer','PZ',13,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (21,'Crossbred','XX',14,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (22,'Canadienne','Can',15,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (23,'Milking Devon','DE',16,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (24,'Randall Lineback','RL',17,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (25,'Texas Longhorn','TL',18,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (26,'Florida Cracker','FC',19,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (27,'Pineywoods','PN',20,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (28,'Dutch Belted','DL',21,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (29,'Shorthorn Beef','SS',22,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (30,'Red Poll','RP',23,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (31,'Guernsey','GU',24,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (32,'Dexter','DR',25,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (33,'Red Devon','RV',26,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (34,'Kerry','KR',27,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (35,'Lincoln Red','LR',28,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (36,'Ancient White Park','WP',29,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (37,'Belted Galloway','BG',30,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (38,'Ankole-Watusi','AW',31,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (39,'Florida Cracker','FC',59,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (40,'Gulf Coast','GC',8,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (41,'Hog Island','HG',9,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (42,'Navajo Churro','NV',10,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (43,'Santa Cruz','SZ',11,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (44,'Jacob','JA',12,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (45,'Karakul','KK',13,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (46,'Romedale/CVM','RD',14,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (47,'Barbados Blackbelly','LY',15,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (48,'St. Croix','SX',16,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (49,'Tunis','TU',17,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (50,'Cotswold','DW',18,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (51,'Dorset Horn','DH',19,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (52,'Lincoln','LI',20,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (53,'Oxford','OX',21,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (54,'Shropshire','SR',22,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (55,'Southdown','ST',23,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (56,'Teeswater','TW',24,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (57,'Soay','SY',25,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (58,'Clun Forest','CF',26,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (59,'Wiltshire Horn','WH',27,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (60,'Blue Faced Leister','BF',28,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (61,'Border Cheviot','BC',29,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (62,'Charollais','CO',30,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (63,'Columbia','CL',31,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (64,'Coopworth','CP',60,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (65,'Corriedale','CR',32,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (66,'Dorper','DO',33,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (67,'Drysdale','DY',34,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (68,'East Friesian','EF',35,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (69,'Finnish Landrace','FN',36,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (70,'Hampshire','HS',37,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (71,'Icelandic','IL',38,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (72,'Ile de France','IF',39,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (73,'Leicester Longwool','LL',40,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (74,'Katahdin','KA',41,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (75,'Kerry Hill','KH',42,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (76,'Lacaune Dairy Sheep','CU',43,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (77,'Border Leicester','BL',44,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (78,'Merino','MM',45,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (79,'Merino Polled','MP',46,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (80,'Montadale','MT',47,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (81,'North Country Cheviot','NC',48,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (82,'Perendale','PE',49,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (83,'Polypay','PP',50,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (84,'Rambouillet','RG',51,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (85,'Romanov','RV',52,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (86,'Romney','RY',53,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (87,'Ryeland','RL',54,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (88,'Scottish Blackface','SC',55,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (89,'Suffolk','SU',56,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (90,'Targhee','TA',57,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (91,'Texel','TX',58,1,1);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (92,'Ayrshire','AY',32,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (93,'Beefalo','BE',33,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (94,'Beefmaster','BM',34,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (95,'Belgian Blue','BB',35,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (96,'Brahman','BR',36,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (97,'Brangus','BN',37,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (98,'Brown Swiss','BS',38,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (99,'Chianina','CA',39,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (100,'Hereford Horned','HH',40,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (101,'Highland Scotch','SH',41,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (102,'Jersey','JE',42,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (103,'Mexican Corriente','MC',43,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (104,'Murray Grey','MG',44,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (105,'Normande','NM',45,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (106,'Norwegian Red','NR',46,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (107,'Piedmontese','PI',47,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (108,'Red Holstein','WW',48,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (109,'Salers','SA',49,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (110,'Santa Gertrudis','SG',50,1,3);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (111,'Alpine','AI',1,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (112,'Angora','AG',2,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (113,'Arapawa','AR',3,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (114,'Boer','BZ',4,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (115,'Cashmere','CS',5,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (116,'La Mancha','LN',6,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (117,'Myotonic','MY',7,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (118,'Nigerian Dwarf','ND',8,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (119,'Nubian','NU',9,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (120,'Oberhasli','OH',10,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (121,'Pygmy','PY',11,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (122,'Saanen','EN',12,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (123,'San Clemente Island','SC',13,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (124,'Spanish','SP',14,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) 
VALUES (125,'Toggenburg','TO',15,1,2);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (126,'Berkshire','BK',1,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (127,'Chester White','CW',2,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (128,'Choctaw','CH',3,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (129,'Duroc','DU',4,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (130,'Gloucestershire Old Spots','GS',5,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (131,'Guinea Hog','GH',6,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (132,'Hampshire','HA',7,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (133,'Hereford','HE',8,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (134,'Lacombe','LC',9,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (135,'Landrace','LA',10,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (136,'Large Black','LB',11,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (137,'Large White','LW',12,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (138,'Meishan','MS',13,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (139,'Mulefoot','MF',14,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (140,'Ossabaw Island','OI',15,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (141,'Pietrain','PE',16,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (142,'Poland China','PC',17,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (143,'Red Wattle','RW',18,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (144,'Saddleback','SB',19,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (145,'Spotted','SO',20,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (146,'Tamworth','TM',21,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (147,'Wessex Saddleback','WS',22,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (148,'Yorkshire','YO',23,1,6);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (149,'American Mammoth','AMD',1,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (150,'Poitou','POD',2,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (151,'Miniature','MND',3,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (152,'Standard','DOK',4,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (153,'Wild Burro','WDB',5,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (154,'Mule ','MUL',6,1,5);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (155,'Akhal-Teke','AKT',1,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (156,'American Bashkir Curley','ABC',2,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (157,'American Cream','CD',3,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (158,'American Miniature','AMH',4,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (159,'American Saddlebred','AS',5,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (160,'Andalusian','AA',6,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (161,'Appaloosa','AP',7,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (162,'Arabian','AD',8,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (163,'Banker','BAK',9,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (164,'Barb','BAR',10,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (165,'Bashkir Curly','BAC',11,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (166,'Bavarian Warmblood','BY',12,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (167,'Belgian','GI',13,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (168,'Brabant','BB',14,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (169,'Canadian','CI',15,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (170,'Caspian','CAS',16,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (171,'Chincoteague Pony','CHP',17,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (172,'Cleveland Bay','CV',18,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (173,'Clydesdale','CY',19,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (174,'Colonial Spanish','CS',20,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (175,'Colorado Ranger Horse','CRH',21,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (176,'Connemara Pony','CM',22,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (177,'Dales Pony','DAP',23,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (178,'Danish Warmblood','DW',24,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (179,'Dartmoor','DT',25,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (180,'Dutch Warmblood','DWB',26,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (181,'Exmoor','EX',27,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (182,'Fell Pony','FE',28,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (183,'Finnhhorse','FIN',29,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (184,'Fjord','FJ',30,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (185,'Florida Cracker','FLC',31,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (186,'Friesan','FR',32,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (187,'Galiceno','GAL',33,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (188,'German Warmblood','GER',34,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (189,'Gotland','GOT',35,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (190,'Hackney Horse','HN',36,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (191,'Hackney Pony','HK',37,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (192,'Haflinger','HF',38,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (193,'Hanoverian','HV',39,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (194,'Highland Pony','HG',40,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (195,'Icelandic','IC',41,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (196,'Irish Draught','IRD',42,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (197,'Jutland','JUT',43,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (198,'Lipizzan','LZ',44,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (199,'Lusitano','LUS',45,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (200,'Marsh Tacky','MT',46,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (201,'Miniature Horse','MNH',47,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (202,'Morab','MOB',48,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (203,'Morgan','MND',49,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (204,'National Show Horse','NAT',50,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (205,'New Forest Pony','NF',51,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (206,'Newfoundland Pony','NFP',52,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (207,'Oldenburg','OB',53,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (208,'Orlov Trotter','ORT',54,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (209,'Paint','PAI',55,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (210,'Palomino','PL',56,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (211,'Paso Fino','PF',57,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (212,'Percheron','PH',58,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (213,'Peruvian Paso','PV',59,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (214,'Pinto','PN',60,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (215,'Polish Warmblood','PW',61,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (216,'Pony','PO',62,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (217,'Pony of the Americas','PAI',63,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (218,'Quarter Horse','QH',64,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (219,'Quarter Pony','QHP',65,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (220,'Racking Horse','RAK',66,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (221,'Rocky Mountain','RM',67,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (222,'Shetland','SE',68,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (223,'Shire','SY',69,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (224,'Spanish Baca Chica','SBC',70,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (225,'Spanish Choctaw','SCH',71,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (226,'Spanish Santa Cruz','SSC',72,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (227,'Spanish Sulphur','SS',73,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (228,'Spanish Wilbur-Cruce','SWC',74,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (229,'Standardbred','SN',75,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (230,'Suffolk','SF',76,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (231,'Swedish Warmblood','IW',77,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (232,'Tennessee Walker','TW',78,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (233,'Thoroughbred','TH',79,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (234,'Trakehner','TR',80,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (235,'Welsh Pony','WP',81,1,4);
INSERT INTO breed_table(id_breedid,breed_name,breed_abbrev,breed_display_order,registry_id_contactsid,id_speciesid) VALUES (236,'Black Face Cross','BFXP',61,1,1);

CREATE TABLE "cluster_calculation_type_table" 
	( "id_clustercalculationtypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "cluster_calculation_type" TEXT NOT NULL
	, "cluster_calcultion_type_display_order" INTEGER NOT NULL
	);
INSERT INTO cluster_calculation_type_table(id_clustercalculationtypeid,cluster_calculation_type,cluster_calcultion_type_display_order) VALUES (1,'Wards Analysis',1);
INSERT INTO cluster_calculation_type_table(id_clustercalculationtypeid,cluster_calculation_type,cluster_calcultion_type_display_order) VALUES (2,'Pedigree Deduction',2);
INSERT INTO cluster_calculation_type_table(id_clustercalculationtypeid,cluster_calculation_type,cluster_calcultion_type_display_order) VALUES (3,'Founder Percentage',3);
INSERT INTO cluster_calculation_type_table(id_clustercalculationtypeid,cluster_calculation_type,cluster_calcultion_type_display_order) VALUES (4,'Owner Defined',4);

CREATE TABLE "cluster_name_table"
	("id_clusternameid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "cluster_name" TEXT NOT NULL
	, "id_clustercalculationtypeid" INTEGER NOT NULL
	, "cluster_calculation_id_contactsid" INTEGER NOT NULL
	, "cluster_name_display_order" INTEGER NOT NULL
	);

CREATE TABLE "coat_color_table" 
	("id_coatcolorid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "coat_color" TEXT
	, "coat_color_abbrev" TEXT
	, "id_registry_id_contactsid" INTEGER
	, "coat_color_display_order" INTEGER
	);

INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Black','Blk',1,1);
INSERT INTO coat_color_table(id_coatcolorid,coat_color,coat_color_abbrev,id_registry_id_contactsid,coat_color_display_order) VALUES (1,'Red','Red',2,2);

CREATE TABLE "codon136_table" 
	("id_codon136id" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "codon136_alleles" TEXT NOT NULL
	, "codon136_display_order" INTEGER NOT NULL
	);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (1, "AA",1);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (2, "A?",2);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (3, "AV",3);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (4, "V?",4);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (5, "VV",5);
INSERT INTO
codon136_table (id_codon136id, codon136_alleles, codon136_display_order)
VALUES (6, "??",6);

CREATE TABLE "codon141_table" 
	("id_codon141id" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "codon141_alleles" TEXT NOT NULL
	, "codon141_display_order" INTEGER NOT NULL
	);

INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (1,'??',1);
INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (2,'FF',2);
INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (3,'F?',3);
INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (4,'FL',4);
INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (5,'L?',5);
INSERT INTO
codon141_table (id_codon141id, codon141_alleles, codon141_display_order)
VALUES (6,'LL',6);

CREATE TABLE "codon154_table" 
	("id_codon154id" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	,"codon154_alleles" TEXT NOT NULL
	,"codon154_display_order" INTEGER NOT NULL
	);

INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (1,'??',1);
INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (2,'RR',2);
INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (3,'RH',3);
INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (4,'R?',4);
INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (5,'HH',5);
INSERT INTO
codon154_table (id_codon154id, codon154_alleles, codon154_display_order)
VALUES (6,'H?',6);
CREATE TABLE "codon171_table" 
	("id_codon171id" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "codon171_alleles" TEXT NOT NULL
	, "codon171_display_order" INTEGER NOT NULL
	);

INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (1,'QQ',1);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (2,'Q?',5);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (3,'QR',2);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (4,'R?',9);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (5,'RR',6);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (6,'??',15);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (7,'HH',10);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (8,'QH',3);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (9,'H?',12);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (10,'RH',7);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (11,'KK',13);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (12,'QK',4);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (13,'RK',8);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (14,'K?',14);
INSERT INTO
codon171_table (id_codon171id, codon171_alleles, codon171_display_order)
VALUES (15,'HK',11);

CREATE TABLE "contacts_country_table" 
	("id_contactscountryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "country_name" TEXT NOT NULL
	, "country_abbrev" TEXT NOT NULL
	, "country_name_display_order" INTEGER NOT NULL 
	);

INSERT INTO contacts_country_table(id_contactscountryid,country_name,country_abbrev,country_name_display_order) VALUES (1,'United States','US',1);
INSERT INTO contacts_country_table(id_contactscountryid,country_name,country_abbrev,country_name_display_order) VALUES (2,'Canada','Can',2);
INSERT INTO contacts_country_table(id_contactscountryid,country_name,country_abbrev,country_name_display_order) VALUES (3,'United Kingdom','UK',3);

CREATE TABLE "contacts_county_table" 
	("id_contactscountyid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "county_name" TEXT NOT NULL
	, "county_abbrev" TEXT NOT NULL
	, "id_contactsstateid"  INTEGER NOT NULL
	, "contacts_county_display_order" INTEGER NOT NULL
	);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (1,'Adams','AD',6,1);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (2,'Alamosa','AL',6,2);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (3,'Arapahoe','AR',6,3);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (4,'Archuleta','AU',6,4);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (5,'Baca','BC',6,5);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (6,'Bent','BN',6,6);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (7,'Boulder','BL',6,7);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (8,'Broomfield','BR',6,8);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (9,'Chaffee','CF',6,9);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (10,'Cheyenne','CY',6,10);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (11,'Clear Creek','CC',6,11);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (12,'Conejos','CN',6,12);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (13,'Costilla','CS',6,13);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (14,'Crowley','CR',6,14);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (15,'Custer','CT',6,15);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (16,'Delta','DL',6,16);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (17,'Denver','DN',6,17);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (18,'Dolores','DO',6,18);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (19,'Douglas','DG',6,19);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (20,'Eagle','EG',6,20);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (21,'El Paso','EP',6,21);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (22,'Elbert','EL',6,22);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (23,'Fremont','FR',6,23);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (24,'Garfield','GF',6,24);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (25,'Gilpin','GP',6,25);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (26,'Grand','GR',6,26);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (27,'Gunnison','GU',6,27);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (28,'Hinsdale','HN',6,28);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (29,'Huerfano','HF',6,29);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (30,'Jackson','JL',6,30);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (31,'Jefferson','JF',6,31);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (32,'Kiowa','KI',6,32);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (33,'Kit Carson','KC',6,33);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (34,'La Plata','LP',6,40);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (35,'Lake','LK',6,35);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (36,'Larimer','LR',6,36);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (37,'Las Animas','LA',6,37);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (38,'Lincoln','LN',6,38);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (39,'Logan','LO',6,39);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (40,'Mesa','ME',6,40);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (41,'Mineral','MN',6,41);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES (42,'Moffat','MO',6,42);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(43,'Montezuma','MZ',6,43);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(44,'Montrose','MO',6,44);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(45,'Morgan','MR',6,45);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(46,'Otero','OT',6,46);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(47,'Ouray','OU',6,47);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(48,'Park','PK',6,48);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(49,'Phillips','PH',6,49);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(50,'Pitkin','PT',6,50);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(51,'Prowers','PR',6,51);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(52,'Pueblo','PB',6,52);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(53,'Rio Blanco','RB',6,53);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(54,'Rio Grande','RG',6,54);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(55,'Routt','RT',6,55);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(56,'Saguache','SA',6,56);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(57,'San Juan','SJ',6,57);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(58,'San Miguel','SM',6,58);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(59,'Sedgwick','SE',6,59);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(60,'Summit','ST',6,60);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(61,'Teller','TL',6,61);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(62,'Washington','WA',6,62);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(63,'Weld','WE',6,63);
INSERT INTO contacts_county_table(id_contactscountyid,county_name,county_abbrev,id_contactsstateid,contacts_county_display_order) VALUES(64,'Yuma','YU',6,64);

CREATE TABLE "contacts_laboratory_table" 
	("id_contactslaboratoryid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" TEXT NOT NUll
	, "laboratory_display_order" INTEGER NOT NUll
	, "lab_license_number" INTEGER NOT NUll
	);

CREATE TABLE "contacts_note_table" 
	("id_contactsnoteid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "contact_note_date" TEXT NOT NUll
	, "contact_note_time" TEXT NOT NUll
	, "contact_note" TEXT NOT NUll
	);

CREATE TABLE "contacts_premise_table" 
	("id_contactspremiseid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" TEXT NOT NUll
	, "id_contactsstateid" TEXT NOT NUll
	, "state_premise_id" INTEGER NOT NUll -- Boolean TRUE or 1 if the premise id is a state assigned id
	, "id_contactscountryid" TEXT NOT NUll
	, "country_premise_id" INTEGER NOT NUll -- Boolean TRUE or 1 if the premise id is a federal assigned id
	, "premise_number" TEXT NOT NUll
	, "premise_latitude" REAL NOT NUll
	, "latitude_units" INTEGER NOT NUll
	, "premise_longitude" REAL NOT NUll
	, "longitude_units" INTEGER NOT NUll
	, "premise_altitude" REAL NOT NUll
	, "altitude_units" INTEGER NOT NUll
	);

CREATE TABLE "contacts_state_table" 
	("id_contactsstateid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "state_name" TEXT NOT NULL
	, "state_abbrev" TEXT NOT NULL
	, "id_contactscountryid" INTEGER NOT NULL
	, "contacts_state_display_order" INTEGER NOT NULL
	);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (1,'Alabama','AL',1,1);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (2,'Alaska','AK',1,2);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (3,'Arizona','AZ',1,3);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (4,'Arkansas','AR',1,4);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (5,'California','CA',1,5);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (6,'Colorado','CO',1,6);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (7,'Connecticut','CT',1,7);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (8,'Delaware','DE',1,8);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (9,'District Of Columbia','DC',1,9);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (10,'Florida','FL',1,10);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (11,'Georgia','GA',1,11);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (12,'Hawaii','HI',1,12);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (13,'Idaho','ID',1,13);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (14,'Illinois','IL',1,14);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (15,'Indiana','IN',1,15);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (16,'Iowa','IA',1,16);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (17,'Kansas','KS',1,17);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (18,'Kentucky','KY',1,18);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (19,'Louisiana','LA',1,19);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (20,'Maine','ME',1,20);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (21,'Maryland','MD',1,21);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (22,'Massachusetts','MA',1,22);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (23,'Michigan','MI',1,23);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (24,'Minnesota','MN',1,24);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (25,'Mississippi','MS',1,25);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (26,'Missouri','MO',1,26);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (27,'Montana','MT',1,27);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (28,'Nebraska','NE',1,28);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (29,'Nevada','NV',1,29);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (30,'New Hampshire','NH',1,30);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (31,'New Jersey','NJ',1,31);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (32,'New Mexico','NM',1,32);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (33,'New York','NY',1,33);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (34,'North Carolina','NC',1,34);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (35,'North Dakota','ND',1,35);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (36,'Ohio','OH',1,36);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (37,'Oklahoma','OK',1,37);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (38,'Oregon','OR',1,38);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (39,'Pennsylvania','PA',1,39);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (40,'Rhode Island','RI',1,40);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (41,'South Carolina','SC',1,41);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (42,'South Dakota','SD',1,42);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (43,'Tennessee','TN',1,43);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (44,'Texas','TX',1,44);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (45,'Utah','UT',1,45);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (46,'Vermont','VT',1,46);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (47,'Virginia','VA',1,47);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (48,'Washington','WA',1,48);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (49,'West Virginia','WV',1,49);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (50,'Wisconsin','WI',1,50);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (51,'Wyoming','WY',1,51);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (52,'Alberta','AB',2,52);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (53,'British Columbia','BC',2,53);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (54,'Manitoba','MB',2,54);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (55,'New Brunswick','NB',2,55);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (56,'Newfoundland','NL',2,56);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (57,'Northwest Territories','NT',2,57);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (58,'Nova Scotia','NS',2,58);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (59,'Nunavut','NU',2,59);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (60,'Ontario','ON',2,60);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (61,'Prince Edward Island','PE',2,61);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (62,'Quebec','QC',2,62);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (63,'Saskatchewan','SK',2,63);
INSERT INTO contacts_state_table(id_contactsstateid,state_name,state_abbrev,id_contactscountryid,contacts_state_display_order) VALUES (64,'Yukon','YT',2,64);

CREATE TABLE "contacts_table" 
	("id_contactsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NUll UNIQUE
	, "contact_last_name" TEXT NOT NUll
	, "contact_first_name" TEXT NOT NUll
	, "contact_middle_name" TEXT NOT NUll
	, "contact_title" INTEGER NOT NUll
	, "contact_company" TEXT NOT NUll
	, "contact_physical_address1" TEXT NOT NUll
	, "contact_physical_address2" TEXT NOT NUll
	, "contact_physical_city" TEXT NOT NUll
	-- state is a pointer into the contacts_state_table 
	-- It's named here because of the different physical and mailing addresses
	, "contact_physical_state" INTEGER NOT NUll 
	, "contact_physical_postcode" TEXT NOT NUll
	-- country is a pointer into the contacts_country_table 
	-- It's named here because of the different physical and mailing addresses
	, "id_contacts_physical_id_countryid" INTEGER NOT NUll
	, "id_contacts_physical_id_countyid" INTEGER NOT NULL 
	, "contact_mailing_address1" TEXT NOT NUll
	, "contact_mailing_address2" TEXT NOT NUll
	, "contact_mailing_city" TEXT NOT NUll
	, "contact_mailing_state" INTEGER NOT NUll
	, "contact_mailing_postcode" TEXT NOT NUll
	, "id_contacts_mailing_id_countryid" INTEGER NOT NUll
	, "id_contacts_mailing_id_countyid" INTEGER NOT NULL
	, "contact_main_phone" TEXT NOT NUll
	, "contact_cell_phone" TEXT NOT NUll
	, "contact_fax" TEXT NOT NUll
	, "contact_email1" TEXT NOT NUll
	, "contact_email2" TEXT NOT NUll
	, "contact_website" TEXT NOT NUll
	);
INSERT INTO contacts_table(id_contactsid,contact_last_name) 
VALUES (1,'Unknown','','','',''
		,''.''.''.''.''.''.''
		,''.''.''.''.''.''.''
		,'','',''
		,'','','');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (2,'Love','Dan','',5,''
		,'1109 Ridge St.','','Montrose',6,'81401',1,44
		,'1109 Ridge St.','','Montrose',6,'81401',1,44
		,'','970-201-0799',''
		,'drdal2008@gmail.com','','');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (3,'McGuire','Oogie','',2,'Weyr Associates, LLC'
		,'16870 Garvin Mesa Rd.','','Paonia',6,'81428',1,16
		,'16870 Garvin Mesa Rd.','','Paonia',6,'81428',1,16
		,'','970-527-3572',''
		,'support@animaltrakker.com','oogiem@animaltrakker.com'
		,'www.animaltrakker.com');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (4,'Brigner','Tiffany','','','CO Animal Health Laboratory'
		,'300 S. Technology Ct.','','Paonia',6,'80021',1,8
		,'300 S. Technology Ct.','','Paonia',6,'80021',1,8
		,'303-869-9230','','303-869-9232'
		,'',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (5,'','','','','CSU Fort Collins Laboratory'
		,'2450 Gilette Drive','','Fort Collins',6,'80526',1,36
		,'2450 Gilette Drive','','Fort Collins',6,'80526',1,36
		,'970-297-1281','','970-297-0320'
		,'dlab@colostate.edu',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (6,'','','','','Rocky Ford Vet. Diag. Lab.'
		,'27847 Road 21','','Rocky Ford',6,'81067',1,46
		,'27847 Road 21','','Rocky Ford',6,'81067',1,46
		,'719-254-6382','','719-254-6055'
		,'cvmbs-vdl_rockyford@colostate.edu',''
		,'');
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (7,'','','','','CSU Western Slope Vet. Diag. Lab.'
		,'3164 B 1/2 Road','','Grand Junction',6,'81503',1,40
		,'3164 B 1/2 Road','','Grand Junction',6,'81503',1,40
		,'970-243-0673','','970-242-0003'
		,'vdl_western_slope@colostate.edu',''
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (8,'Rolfe','Pete','','5',''
		,'4856 Old Wagon Rd.','','Delta',6,'81416',1,16
		,'4856 Old Wagon Rd.','','Delta',6,'81416',1,16
		,'','970-261-0799',''
		,'pete.rolfe@state.co.us',''
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (11,'Parsons','Geri','','','Optimal Livestock'
		,'','','','','','',''
		,'1001-A East Harmony Rd','Number 522','Ft. Collins',6,'80525',1,36
		,'','970-231-2477',''
		,'geri.parsons@optimalag.com','geriparsons2@gmail.com'
		,'');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (12,'','','','','Gene Check, Inc.'
		,'1175 58th Ave.','Suite 100','Greeley',6,'80634',1,63
		,'1175 58th Ave.','Suite 100','Greeley',6,'80634',1,63
		,'970-472-9951','',''
		,'genecheck@genecheck.com',''
		,'www.GeneCheck.com');		
INSERT INTO contacts_table(id_contactsid,contact_last_name,contact_first_name,contact_middle_name,contact_title,contact_title,contact_company,contact_physical_address1,contact_physical_address,contact_physical_city,contact_physical_state,contact_physical_postcode,id_contacts_physical_id_countryid,id_contacts_physical_id_countyid,contact_mailing_address1,contact_mailing_address2,contact_mailing_city,contact_mailing_state,contact_mailing_postcode,id_contacts_mailing_id_countryid,id_contacts_mailing_id_countyid,contact_main_phone,contact_cell_phone,contact_fax,contact_email1,contact_email2,contact_website)
VALUES (13,'Isaacs','Karissa','','','Flock 54 Superior Farms'
		,'2530 River Plaza Drive','Suite 200','Sacramento',5,'95833',1,''
		,'2530 River Plaza Drive','Suite 200','Sacramento',5,'95833',1,''
		,'970-629-1539','',''
		,'Karissa.Isaacs@SuperiorFarms.com',''
		,'https://www.flock54.com');	

CREATE TABLE "contacts_title_table" 
	("id_contactstitleid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "contacts_title" TEXT NOT NULL
	, "contacts_title_display_order" INTEGER NOT NULL
	);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (1,'Mr.',3);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (2,'Ms.',1);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (3,'Mrs.',2);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (4,'Mr. and Mrs.',4);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (5,'Dr.',5);
INSERT INTO contacts_title_table(id_contactstitleid,contacts_title,contacts_title_display_order) VALUES (6,'Unknown',6);

CREATE TABLE "contacts_veterinarian_license_table" 
	("id_contactsveterinarianlicenseid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" TEXT NOT NUll
	, "vet_license_type" INTEGER NOT NULL
	, "vet_license_number" TEXT NOT NUll
	, "vet_license_state_submission_status" TEXT NOT NULL
	, "vet_license_state" INTEGER NOT NULL
	, "vet_license_expiration_date" TEXT NOT NULL
	);

CREATE TABLE "contacts_veterinarian_table" 
	("id_contactsveterinarianid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" TEXT NOT NUll
	);

CREATE TABLE "custom_evaluation_number_options_table"
	("id_customevaluationnumberoptionsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_traitid" INTEGER NOT NULL
	, "custom_eval_number" Integer NOT NULL
	);
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (1,4,3);
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (2,7,4);
INSERT INTO custom_evaluation_number_options_table(id_customevaluationnumberoptionsid,id_traitid,custom_eval_number) VALUES (3,8,2);

CREATE TABLE "custom_evaluation_traits_table" 
	("id_custom_evaluationtraitsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_traitid" INTEGER NOT NULL
	, "custom_evaluation_item" TEXT NOT NULL
	, "custom_evaluation_order" INTEGER NOT NULL
	);

INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (1,4,'Satisfactory',1);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (2,4,'Unsatisfactory',2);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (3,4,'Recheck',3);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (4,7,'Excellent',1);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (5,7,'Satisfactory',2);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (6,7,'Questionable',3);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (7,7,'Unsatisfactory',4);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (8,8,'Keep',1);
INSERT INTO custom_evaluation_traits_table(id_custom_evaluationtraitsid,id_traitid,custom_evaluation_item,custom_evaluation_order) 
VALUES (9,8,'Ship',2);
CREATE TABLE "death_reason_table" 
	("id_deathreasonid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "death_reason" TEXT NOT NULL
	, "id_registry_id_contactsid" INTEGER NOT NULL
	, "death_reason_display_order" INTEGER NOT NULL
	);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (1,'Died Unknown',12,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (2,'Died Old Age',8,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (3,'Died Predator',10,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (4,'Died Illness',5,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (5,'Died Injury',6,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (6,'Died Stillborn',11,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (7,'Died Birth Defect',1,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (8,'Died Meat',7,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (9,'Died Euthanized',4,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (10,'Died Dystocia',3,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (11,'Died Other',9,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (12,'Died Culled',2,25);
INSERT INTO death_reason_table(id_deathreasonid,death_reason,death_reason_display_order,id_registry_id_contactsid) VALUES (13,'Died Administrative',13,25);
CREATE TABLE "drug_location_table" 
	("id_druglocationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "drug_location_name" TEXT NOT NULL
	, "drug_location_abbrev" TEXT NOT NULL
	, "drug_location_display_order" INTEGER NOT NULL
	);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (1,'Subcutaneous Right Side Armpit','SQ RS Armpit',3);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (2,'Subcutaneous Left Side Armpit','SQ LS Armpit',4);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (3,'Intermuscular Neck','IM Neck',2);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (4,'Vagina','V',11);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (5,'Mouth Drench','Mouth',9);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (6,'Intermuscular Leg','IM Leg',1);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (7,'Subcutaneous Right Side Neck','SQ RS Neck',7);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (8,'Subcutaneous Left Side Neck','SQ LS Neck',8);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (9,'Intravenous','IV',10);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (10,'Subcutaneous Right Side Behind Ear','SQ RS Ear',5);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (11,'Subcutaneous Left Side Behind Ear','SQ LS Ear',6);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (12,'Eye','Eye',12);
INSERT INTO drug_location_table(id_druglocationid,drug_location_name,drug_location_abbrev,drug_location_display_order) VALUES (13,'Subcutaneous Neck','SQ Neck',13);

CREATE TABLE "drug_table" 
	("id_drugid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NUll UNIQUE
	, "id_drugtypeid" INTEGER NOT NUll
	, "official_drug_name" TEXT NOT NUll
	, "generic_drug_name" TEXT NOT NUll
	, "drug_lot" TEXT NOT NUll
	, "drug_expire_date" TEXT NOT NUll
	, "drug_purchase_date" TEXT NOT NUll
	, "drug_amount_purchased" TEXT NOT NUll
	, "drug_cost" REAL NOT NUll
	, "id_drug_cost_id_unitsid" INTEGER NOT NUll
	, "drug_dispose_date" TEXT NOT NUll
	, "drug_gone" INTEGER NOT NUll
	, "drug_removable" INTEGER NOT NUll
	, "drug_meat_withdrawal" INTEGER NOT NUll
	, "id_meat_withdrawal_id_unitsid" INTEGER NOT NUll
	, "user_meat_withdrawal" INTEGER NOT NUll
	, "drug_milk_withdrawal" INTEGER NOT NUll
	, "id_milk_withdrawal_id_unitsid" INTEGER NOT NUll
	, "user_milk_withdrawal" INTEGER NOT NUll
	, "official_drug_dosage" TEXT NOT NUll
	, "off_label" INTEGER NOT NUll
	, "off_label_vet_id_contactsid" INTEGER NOT NUll
	, "user_drug_dosage" TEXT NOT NUll
	, "user_task_name" TEXT NOT NUll
	);

CREATE TABLE "drug_type_table" 
	("id_drugtypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "drug_type" TEXT NOT NULL
	, "drug_type_display_order" INTEGER NOT NULL
	);

INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (1,'Dewormer',7);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (2,'Vaccine',6);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (3,'Antibiotic',2);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (4,'Hormone',5);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (5,'Coccidiostat',3);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (6,'Feed Supplement',4);
INSERT INTO drug_type_table(id_drugtypeid,drug_type,drug_type_display_order) VALUES (7,'Analgesic',1);

CREATE TABLE "ebv_calculation_method_table"
	("id_ebvcalculationmethodid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "ebv_calculation_method" TEXT NOT NULL
	, "ebv_calculation_method_display_order" INTEGER NOT NULL
	);

INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_calculation_method,ebv_calculation_method_display_order) 
VALUES (1,'NSIP',3);
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_calculation_method,ebv_calculation_method_display_order) 
VALUES (2,'LambPlan',2);
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_calculation_method,ebv_calculation_method_display_order) 
VALUES (3,'BVest',1);
INSERT INTO ebv_calculation_method_table(id_ebvcalculationmethodid, ebv_calculation_method,ebv_calculation_method_display_order) 
VALUES (4,'Signet',4);

CREATE TABLE "embryo_freezing_method_table" 
	("id_embryofreezingmethodid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "embryo_freezing_method_name" TEXT NOT NULL UNIQUE
	, "embryo_freezing_method_display_order" INTEGER NOT NULL
	);
CREATE TABLE "embryo_grade_table" 
	("id_embryogradeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "embryo_grade_name" TEXT NOT NULL UNIQUE 
	, "embryo_grade_display_order" INTEGER NOT NULL
	);

CREATE TABLE "embryo_stage_table" 
	("id_embryostageid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "embryo_stage_name" TEXT NOT NULL UNIQUE
	, "embryo_stage_display_order" INTEGER NOT NULL
	);
CREATE TABLE "evaluation_trait_table" 
	("id_evaluationtraitid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "trait_name" TEXT NOT NULL
	, "id_evaluationtraittypeid" INTEGER NOT NULL
	, "evaluation_trait_display_order" INTEGER NOT NULL
	);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (1,'Scrotal Circumference in cm',2,1);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (2,'Sperm Motility % Motile',2,2);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (3,'Sperm Morphology % Normal',2,3);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (4,'Breeding Soundness Exam',3,1);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (5,'Weight',2,4);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (6,'Body Condition Score',2,5);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (7,'Optimal Ag Ram Test',3,2);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (8,'Simple Sort',3,3);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (9,'DEADS',1,1);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (10,'DetAbHeads',1,2);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (11,'KA',1,3);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (12,'LCOILS',1,4);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (13,'MPRs',1,5);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (14,'MPRs w/dr',1,6);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (15,'PD',1,7);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (16,'Pyriform',1,8);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (17,'Round',1,9);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (18,'Teratoid',1,10);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (19,'WBCs',1,11);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (20,'Epithelial Cells',1,12);
INSERT INTO evaluation_trait_table(id_evaluationtraitid,trait_name,id_evaluationtraittypeid,evaluation_trait_display_order) VALUES (21,'Scrotal Palpation',1,13);

CREATE TABLE "evaluation_trait_type_table" 
	("id_evaluationtraittypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "trait_type" TEXT NOT NULL
	, "trait_type_display_order" INTEGER NOT NULL
	);

INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order) VALUES (1,'Score 1 to 5',1);
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order) VALUES (2,'Real Value',2);
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order) VALUES (3,'User List',3);
INSERT INTO evaluation_trait_type_table(id_evaluationtraittypeid,trait_type,trait_type_display_order) VALUES (4,'Calculated Real Value',4);

CREATE TABLE "external_file_root_folder"
	( "id_externalfilerootfolderid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "absolute_path_root" TEXT NOT NULL
	);
CREATE TABLE "external_file_type_table" 
	("id_externalfiletypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "external_file_type" TEXT NOT NULL
	, "external_file_type_suffix" TEXT NOT NULL
	, "external_file_type_display_order" INTEGER NOT NULL
	);
INSERT INTO external_file_type_table(id_externalfiletypeid,external_file_type_display_order,external_file_type,external_file_type_suffix) VALUES (1,1,'Picture-JPG','JPG');
INSERT INTO external_file_type_table(id_externalfiletypeid,external_file_type_display_order,external_file_type,external_file_type_suffix) VALUES (2,2,'FLIR-JPG','JPG');
INSERT INTO external_file_type_table(id_externalfiletypeid,external_file_type_display_order,external_file_type,external_file_type_suffix) VALUES (3,3,'Portable Document','PDF');
INSERT INTO external_file_type_table(id_externalfiletypeid,external_file_type_display_order,external_file_type,external_file_type_suffix) VALUES (4,4,'DNA Sequence-FASTQ','fastq.gz');
INSERT INTO external_file_type_table(id_externalfiletypeid,external_file_type_display_order,external_file_type,external_file_type_suffix) VALUES (5,5,'CSV','CSV');

CREATE TABLE "farm_location_table" 
	("id_farmlocationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "farm_location_name" TEXT NOT NULL
	, "farm_location_abbreviation" TEXT NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "farm_location_display_order" INTEGER NOT NULL
	);
CREATE TABLE "feed_external_file_table" 
	("id_feedexternalfileid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_feedingredientid" INTEGER NOT NULL
	, "feed_external_file_path" TEXT NOT NULL
	, "feed_external_file_date" TEXT NOT NULL
	, "feed_external_file_time" TEXT NOT NULL
	, "id_externalfiletypeid" INTEGER NOT NULL
	);

CREATE TABLE "feed_ingredient_table" 
	("id_feedingredientid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	,"feed_ingredient_name" TEXT NOT NULL 
	,"feed_ingredient_contactsid" INTEGER NOT NULL
	,"feed_ingredient_cost" REAL NOT NULL
	,"feed_ingredient_cost_id_unitsid" INTEGER NOT NULL
	,"feed_ingredient_amount_purchased" INTEGER NOT NULL
	,"feed_ingredient_amount_id_unitsid" INTEGER NOT NULL
	,"feed_purchase_date" TEXT NOT NULL
	,"feed_remove_date" TEXT NOT NULL
	,"feed_gone" INTEGER NOT NULL
	);
CREATE TABLE "female_breeding_table" 
	("id_femalebreedingid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_animalid" INTEGER NOT NUll
	, "id_malebreedingid" INTEGER NOT NUll
	);
CREATE TABLE "flock_book_table" 
	("id_flockbookid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_registry_id_contactsid" INTEGER NOT NUll
	, "flock_book_volume_name" TEXT NOT NUll
	, "flock_book_publication_date" TEXT NOT NUll
	, "flock_book_volume_display_order" INTEGER NOT NUll
	);
--	id_contactsid is for the registry that this flock prefix applies to
CREATE TABLE "flock_prefix_table" 
	("id_flockprefixid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "flock_prefix" TEXT NOT NULL 
	, "id_contactsid" INTEGER NOT NUll
	);
INSERT INTO flock_prefix_table (id_flockprefixid, flock_prefix, id_contactsid)
VALUES (1, 'Desert Weyr', 3);

CREATE TABLE "genetic_characteristic_calculation_method_table"
	("id_geneticcharacteristiccalculationmethodid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "genetic_characteristic_calculation_method" TEXT NOT NULL
	, "genetic_characteristic_calculation_method_display_order" INTEGER NOT NULL
	);
INSERT INTO genetic_characteristic_calculation_method_table (id_geneticcharacteristiccalculationmethodid,genetic_characteristic_calculation_method,genetic_characteristic_calculation_method_display_order) VALUES (1,'DNA Sample',1);
INSERT INTO genetic_characteristic_calculation_method_table(id_geneticcharacteristiccalculationmethodid,genetic_characteristic_calculation_method,genetic_characteristic_calculation_method_display_order) VALUES (2,'Pedigree Deduction',2);
CREATE TABLE "genetic_characteristic_table"
	("id_geneticcharacteristicid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "genetic_characteristic_table_name" TEXT NOT NULL
	, "genetic_characteristic_table_display_order" INTEGER NOT NULL
	);
INSERT INTO genetic_characteristic_table (id_geneticcharacteristicid, genetic_characteristic_table_name, genetic_characteristic_table_display_order)
VALUES (1, 'codon136_table', 1);
INSERT INTO genetic_characteristic_table (id_geneticcharacteristicid, genetic_characteristic_table_name, genetic_characteristic_table_display_order)
VALUES (2, 'codon141_table', 2);
INSERT INTO genetic_characteristic_table (id_geneticcharacteristicid, genetic_characteristic_table_name, genetic_characteristic_table_display_order)
VALUES (3, 'codon154_table', 3);
INSERT INTO genetic_characteristic_table (id_geneticcharacteristicid, genetic_characteristic_table_name, genetic_characteristic_table_display_order)
VALUES (4, 'codon171_table', 4);
-- 	id_contactsid is a pointer to the registry that ues those horn types
-- Designed to allow different registries to ahv different names for various horn types.
CREATE TABLE "horn_type_table" 
	("id_horntypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_contactsid" INTEGER NOT NULL
	, "horn_type" TEXT NOT NULL
	, "horn_type_abbrev" TEXT NOT NULL
	, "horn_type_display_order" INTEGER NOT NULL
	);
CREATE TABLE "id_location_table" 
	("id_idlocationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_location_name" TEXT NOT NULL DEFAULT ('Right Ear')
	, "id_location_abbrev" TEXT (2) NOT NULL DEFAULT ('RE')
	, "id_location_display_order" INTEGER NOT NULL
	);
CREATE TABLE "id_remove_reason_table" 
	("id_idremovereasonid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_remove_reason" TEXT NOT NULL
	, "id_remove_reason_display_order" INTEGER NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (1,'Lost',1,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (2,'Unreadable',2,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (3,'Infection',3,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (4,'Malfunction',4,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (5,'Incompatible with Management System',5,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (6,'Wore Off',6,1);
INSERT INTO id_remove_reason_table(id_idremovereasonid,id_remove_reason,id_remove_reason_display_order,id_contactsid) VALUES (7,'Replaced',7,1);
CREATE TABLE "id_type_table" 
	("id_idtypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_type_name" TEXT NOT NULL
	, "id_type_abbrev" TEXT NOT NULL
	, "id_type_display_order" INTEGER NOT NULL
	);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (1,'Federal','Fed',4);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (2,'Electronic','EID',1);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (3,'Paint','Pnt',6);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (4,'Farm','Farm',2);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (5,'Tattoo','Tat',9);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (6,'Split','Sp',8);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (7,'Notch','Nch',7);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (8,'Name','Name',5);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (9,'Freeze Brand','Fz',10);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (10,'Trich','Tr',3);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (11,'NUES','NUES',11);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (12,'Sale Order','Sale',12);
INSERT INTO id_type_table(id_idtypeid,id_type_name,id_type_abbrev,id_type_display_order) VALUES (13,'Bangs','Bangs',13);

CREATE TABLE "lab_test_external_submission_form_table" 
	("id_labtestexternalsubmissionformid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_externalfiletypeid" TEXT NOT NULL
	, "id_tissuetestid" TEXT NOT NULL
	, "id_contactsid" TEXT NOT NULL
	, "lab_submission_form_filename" TEXT NOT NULL
	);
INSERT INTO 
lab_test_external_submission_form_table(id_labtestexternalsubmissionformid,id_externalfiletypeid,id_tissuetestid,id_contactsid,lab_submission_form_filename) 
VALUES (1,1,1,1, "testing.pdf");

CREATE TABLE "last_evaluation_table" 
	("id_lastevaluationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_traitid" INTEGER NOT NULL
	, "id_unitsid" INTEGER NOT NULL
	);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (1,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (2,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (3,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (4,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (5,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (6,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (7,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (8,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (9,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (10,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (11,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (12,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (13,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (14,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (15,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (16,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (17,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (18,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (19,0,0);
INSERT INTO last_evaluation_table(id_lastevaluationid,id_traitid,id_unitsid) VALUES (20,0,0);
CREATE TABLE "male_breeding_table" 
	("id_malebreedingid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "date_male_in" TEXT NOT NUll
	, "time_male_in" TEXT NOT NUll
	, "date_male_out" TEXT NOT NUll
	, "time_male_out" TEXT NOT NUll
	, "id_servicetypeid" INTEGER NOT NUll
	, "id_storedsemenid" INTEGER NOT NUll
	);

CREATE TABLE "management_group_table" 
	("id_managementgroupid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "management_group" TEXT NOT NULL
	, "management_group_display_order" INTEGER NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	);

-- 	Similar to the contacts_note_table but this one is for the registrar
--	to enter notes on individual owners
CREATE TABLE "owner_note_table" 
	("id_ownernoteid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "id_contactsid" INTEGER NOT NUll
	, "owner_note_date" TEXT NOT NUll
	, "owner_note_text" TEXT NOT NUll
	, "id_registry_id_contactsid" INTEGER NOT NUll
	);

CREATE TABLE "owner_registration_table" 
	("id_ownerregistrationid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NULL 
	, "membership_number" TEXT NOT NULL
	, "id_registry_id_contactsid" INTEGER NOT NULL 
	, "date_joined" TEXT NOT NUll
	, "dues_paid_until" TEXT NOT NUll
	, "date_resigned" TEXT NOT NUll
	, "online_password" TEXT NOT NUll
	, "id_membershipregionid" INTEGER NOT NUll
	, "id_flockprefixid" INTEGER NOT NUll
	, "id_registrymembershipstatusid" INTEGER NOT NUll
	, "id_registrymembershiptypeid" INTEGER NOT NUll
	, "board_member" INTEGER NOT NUll
	, "last_census" TEXT NOT NUll
	);
CREATE TABLE "predefined_notes_table" 
	("id_predefinednotesid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "predefined_note_text" TEXT NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "predefined_note_display_order" INTEGER NOT NULL
	);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (1,'Cull',11,4);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (2,'Dilute Sample',11,1);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (3,'Retest or Cull',11,3);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (4,'Urine in Sample',11,2);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (5,'Retest',11,5);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (6,'Excellent Semen',11,6);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (7,'Shorts',11,7);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (8,'Good Semen',11,8);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (9,'Slightly Thin',11,9);
INSERT INTO predefined_notes_table(id_predefinednotesid,predefined_note_text,id_contactsid,predefined_note_display_order) 
VALUES (10,'Small Scrotum',11,10);


--	id_contactsid is for the registry that this registration type applies to
CREATE TABLE "registration_type_table" 
	("id_registrationtypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "registration_type" TEXT NOT NUll
	, "registration_type_abbrev" TEXT NOT NUll
	, "registration_type_display_order" INTEGER NOT NUll
	);
CREATE TABLE "registry_info_table" 
	("id_registryinfoid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "registry_founded_date" TEXT NOT NUll
	, "registry_closed_date" TEXT NOT NUll
	, "registry_abbrev" TEXT NOT NUll
	, "id_speciesid" INTEGER NOT NUll
	);
--	id_contactsid is for the registry that this region applies to
CREATE TABLE "registry_membership_region_table" 
	("id_registrymembershipregionid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "membership_region" TEXT NOT NUll
	, "membership_region_number" INTEGER NOT NUll
	, "membership_region_display_order" INTEGER NOT NUll
	);

INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (1,1,'Eastern',1,1);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (2,1,'Central',2,2);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (3,1,'Mountain',3,3);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (4,1,'Pacific',4,4);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (5,1,'Alaskan',5,5);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (6,1,'Hawaii-Aleutian',6,6);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (7,1,'Canada',7,7);
INSERT INTO registry_membership_region_table(id_registrymembershipregionid,id_contactsid,membership_region,membership_region_number, membership_region_display_order) 
VALUES (8,1,'Overseas',8,8);

--	id_contactsid is for the registry that this membership status applies to
CREATE TABLE "registry_membership_status_table" 
	("id_registrymembershipstatusid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "membership_status" TEXT NOT NUll
	, "membership_status_abbrev" TEXT NOT NUll
	, "membership_status_display_order" INTEGER NOT NUll
	);
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactsid,membership_status,membership_status_abbrev, membership_status_display_order) 
VALUES (1,1,'On Hold','H',2);
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactsid,membership_status,membership_status_abbrev, membership_status_display_order) 
VALUES (2,1,'Active','A',1);
INSERT INTO registry_membership_status_table(id_registrymembershipstatusid,id_contactsid,membership_status,membership_status_abbrev, membership_status_display_order) 
VALUES (3,1,'Resigned','R',3);

--	id_contactsid is for the registry that this membership type applies to
CREATE TABLE "registry_membership_type_table"
	("id_registrymembershiptypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "id_contactsid" INTEGER NOT NUll
	, "membership_type" TEXT NOT NUll
	, "membership_type_abbrev" TEXT NOT NUll
	, "membership_type_display_order" INTEGER NOT NUll
	);
INSERT INTO registry_membership_type_table(id_registrymembershiptypeid,id_contactsid,membership_type,membership_type_abbrev, membership_type_display_order) 
VALUES (1,1,'Full','F',1);
INSERT INTO registry_membership_type_table(id_registrymembershiptypeid,id_contactsid,membership_type,membership_type_abbrev, membership_type_display_order) 
VALUES (2,1,'Associate','A',2);
INSERT INTO registry_membership_type_table(id_registrymembershiptypeid,id_contactsid,membership_type,membership_type_abbrev, membership_type_display_order) 
VALUES (3,1,'Youth','Y',3);
INSERT INTO registry_membership_type_table(id_registrymembershiptypeid,id_contactsid,membership_type,membership_type_abbrev, membership_type_display_order) 
VALUES (4,1,'Life','Y',4);
INSERT INTO registry_membership_type_table(id_registrymembershiptypeid,id_contactsid,membership_type,membership_type_abbrev, membership_type_display_order) 
VALUES (5,1,'Overseas','Y',5);
CREATE TABLE "scrapie_flock_table" 
	("id_scrapieflockid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "scrapie_flockid" TEXT NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "scrapie_flock_display_order" INTEGER NOT NULL
	);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (1,'WY12002',1,5);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (2,'COGF03',1,1);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (3,'OR00431',1,3);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (4,'COWA67',1,2);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (5,'MT0151',1,4);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (6,'CA17415',1,6);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (7,'COMF20',1,7);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (8,'COSM08',1,8);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (9,'WY08020',1,9);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (10,'WY10004',1,10);
INSERT INTO scrapie_flock_table(id_scrapieflockid,scrapie_flockid,id_contactsid,scrapie_flock_display_order) VALUES (11,'CODL54',14,11);

CREATE TABLE "semen_extender_table" (
	"id_semenextenderid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "semen_extender_name" TEXT NOT NULL
	, "semen_extender_display_order" INTEGER NOT NULL
	);

CREATE TABLE "service_type_table" 
	("id_servicetypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "service_type" TEXT NOT NULL
	, "service_abbrev" TEXT NOT NULL
	, "service_type_display_order" INTEGER NOT NULL
	);

INSERT INTO service_type_table(id_servicetypeid,service_type,service_abbrev,service_type_display_order) VALUES (1,'Natural','N',1);
INSERT INTO service_type_table(id_servicetypeid,service_type,service_abbrev,service_type_display_order) VALUES (2,'Artificial Insemination Frozen Laproscopic','AI Z L',5);
INSERT INTO service_type_table(id_servicetypeid,service_type,service_abbrev,service_type_display_order) VALUES (3,'Artificial Insemination Frozen Vaginal','AI Z V',3);
INSERT INTO service_type_table(id_servicetypeid,service_type,service_abbrev,service_type_display_order) VALUES (4,'Artificial Insemination Fresh Laproscopic','AI F L',4);
INSERT INTO service_type_table(id_servicetypeid,service_type,service_abbrev,service_type_display_order) VALUES (5,'Artificial Insemination Fresh Vaginal','AI F V',2);

CREATE TABLE "sex_table" 
	("id_sexid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "sex_name" TEXT NOT NULL 
	, "sex_abbrev" TEXT NOT NULL
	, "sex_standard" TEXT NOT NULL
	, "sex_abbrev_standard" TEXT NOT NULL
	, "sex_display_order" INTEGER NOT NULL
	, "id_speciesid" INTEGER NOT NULL
	);

INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (1,'Ram','R','Male','M',1,1);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (2,'Ewe','E','Female','F',2,1);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (3,'Wether','W','Castrate','C',3,1);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (4,'Unknown','U','Unknown','U',4,1);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (5,'Buck','B','Male','M',1,2);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (6,'Doe','D','Female','F',2,2);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (7,'Wether','W','Castrate','C',3,2);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (8,'Unknown','U','Unknown','U',4,2);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (9,'Bull','B','Male','M',1,3);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (10,'Cow','C','Female','F',2,3);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (11,'Steer','S','Castrate','C',3,3);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (12,'Unknown','U','Unknown','U',4,3);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (13,'Stallion','S','Male','M',1,4);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (14,'Mare','M','Female','F',2,4);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (15,'Gelding','G','Castrate','C',3,4);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (16,'Unknown','U','Unknown','U',4,4);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (17,'Jack','JK','Male','M',1,5);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (18,'Jenny','JN','Female','F',2,5);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (19,'Gelding','G','Castrate','C',3,5);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (20,'Unknown','U','Unknown','U',4,5);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (21,'Boar','B','Male','M',1,6);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (22,'Sow','S','Female','F',2,6);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (23,'Barrow','BW','Castrate','C',3,6);
INSERT INTO sex_table(id_sexid,sex_name,sex_abbrev,sex_standard,sex_abbrev_standard,sex_display_order,id_speciesid) VALUES (24,'Unknown','U','Unknown','U',4,6);

CREATE TABLE "sheep_ebv_date_ranges_table" 
	("id_sheepebvdaterangesid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "age_name" TEXT NOT NULL
	, "lambplan_minimum_days" INTEGER NOT NULL
	, "lambplan_maximum_days" INTEGER NOT NULL
	, "nsip_minimum_days" INTEGER NOT NULL
	, "nsip_maximum_days" INTEGER NOT NULL
	, "user_minimum_days" INTEGER NOT NULL
	, "user_maximum_days" INTEGER NOT NULL
	, "lambplan_optimal_days" INTEGER NOT NULL
	, "nsip_optimal_days" INTEGER NOT NULL
	, "user_optimal_days" INTEGER NOT NULL
	);
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('1','Birth','0','1','0','1','0','1','1','1','1');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('2','Weaning','42','120','40','120','40','120','80','60','50'
);
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('3','Early Post Weaning','120','210','120','210','120','210','','','120');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('4','Postweaning','210','300','160','340','160','340','','','250');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('5','Yearling','300','400','290','430','290','430','','','365');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('6','Hogget','400','540','410','550','420','550','','','470');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('7','Adult','421','1107','421','1107','421','1107','','','730');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('8','Adult3','655','1549','655','1549','655','1549','','','1095');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('9','Adult4','918','1990','918','1990','918','1990','','','1460');
INSERT INTO sheep_ebv_date_ranges_table (id_sheepebvdaterangesid, age_name, lambplan_minimum_days, lambplan_maximum_days, nsip_minimum_days, nsip_maximum_days, user_minimum_days, user_maximum_days, lambplan_optimal_days, nsip_optimal_days, user_optimal_days)
VALUES ('10','Adult5','1181','2553','1181','2553','1181','2553','','','1825');

CREATE TABLE "sheep_ebv_nsip_cross_reference_table" 
	("id_sheepebvnsipcrossreferenceid" INTEGER PRIMARY KEY NOT NULL
	, "animaltrakker_table_name" TEXT NOT NULL
	, "animaltrakker_field_name" TEXT NOT NULL
	, "lambplan_field_name" TEXT NOT NULL
	);

INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_table','nsip_id','ID');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_table','sex','SEX');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_date','DATE');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','which_run','RUN_NAME');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_birth_weight','BWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_birth_weight_acc','ACC_BWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_weight','WWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_weight_acc','ACC_WWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_weight','PWWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_weight_acc','ACC_PWWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_weight','YWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_weight_acc','ACC_YWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_weight','HWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_weight_acc','ACC_HWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_weight','AWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_weight_acc','ACC_AWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_fat','WFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_fat_acc','ACC_WCF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_fat','PFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_fat_acc','ACC_PWCF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fat','YFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fat_acc','ACC_YCF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fat','HFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fat_acc','ACC_HCF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_emd','WEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_emd_acc','ACC_WEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_emd','PEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_emd_acc','ACC_PEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_emd','YEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_emd_acc','ACC_YEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_emd','HEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_emd_acc','ACC_HEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_diameter','YFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_diameter_acc','ACC_YFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_diameter','HFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_diameter_acc','ACC_HFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_diameter','AFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_diameter_acc','ACC_AFD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_greasy_fleece_weight','YGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_greasy_fleece_weight_acc','ACC_YGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_greasy_fleece_weight','HGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_greasy_fleece_weight_acc','ACC_HGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_greasy_fleece_weight','AGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_greasy_fleece_weight_acc','ACC_AGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_clean_fleece_weight','YCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_clean_fleece_weight_acc','ACC_YCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_clean_fleece_weight','HCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_clean_fleece_weight_acc','ACC_HCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_clean_fleece_weight','ACFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_clean_fleece_weight_acc','ACC_ACFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_yield','YYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_yield_acc','ACC_YYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_yield','HYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_yield_acc','ACC_HYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_yield','AYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_yield_acc','ACC_AYLD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fiber_diameter_variation','YFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fiber_diameter_variation_acc','ACC_YFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fiber_diameter_variation','HFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fiber_diameter_variation_acc','ACC_HFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fiber_diameter_variation','AFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fiber_diameter_variation_acc','ACC_AFDCV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_staple_strength','YSS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_staple_strength_acc','ACC_YSS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_staple_strength','HSS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_staple_strength_acc','ACC_HSS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_staple_strength','ASS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_staple_strength_acc','ACC_ASS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_staple_length','YSL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_staple_length_acc','ACC_YSL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_staple_length','HSL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_staple_length_acc','ACC_HSL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_staple_length','ASL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_staple_length_acc','ACC_ASL');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_curvature','YCURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fleece_curvature_acc','ACC_YCURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_curvature','HCURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fleece_curvature_acc','ACC_HCURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_curvature','ACURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_adult_fleece_curvature_acc','ACC_ACURV');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_fec','WFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_wean_fec_acc','ACC_WFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_fec','PFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_fec_acc','ACC_PFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fec','YFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_fec_acc','ACC_YFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fec','HFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_fec_acc','ACC_HFEC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_scrotal','PSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_post_wean_scrotal_acc','ACC_PSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_scrotal','YSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_scrotal_acc','ACC_YSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_scrotal','HSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_hogget_scrotal_acc','ACC_HSC');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_number_lambs_born','NLB');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_number_lambs_born_acc','ACC_NLB');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_number_lambs_born','YNLB');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_number_lambs_born_acc','ACC_YNLB');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_number_lambs_weaned','NLW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_number_lambs_weaned_acc','ACC_NLW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_number_lambs_weaned','YNLW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_yearling_number_lambs_weaned_acc','ACC_YNLW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_maternal_birth_weight','MBWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_maternal_birth_weight_acc','ACC_MBWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_maternal_wean_weight','MWWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_maternal_wean_weight_acc','ACC_MLWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','border_dollar_index','INDEX_2');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','border_dollar_acc','A_INDEX_2');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','self_replacing_carcass_index','INDEX_4');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','self_replacing_carcass_acc','A_INDEX_4');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','self_replacing_carcass_no_repro_index','INDEX04');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','self_replacing_carcass_no_repro_acc','A_INDEX04');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_plus_index','INDEX_8');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_plus_acc','A_INDEX_8');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','spare_index','INDEX_9');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','spare_index_acc','A_INDEX_9');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','lamb_2020_index','INDEX_13');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','lamb_2020__acc','A_INDEX_13');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_dollar_index','INDEX_14');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_dollar_acc','A_INDEX_14');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_dollar_no_repro_index','INDEX014');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_dollar_no_repro_acc','A_INDEX014');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','coopworth_dollar_index','INDEX_15');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','coopworth_dollar_acc','A_INDEX_15');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','spare_2_index','INDEX_24');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','spare_2_index_acc','A_INDEX_24');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dual_purpose_dollar_index','INDEX_25');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dual_purpose_dollar_acc','A_INDEX_25');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dual_purpose_dollar_no_repro_index','INDEX025');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dual_purpose_dollar_no_repro_acc','A_INDEX025');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','export_index','INDEX_E');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','trade_index','INDEX_T');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','merino_dp_index','INDEX1');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','merino_dp_acc','A_INDEX1');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','merino_dp_plus_index','INDEX2');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','merino_dp_plus_acc','A_INDEX2');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','fine_medium_index','INDEX3');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','fine_medium_acc','A_INDEX3');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','fine_medium_plus_index','INDEX4');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','fine_medium_plus_acc','A_INDEX4');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','samm_index','INDEX5');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','samm_acc','A_INDEX5');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dohne_no_repro_index','INDEX6');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dohne_no_repro_acc','A_INDEX6');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','superfine_index','INDEX7');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','superfine_acc','A_INDEX7');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','superfine_plus_index','INDEX8');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','superfine_plus_acc','A_INDEX8');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','usa_maternal_index','USERINDEX');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_greasy_fleece_weight','MGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_greasy_fleece_weight_acc','ACC_MGFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_clean_fleece_weight','MCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','maternal_clean_fleece_weight_acc','ACC_MCFW');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_lambease_direct','LE_DIR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_lambease_direct_acc','ACC_LE_DIR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_lambease_daughter','LE_DAU');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_lambease_daughter_acc','ACC_LE_DAU');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_gestation_length','GL_DIR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_gestation_length_acc','ACC_GL_DIR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_gestation_length_daughter','GL_DAU');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','ebv_gestation_length_daughter_acc','ACC_GL_DAU');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','early_breech_wrinkle','EBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','early_breech_wrinkle_acc','ACC_EBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_breech_wrinkle','LBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_breech_wrinkle_acc','ACC_LBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','early_body_wrinkle','EDBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','early_body_wrinkle_acc','ACC_EDBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_body_wrinkle','LDBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_body_wrinkle_acc','ACC_LDBWR');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_dag','LDAG');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','late_dag_acc','ACC_LDAG');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','intramuscular_fat','IMF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','intramuscular_fat_acc','ACC_IMF');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_shear_force','SHRF5');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_shear_force_acc','ACC_SHRF5');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dressing_percentage','DRESS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','dressing_percentage_acc','ACC_DRESS');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','lean_meat_yield','LMY');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','lean_meat_yield_acc','ACC_LMY');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','hot_carcass_weight','HCWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','hot_carcass_weight_acc','ACC_HCWT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_fat','CCFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_fat_acc','ACC_CCFAT');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_eye_muscle_depth','CCEMD');
INSERT INTO sheep_ebv_nsip_cross_reference_table (animaltrakker_table_name,animaltrakker_field_name,lambplan_field_name)
VALUES('sheep_ebv_table','carcass_eye_muscle_depth_acc','ACC_CCEMD');

CREATE TABLE "sheep_ebv_table" 
	("id_sheepebvid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "sheep_id" INTEGER NOT NULL
	, "ebv_date" TEXT NOT NULL
	, "usa_maternal_index" REAL NOT NULL
	, "maternal_dollar_index" REAL NOT NULL
	, "maternal_dollar_acc" REAL NOT NULL
	, "ebv_birth_weight" REAL NOT NULL
	, "ebv_birth_weight_acc" REAL NOT NULL
	, "ebv_wean_weight" REAL NOT NULL
	, "ebv_wean_weight_acc" REAL NOT NULL
	, "ebv_maternal_birth_weight" REAL NOT NULL
	, "ebv_maternal_birth_weight_acc" REAL NOT NULL
	, "ebv_maternal_wean_weight" REAL NOT NULL
	, "ebv_maternal_wean_weight_acc" REAL NOT NULL
	, "ebv_post_wean_weight" REAL NOT NULL
	, "ebv_post_wean_weight_acc" REAL NOT NULL
	, "ebv_yearling_weight" REAL NOT NULL
	, "ebv_yearling_weight_acc" REAL NOT NULL
	, "ebv_hogget_weight" REAL NOT NULL
	, "ebv_hogget_weight_acc" REAL NOT NULL
	, "ebv_adult_weight" REAL NOT NULL
	, "ebv_adult_weight_acc" REAL NOT NULL
	, "ebv_wean_fat" REAL NOT NULL
	, "ebv_wean_fat_acc" REAL NOT NULL
	, "ebv_post_wean_fat" REAL NOT NULL
	, "ebv_post_wean_fat_acc" REAL NOT NULL
	, "ebv_yearling_fat" REAL NOT NULL
	, "ebv_yearling_fat_acc" REAL NOT NULL
	, "ebv_hogget_fat" REAL NOT NULL
	, "ebv_hogget_fat_acc" REAL NOT NULL
	, "ebv_wean_emd" REAL,"ebv_wean_emd_acc" REAL NOT NULL
	, "ebv_post_wean_emd" REAL NOT NULL
	, "ebv_post_wean_emd_acc" REAL NOT NULL
	, "ebv_yearling_emd" REAL NOT NULL
	, "ebv_yearling_emd_acc" REAL NOT NULL
	, "ebv_hogget_emd" REAL NOT NULL
	, "ebv_hogget_emd_acc" REAL NOT NULL
	, "ebv_wean_fec" REAL NOT NULL
	, "ebv_wean_fec_acc" REAL NOT NULL
	, "ebv_post_wean_fec" REAL NOT NULL
	, "ebv_post_wean_fec_acc" REAL NOT NULL
	, "ebv_yearling_fec" REAL NOT NULL
	, "ebv_yearling_fec_acc" REAL NOT NULL
	, "ebv_hogget_fec" REAL NOT NULL
	, "ebv_hogget_fec_acc" REAL NOT NULL
	, "ebv_post_wean_scrotal" REAL NOT NULL
	, "ebv_post_wean_scrotal_acc" REAL NOT NULL
	, "ebv_yearling_scrotal" REAL NOT NULL
	, "ebv_yearling_scrotal_acc" REAL NOT NULL
	, "ebv_hogget_scrotal" REAL NOT NULL
	, "ebv_hogget_scrotal_acc" REAL NOT NULL
	, "ebv_number_lambs_born" REAL NOT NULL
	, "ebv_number_lambs_born_acc" REAL NOT NULL
	, "ebv_number_lambs_weaned" REAL NOT NULL
	, "ebv_number_lambs_weaned_acc" REAL NOT NULL
	, "ebv_yearling_fleece_diameter" REAL NOT NULL
	, "ebv_yearling_fleece_diameter_acc" REAL NOT NULL
	, "ebv_hogget_fleece_diameter" REAL NOT NULL
	, "ebv_hogget_fleece_diameter_acc" REAL NOT NULL
	, "ebv_adult_fleece_diameter" REAL NOT NULL
	, "ebv_adult_fleece_diameter_acc" REAL NOT NULL
	, "ebv_yearling_greasy_fleece_weight" REAL NOT NULL
	, "ebv_yearling_greasy_fleece_weight_acc" REAL NOT NULL
	, "ebv_hogget_greasy_fleece_weight" REAL NOT NULL
	, "ebv_hogget_greasy_fleece_weight_acc" REAL NOT NULL
	, "ebv_adult_greasy_fleece_weight" REAL NOT NULL
	, "ebv_adult_greasy_fleece_weight_acc" REAL NOT NULL
	, "ebv_yearling_clean_fleece_weight" REAL NOT NULL
	, "ebv_yearling_clean_fleece_weight_acc" REAL NOT NULL
	, "ebv_hogget_clean_fleece_weight" REAL NOT NULL
	, "ebv_hogget_clean_fleece_weight_acc" REAL NOT NULL
	, "ebv_adult_clean_fleece_weight" REAL NOT NULL
	, "ebv_adult_clean_fleece_weight_acc" REAL NOT NULL
	, "ebv_yearling_fleece_yield" REAL NOT NULL
	, "ebv_yearling_fleece_yield_acc" REAL NOT NULL
	, "ebv_hogget_fleece_yield" REAL NOT NULL
	, "ebv_hogget_fleece_yield_acc" REAL NOT NULL
	, "ebv_adult_fleece_yield" REAL NOT NULL
	, "ebv_adult_fleece_yield_acc" REAL NOT NULL
	, "ebv_yearling_fiber_diameter_variation" REAL NOT NULL
	, "ebv_yearling_fiber_diameter_variation_acc" REAL NOT NULL
	, "ebv_hogget_fiber_diameter_variation" REAL NOT NULL
	, "ebv_hogget_fiber_diameter_variation_acc" REAL NOT NULL
	, "ebv_adult_fiber_diameter_variation" REAL NOT NULL
	, "ebv_adult_fiber_diameter_variation_acc" REAL NOT NULL
	, "ebv_yearling_staple_strength" REAL NOT NULL
	, "ebv_yearling_staple_strength_acc" REAL NOT NULL
	, "ebv_hogget_staple_strength" REAL NOT NULL
	, "ebv_hogget_staple_strength_acc" REAL NOT NULL
	, "ebv_adult_staple_strength" REAL NOT NULL
	, "ebv_adult_staple_strength_acc" REAL NOT NULL
	, "ebv_yearling_staple_length" REAL NOT NULL
	, "ebv_yearling_staple_length_acc" REAL NOT NULL
	, "ebv_hogget_staple_length" REAL NOT NULL
	, "ebv_hogget_staple_length_acc" REAL NOT NULL
	, "ebv_adult_staple_length" REAL NOT NULL
	, "ebv_adult_staple_length_acc" REAL NOT NULL
	, "ebv_yearling_fleece_curvature" REAL NOT NULL
	, "ebv_yearling_fleece_curvature_acc" REAL NOT NULL
	, "ebv_hogget_fleece_curvature" REAL NOT NULL
	, "ebv_hogget_fleece_curvature_acc" REAL NOT NULL
	, "ebv_adult_fleece_curvature" REAL NOT NULL
	, "ebv_adult_fleece_curvature_acc" REAL NOT NULL
	, "ebv_lambease_direct" REAL NOT NULL
	, "ebv_lambease_direct_acc" REAL NOT NULL
	, "ebv_lambease_daughter" REAL NOT NULL
	, "ebv_lambease_daughter_acc" REAL NOT NULL
	, "ebv_gestation_length" REAL NOT NULL
	, "ebv_gestation_length_acc" REAL NOT NULL
	, "ebv_gestation_length_daughter" REAL NOT NULL
	, "ebv_gestation_length_daughter_acc" REAL NOT NULL
	, "self_replacing_carcass_index" REAL NOT NULL
	, "self_replacing_carcass_acc" REAL NOT NULL
	, "self_replacing_carcass_no_repro_index" REAL NOT NULL
	, "self_replacing_carcass_no_repro_acc" REAL NOT NULL
	, "carcass_plus_index" REAL NOT NULL
	, "carcass_plus_acc" REAL NOT NULL
	, "lamb_2020_index" REAL NOT NULL
	, "lamb_2020_acc" REAL NOT NULL
	, "maternal_dollar_no_repro_index" REAL NOT NULL
	, "maternal_dollar_no_repro_acc" REAL NOT NULL
	, "dual_purpose_dollar_index" REAL NOT NULL
	, "dual_purpose_dollar_acc" REAL NOT NULL
	, "dual_purpose_dollar_no_repro_index" REAL NOT NULL
	, "dual_purpose_dollar_no_repro_acc" REAL NOT NULL
	, "which_run" TEXT NOT NULL
	, "ebv_yearling_number_lambs_born" REAL NOT NULL
	, "ebv_yearling_number_lambs_born_acc" REAL NOT NULL
	, "ebv_yearling_number_lambs_weaned" REAL NOT NULL
	, "ebv_yearling_number_lambs_weaned_acc" REAL NOT NULL
	, "border_dollar_index" REAL NOT NULL
	, "border_dollar_acc" REAL NOT NULL
	, "spare_index" REAL NOT NULL
	, "spare_index_acc" REAL NOT NULL
	, "coopworth_dollar_index" REAL NOT NULL
	, "coopworth_dollar_acc" REAL NOT NULL
	, "spare_2_index" REAL NOT NULL
	, "spare_2_index_acc" REAL NOT NULL
	, "export_index" REAL NOT NULL
	, "trade_index" REAL NOT NULL
	, "merino_dp_index" REAL NOT NULL
	, "merino_dp_acc" REAL NOT NULL
	, "merino_dp_plus_index" REAL NOT NULL
	, "merino_dp_plus_acc" REAL NOT NULL
	, "fine_medium_index" REAL NOT NULL
	, "fine_medium_acc" REAL NOT NULL
	, "fine_medium_plus_index" REAL NOT NULL
	, "fine_medium_plus_acc" REAL NOT NULL
	, "samm_index" REAL NOT NULL
	, "samm_acc" REAL NOT NULL
	, "dohne_no_repro_index" REAL NOT NULL
	, "dohne_no_repro_acc" REAL NOT NULL
	, "superfine_index" REAL NOT NULL
	, "superfine_acc" REAL NOT NULL
	, "superfine_plus_index" REAL NOT NULL
	, "superfine_plus_acc" REAL NOT NULL
	, "maternal_greasy_fleece_weight" REAL NOT NULL
	, "maternal_greasy_fleece_weight_acc" REAL NOT NULL
	, "maternal_clean_fleece_weight" REAL NOT NULL
	, "maternal_clean_fleece_weight_acc" REAL NOT NULL
	, "early_breech_wrinkle" REAL NOT NULL
	, "early_breech_wrinkle_acc" REAL NOT NULL
	, "late_breech_wrinkle" REAL NOT NULL
	, "late_breech_wrinkle_acc" REAL NOT NULL
	, "early_body_wrinkle" REAL NOT NULL
	, "early_body_wrinkle_acc" REAL NOT NULL
	, "late_body_wrinkle" REAL NOT NULL
	, "late_body_wrinkle_acc" REAL NOT NULL
	, "late_dag" REAL NOT NULL
	, "late_dag_acc" REAL NOT NULL
	, "ebv_calculation_method" INTEGER NOT NULL
	, "intramuscular_fat" REAL NOT NULL
	, "intramuscular_fat_acc" REAL NOT NULL
	, "carcass_shear_force" REAL NOT NULL
	, "carcass_shear_force_acc" REAL NOT NULL
	, "dressing_percentage" REAL NOT NULL
	, "dressing_percentage_acc" REAL NOT NULL
	, "lean_meat_yield" REAL NOT NULL
	, "lean_meat_yield_acc" REAL NOT NULL
	, "hot_carcass_weight" REAL NOT NULL
	, "hot_carcass_weight_acc" REAL NOT NULL
	, "carcass_fat" REAL NOT NULL
	, "carcass_fat_acc" REAL NOT NULL
	, "carcass_eye_muscle_depth" REAL NOT NULL
	, "carcass_eye_muscle_depth_acc" REAL NOT NULL
	);

CREATE TABLE "sheep_fleece_weight_adjustment_table" 
	("id_sheepfleeceweightadjustmentid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "adjustment_name" TEXT NOT NULL
	, "ewe_age_2yr" REAL NOT NULL
	, "ewe_age_3yr" REAL NOT NULL
	, "ewe_age_4_5yr" REAL NOT NULL
	, "ewe_age_6_7yr" REAL NOT NULL
	, "ewe_age_8yr_up" REAL NOT NULL
	, "source_reference" TEXT NOT NULL
	);
INSERT INTO sheep_fleece_weight_adjustment_table (id_sheepfleeceweightadjustmentid, adjustment_name, ewe_age_2yr, ewe_age_3yr, ewe_age_4_5yr, ewe_age_6_7yr, ewe_age_8yr_up, source_reference)
VALUES (1, 'Generic', 1.07, 1.02, 1, 1.03, 1.05, '2015 Vol. 8 edition of the Sheep Production Manual page 52');

CREATE TABLE "sheep_lambs_born_adjustment_table" 
	("id_sheeplambsbornadjustmentid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "adjustment_name" TEXT NOT NULL
	, "ewe_age_1yr" REAL NOT NULL
	, "ewe_age_2yr" REAL NOT NULL
	, "ewe_age_3yr" REAL NOT NULL
	, "ewe_age_4yr" REAL NOT NULL
	, "ewe_age_5yr" REAL NOT NULL
	, "ewe_age_6yr" REAL NOT NULL
	, "ewe_age_7yr" REAL NOT NULL
	, "ewe_age_8yr" REAL NOT NULL
	, "ewe_age_9yr_up" REAL NOT NULL
	, "source_reference" TEXT NOT NULL
	);

INSERT INTO sheep_lambs_born_adjustment_table (id_sheeplambsbornadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3yr, ewe_age_4yr, ewe_age_5yr, ewe_age_6yr, ewe_age_7yr, ewe_age_8yr, ewe_age_9yr_up, source_reference )
VALUES (1,'Generic',1.48,1.17,1.05,1.01,1,1,1.02,1.05,1.13,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_lambs_born_adjustment_table (id_sheeplambsbornadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3yr, ewe_age_4yr, ewe_age_5yr, ewe_age_6yr, ewe_age_7yr, ewe_age_8yr, ewe_age_9yr_up, source_reference )
VALUES (2,'Targhee',1.57,1.24,1.1,1.03,1,0.99,1.03,1.03,1.13,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_lambs_born_adjustment_table (id_sheeplambsbornadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3yr, ewe_age_4yr, ewe_age_5yr, ewe_age_6yr, ewe_age_7yr, ewe_age_8yr, ewe_age_9yr_up, source_reference )
VALUES (3,'Suffolk',1.34,1.08,1.01,1,1,1,1,1.03,1.12,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_lambs_born_adjustment_table (id_sheeplambsbornadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3yr, ewe_age_4yr, ewe_age_5yr, ewe_age_6yr, ewe_age_7yr, ewe_age_8yr, ewe_age_9yr_up, source_reference )
VALUES (4,'PolyPay',1.52,1.2,1.05,1,1,1.02,1.02,1.08,1.13,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
CREATE TABLE "sheep_weaning_adjustment_table" 
	("id_sheepweaningadjustmentid" INTEGER PRIMARY KEY
	, "adjustment_name" TEXT NOT NULL
	, "ewe_age_1yr" REAL NOT NULL
	, "ewe_age_2yr" REAL NOT NULL
	, "ewe_age_3_6yr" REAL NOT NULL
	, "ewe_age_over_6yr" REAL NOT NULL
	, "lamb_sex_ram" REAL NOT NULL
	, "lamb_sex_ewe" REAL NOT NULL
	, "lamb_sex_wether" REAL NOT NULL
	, "birth_and_rear_11" REAL NOT NULL
	, "birth_and_rear_12" REAL NOT NULL
	, "birth_and_rear_21" REAL NOT NULL
	, "birth_and_rear_22" REAL NOT NULL
	, "birth_and_rear_31" REAL NOT NULL
	, "birth_and_rear_32" REAL NOT NULL
	, "birth_and_rear_33" REAL NOT NULL
	, "source_reference" TEXT NOT NULL
	);
INSERT INTO sheep_weaning_adjustment_table(id_sheepweaningadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3_6yr, ewe_age_over_6yr, lamb_sex_ram, lamb_sex_ewe, lamb_sex_wether, birth_and_rear_11, birth_and_rear_12, birth_and_rear_21, birth_and_rear_22, birth_and_rear_31, birth_and_rear_32, birth_and_rear_33, source_reference ) 
VALUES(1,'Generic',1.14,1.08,1,1.05,0.91,1,0.97,1,1.17,1.11,1.21,1.19,1.29,1.36,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_weaning_adjustment_table(id_sheepweaningadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3_6yr, ewe_age_over_6yr, lamb_sex_ram, lamb_sex_ewe, lamb_sex_wether, birth_and_rear_11, birth_and_rear_12, birth_and_rear_21, birth_and_rear_22, birth_and_rear_31, birth_and_rear_32, birth_and_rear_33, source_reference ) 
VALUES(2,'Targhee',1.14,1.08,1,1.02,0.91,1,0.97,1,1.17,1.12,1.23,1.2,1.31,1.36,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_weaning_adjustment_table(id_sheepweaningadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3_6yr, ewe_age_over_6yr, lamb_sex_ram, lamb_sex_ewe, lamb_sex_wether, birth_and_rear_11, birth_and_rear_12, birth_and_rear_21, birth_and_rear_22, birth_and_rear_31, birth_and_rear_32, birth_and_rear_33, source_reference ) 
VALUES(3,'Suffolk',1.14,1.05,1,1.06,0.91,1,0.97,1,1.14,1.11,1.19,1.17,1.29,1.38,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
INSERT INTO sheep_weaning_adjustment_table(id_sheepweaningadjustmentid, adjustment_name, ewe_age_1yr, ewe_age_2yr, ewe_age_3_6yr, ewe_age_over_6yr, lamb_sex_ram, lamb_sex_ewe, lamb_sex_wether, birth_and_rear_11, birth_and_rear_12, birth_and_rear_21, birth_and_rear_22, birth_and_rear_31, birth_and_rear_32, birth_and_rear_33, source_reference ) 
VALUES(4,'Polypay',1,1,1,1.04,0.93,1,0.97,1,1.1,1.1,1.18,1.15,1.24,1.36,'2015 Vol. 8 edition of the Sheep Production Manual page 52');
CREATE TABLE "species_table" 
	("id_speciesid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "species_common_name" TEXT NOT NULL
	, "species_generic_name" TEXT NOT NULL
	, "species_scientific_family" TEXT NOT NULL
	, "species_scientific_sub_family" TEXT NOT NULL
	, "species_scientific_name" TEXT NOT NULL
	);
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (1,'Sheep','Ovine','Ovis aries','Bovidae','Caprinae');
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (2,'Goat','Caprine','Capra hircus','Bovidae','Caprinae');
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (3,'Cattle','Bovine','Bos taurus','Bovidae','Bovinae');
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (4,'Horse','Equine','Equus caballus','Equidae','');
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (5,'Donkey','Equine','Equus asinus','Equidae','');
INSERT INTO species_table(id_speciesid,species_common_name,species_generic_name,species_scientific_name,species_scientific_family,species_scientific_sub_family) VALUES (6,'Pig','Porcine','Sus scrofa','Suidae','Suinae');
CREATE TABLE "stored_embryo_table" 
	("id_storedembryoid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE 
	, "sire_id" INTEGER NOT NUll
	, "dam_id" INTEGER NOT NUll
	, "number_embryos_total" INTEGER NOT NUll
	, "goblet_identifier" TEXT NOT NUll
	, "date_collected" TEXT NOT NUll
	, "time_collected" TEXT NOT NUll
	, "date_female_estrus" TEXT NOT NUll
	, "id_embryofreezingmethodid" INTEGER NOT NUll
	, "id_embryogradeid" INTEGER NOT NUll
	, "id_embryostageid" INTEGER NOT NUll
	, "id_locationcollectedid" INTEGER NOT NUll
	, "id_vetcollectedid" INTEGER NOT NUll
	, "number_embryos_per_straw" INTEGER NOT NUll
	, "id_femalebreedingid" INTEGER NOT NUll
	, "id_animalbreedid" INTEGER NOT NUll
	);
CREATE TABLE "stored_semen_table" 
	("id_storedsemenid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NUll UNIQUE
	, "id_animalid" INTEGER NOT NUll
	, "number_straws" INTEGER NOT NUll
	, "straws_per_insemination" TEXT NOT NUll 
	, "id_semenextenderid" INTEGER NOT NUll
	, "post_thaw_motility" REA NOT NUll
	, "post_thaw_progressive_motility" REAL NOT NUll
	, "motile_sperm_per_insemination" INTEGER NOT NUll
	, "goblet_identifier" TEXT NOT NUll
	, "date_collected" TEXT NOT NUll
	, "time_collected" TEXT NOT NUll
	, "owner_id_contactsid" INTEGER NOT NUll
	, "location_id_contactsid" INTEGER NOT NUll
	, "id_animalbreedid" INTEGER NOT NUll
	);
CREATE TABLE "tag_color_table" 
	( "id_tagcolorid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "tag_color_name" TEXT NOT NULL
	, "tag_color_abbrev" TEXT NOT NULL
	, "tag_color_display_order" INTEGER NOT NULL
	);

INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (1,'Y','Yellow',2);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (2,'PR','Purple',9);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (3,'W','White',1);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (4,'MI','Mint',8);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (5,'O','Orange',3);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (6,'P','Pink',4);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (7,'BR','Brown',10);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (8,'R','Red',5);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (9,'G','Green',6);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (10,'B','Blue',7);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (11,'BK','Black',12);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (12,'GY','Grey',11);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (13,'M','Metal',13);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (14,'U','Unknown',14);
INSERT INTO tag_color_table(id_tagcolorid,tag_color_abbrev,tag_color_name,tag_color_display_order) VALUES (15,'NA','Not Applicable',15);

CREATE TABLE "temp_registration_cross_ref_table" 
	("id_tempcrossrefid" INTEGER PRIMARY KEY  NOT NULL 
	, "id_animalid" INTEGER NOT NULL
	, "animal_reg_num" TEXT NOT NULL
	, "sire_reg_num" TEXT NOT NULL
	, "dam_reg_num" TEXT NOT NULL
	);
CREATE TABLE "tissue_sample_container_type_table"
	( "id_tissuesamplecontainertypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "tissue_sample_container_name" TEXT NOT NULL
	, "tissue_sample_container_abbrev" TEXT NOT NULL
	, "tissue_sample_container_display_order" INTEGER NOT NULL
	);

INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (1,1,'Purple Top Tube','Purple Top');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (2,2,'Red Top Tube','Red Top');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (3,3,'AllFlex TSU','TSU');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (4,4,'Formalin Preservative','Formalin');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (5,5,'Sample Bag','Bag');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (6,6,'Trich Tube','Trich');
INSERT INTO tissue_sample_container_type_table(id_tissuesamplecontainertypeid,tissue_sample_container_display_order,tissue_sample_container_name,tissue_sample_container_abbrev) VALUES (7,7,'Plain Tube','Plain');

CREATE TABLE "tissue_sample_type_table"
	( "id_tissuesampletypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "tissue_sample_type_name" TEXT NOT NULL
	, "tissue_sample_type_abbrev" TEXT NOT NULL
	, "tissue_sample_type_display_order" INTEGER NOT NULL
	);
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (1,1,'Blood','Bl');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (2,2,'Ear Punch','Ear');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (3,3,'Hair','Hair');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (4,4,'Feces','Fec');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (5,5,'Milk','M');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (6,6,'Urine','Ur');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (7,7,'Lung','L');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (8,8,'Liver','Liv');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (9,9,'Lymph','Lym');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (10,10,'Intestine','Int');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (11,11,'Kidney','Kid');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (12,12,'Brain','Br');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (13,13,'Fetus','Fet');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (14,14,'Whole Animal','Whole Animal');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (15,15,'Preputial Scraping','Preputial');
INSERT INTO tissue_sample_type_table(id_tissuesampletypeid,tissue_sample_type_display_order,tissue_sample_type_name,tissue_sample_type_abbrev) VALUES (16,16,'Semen','Sem');

CREATE TABLE tissue_test_table
	( "id_tissuetestid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "tissue_test_name" TEXT NOT NULL
	, "tissue_test_abbrev" TEXT NOT NULL
	, "tissue_test_display_order" INTEGER NOT NULL
	);

INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (1,1,'Flock 54 DNA Analysis','Flock54');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (2,2,'Scrapie Codons','Scrapie');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (3,3,'Illumina OvineSNP50','OvineSNP50');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (4,4,'Axiom Ovine Genotyping Array','Axiom51SNP');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (5,5,'NSIP Genomics','NSIP DNA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (6,6,'Anaplasmosis ELISA','Anaplas');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (7,7,'Blue Tongue AGID','BT AGID');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (8,8,'Blue Tongue ELISA','BT ELISA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (9,9,'Bovine Leukosis ELISA','BL ELISA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (10,10,'Bovine Viral Diarrhea ELISA','BVD ELISA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (11,11,'Brucellosi sp.','Brucellosi');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (12,12,'B. abortis','B. abortis');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (13,13,'B. canis','B. canis');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (14,14,'B. melitensis','B. melitensis');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (15,15,'B. ovis','B. ovis');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (16,16,'B. suis','B. suis');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (17,17,'Johne''s Disease ELISA','Johne''s ELISA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (18,18,'Johne''s Disease PCR','Johne''s PCR');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (19,19,'Pseudorabies ELISA',"Pseudorabies");
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (20,20,'SRLV formerly CAE/OPP ELISA','SRLV ELISA');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (21,21,'Tritrichomonas foetus PCR Pooled','Trich Pooled');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (22,22,'Tritrichomonas foetus PCR','Trich');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (23,23,'Fecal Egg Count','FEC');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (24,24,'Fecal Egg Count McMasters','FEC M');
INSERT INTO tissue_test_table(id_tissuetestid,tissue_test_display_order,tissue_test_name,tissue_test_abbrev) VALUES (25,25,'Semen Analysis','Semen');
CREATE TABLE "transfer_reason_table" 
	("id_transferreasonid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "transfer_reason" TEXT NOT NULL
	, "id_contactsid" INTEGER NOT NULL
	, "transfer_reason_display_order" INTEGER NOT NULL 
	);

INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactsid) VALUES (1,'Sold Breeding',1,1);
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactsid) VALUES (2,'Sold Meat',2,1);
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactsid) VALUES (3,'Sold Unregistered',3,1);
INSERT INTO transfer_reason_table(id_transferreasonid,transfer_reason,transfer_reason_display_order,id_contactsid) VALUES (4,'Natural Addition',4,1);

CREATE TABLE "units_table" 
	("id_unitsid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "units_name" TEXT NOT NULL
	, "units_abbrev" TEXT NOT NULL
	, "id_unitstypeid" INTEGER NOT NULL
	, "units_display_order" INTEGER NOT NULL
	);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (1,'Decimal Pounds','lbs',1,1);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (2,'Kilograms','kg',1,2);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (3,'Inches','in',6,6);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (4,'Centimeters','cm',6,10);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (5,'Days','d',4,4);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (6,'Hours','h',4,5);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (7,'Micron','u',6,13);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (8,'US Dollars','$',3,5);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (9,'Acres','Ac',5,15);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (10,'Tons','t',1,3);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (11,'Hectares','ha',5,14);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (12,'milli-International Unit per milliliter','mIU/ml',7,4);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (13,'Square Inches','sq in',5,16);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (14,'Square Centimeters','sq cm',5,17);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (15,'Milliliter','ml',2,12);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (16,'UK Currency Pounds','L',3,6);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (17,'Feet','ft',6,11);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (18,'Eggs per gram','epg',7,18);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (19,'Forward Progressive Motility %','FPM',8,19);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (20,'Normal  Morphology %','Morph',8,20);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (21,'Years','y',4,1);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (22,'Months','m',4,2);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (23,'Weeks','w',4,3);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (24,'Seconds','s',4,6);
INSERT INTO units_table(id_unitsid,units_name,units_abbrev,id_unitstypeid,units_display_order) VALUES (25,'Decimal Value','Value',9,9);

CREATE TABLE "units_type_table" 
	("id_unitstypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "unit_type_name" TEXT NOT NULL
	, "units_type_display_order" INTEGER NOT NULL
	);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (1,'Weight',1);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (2,'Volume',2);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (3,'Currency',3);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (4,'Time',4);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (5,'Area',5);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (6,'Length',6);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (7,'Count',7);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (8,'Percent',8);
INSERT INTO units_type_table(id_unitstypeid,unit_type_name,units_type_display_order) VALUES (9,'Real Number',9);
CREATE TABLE "veterinarian_license_type_table" 
	("id_veterinarianlicensetypeid" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL UNIQUE
	, "vet_license_type" TEXT NOT NUll
	);
INSERT INTO veterinarian_license_type_table(vet_license_type) VALUES ('USDA LEVEL 1');
INSERT INTO veterinarian_license_type_table(vet_license_type) VALUES ('USDA LEVEL 2');
INSERT INTO veterinarian_license_type_table(vet_license_type) VALUES ('STATE');
```