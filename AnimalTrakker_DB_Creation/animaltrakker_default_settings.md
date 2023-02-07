---
publish: false
aliases: 
tags:
- wip
---
Need all the foreign key definitions added
## animaltrakker_default_settings
```SQL
--	Most of these are pointers into the referenced table
--  All the color fields are pointers into the tag_color_table
--	All the location fields are pointers into the id_location_table
--  All the contact fields are pointers into the contact_table
CREATE TABLE "animaltrakker_default_settings_table" 
	("id_animaltrakkerdefaultsettingsid" INTEGER PRIMARY KEY
	, "owner_id_contactid" INTEGER NOT NULL
	, "owner_id_premiseid" INTEGER NOT NULL
	, "breeder_id_contactid" INTEGER NOT NULL
	, "vet_id_contactid" INTEGER NOT NULL
	, "lab_id_contactid" INTEGER NOT NULL
	, "id_registry_id_contactid" INTEGER NOT NULL
	, "id_contactstateid" INTEGER NOT NULL
	, "id_contactcountyid" INTEGER NOT NULL
	, "id_flockprefixid" INTEGER NOT NULL	
	, "id_speciesid" INTEGER NOT NULL
	, "id_breedid" TEXT NOT NULL 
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
	, "bangs_tag_color_male" INTEGER NOT NULL
	, "bangs_tag_color_female" INTEGER NOT NULL
	, "bangs_tag_location" INTEGER NOT NULL 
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
	, "id_deathreasonid" INTEGER NOT NULL
	, "id_transferreasonid" INTEGER NOT NULL
	, "user_system_serial_number" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (owner_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (owner_id_premiseid) REFERENCES premise_table (id_premiseid)
	, FOREIGN KEY (breeder_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (vet_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (lab_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_registry_id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_contactstateid) REFERENCES contact_state_table (id_contactstateid)
	, FOREIGN KEY (id_contactcountyid) REFERENCES contact_county_table (id_contactcountyid)
	, FOREIGN KEY (id_flockprefixid) REFERENCES flock_prefix_table(id_flockprefixid)
	, FOREIGN KEY (id_speciesid) REFERENCES species_table (id_speciesid)
	, FOREIGN KEY (id_breedid) REFERENCES breed_table (id_breedid)
	, FOREIGN KEY (id_sexid) REFERENCES sex_table (id_sexid)
	, FOREIGN KEY (id_idtypeid) REFERENCES id_type_table (id_idtypeid)
	, FOREIGN KEY (eid_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (eid_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (eid_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (farm_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (farm_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (farm_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (fed_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (fed_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (fed_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (nues_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (nues_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (nues_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (trich_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (trich_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (trich_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (bangs_tag_color_male) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (bangs_tag_color_female) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (bangs_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (paint_tag_color) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (paint_tag_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (id_idremovereasonid) REFERENCES id_remove_reason_table (id_idremovereasonid)
	, FOREIGN KEY (tattoo_color) REFERENCES id_color_table (id_idcolorid)
	, FOREIGN KEY (tattoo_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (freeze_brand_location) REFERENCES id_location_table (id_idlocationid)
	, FOREIGN KEY (id_tissuesampletypeid) REFERENCES tissue_sample_type_table (id_tissuesampletypeid)
	, FOREIGN KEY (id_tissuetestid) REFERENCES tissue_test_table (id_tissuetestid)
	, FOREIGN KEY (id_tissuesamplecontainertypeid) REFERENCES tissue_sample_container_type_table (id_tissuesamplecontainertypeid)
	, FOREIGN KEY (weight_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (birth_type) REFERENCES birth_type_table (id_birthtypeid)
	, FOREIGN KEY (birth_weight_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (rear_type) REFERENCES birth_type_table (id_birthtypeid)
	, FOREIGN KEY (sale_price_id_unitsid) REFERENCES units_table (id_unitsid)
	, FOREIGN KEY (id_deathreasonid) REFERENCES death_reason_table (id_deathreasonid)
	, FOREIGN KEY (id_transferreasonid) REFERENCES transfer_reason_table (id_transferreasonid)
	);
```