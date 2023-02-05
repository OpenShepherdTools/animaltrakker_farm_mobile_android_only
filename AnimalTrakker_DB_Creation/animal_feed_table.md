## animal_feed_table
```SQL
CREATE TABLE "animal_feed_table" 
	("id_animalfeedid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "id_feedingredientid" INTEGER NOT NULL 
	, "start_date_feed" TEXT NOT NULL 
	, "end_date_feed" TEXT NOT NULL
	, "feed_serving_size" REAL NOT NULL
	, "feed_serving_size_id_unitsid" INTEGER NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY (id_feedingredientid) REFERENCES feed_ingredient_table(id_feedingredientid)
	, FOREIGN KEY (feed_serving_size_id_unitsid) REFERENCES units_table(id_unitsid)
	);
```