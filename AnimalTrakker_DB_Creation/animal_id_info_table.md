## animal_id_info_table
```SQL
CREATE TABLE "animal_id_info_table" 
	("id_animalidinfoid" INTEGER PRIMARY KEY 
	, "id_animalid" INTEGER NOT NULL 
	, "id_tagtypeid" INTEGER NOT NULL
	, "id_male_id_tagcolorid" INTEGER NOT NULL
	, "id_female_id_tagcolorid" INTEGER NOT NULL
	, "id_taglocationid" INTEGER NOT NULL
	, "tag_date_on" TEXT NOT NULL
	, "tag_time_on" TEXT NOT NULL
	, "tag_date_off" TEXT NOT NULL
	, "tag_time_off" TEXT NOT NULL
	, "tag_number" TEXT NOT NULL
	, "id_flockid" INTEGER NOT NULL
	, "official_id" INTEGER NOT NULL
	, "id_removetagreasonid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	);
```