## animal_id_info_table
```SQL
CREATE TABLE "animal_id_info_table" 
	("id_animalidinfoid" INTEGER PRIMARY KEY 
	, "id_animalid" INTEGER NOT NULL 
	, "id_idtypeid" INTEGER NOT NULL
	, "id_male_id_idcolorid" INTEGER NOT NULL
	, "id_female_id_idcolorid" INTEGER NOT NULL
	, "id_idlocationid" INTEGER NOT NULL
	, "tag_date_on" TEXT NOT NULL
	, "tag_time_on" TEXT NOT NULL
	, "tag_date_off" TEXT NOT NULL
	, "tag_time_off" TEXT NOT NULL
	, "tag_number" TEXT NOT NULL
	, "id_scrapieflockid" INTEGER NOT NULL
	, "official_id" INTEGER NOT NULL -- Boolean 1 = TRUE indicates ID is an official ID
	, "id_idremovereasonid" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_idtypeid) REFERENCES id_type_table(id_idtypeid)
	, FOREIGN KEY (id_male_id_idcolorid) REFERENCES id_color_table(id_idcolorid)
	, FOREIGN KEY (id_female_id_idcolorid) REFERENCES id_color_table(id_idcolorid)
	, FOREIGN KEY (id_idlocationid) REFERENCES id_location_table(id_idlocationid)
	, FOREIGN KEY (id_scrapieflockid) REFERENCES scrapie_flock_table(id_scrapieflockid)
	, FOREIGN KEY (id_idremovereasonid) REFERENCES id_remove_reason_table(id_idremovereasonid)
	);
```