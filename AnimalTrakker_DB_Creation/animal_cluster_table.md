## animal_cluster_table
```SQL
--	Clusters are bloodlines and can be calculated or defined
CREATE TABLE "animal_cluster_table" (
	"id_animalclusterid" INTEGER PRIMARY KEY
	, "id_animalid" INTEGER NOT NULL 
	, "cluster_date" TEXT NOT NULL
	, "id_clusternameid" INTEGER  NOT NULL 
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_animalid) REFERENCES animal_table(id_animalid)
	, FOREIGN KEY(id_clusternameid) REFERENCES cluster_name_table(id_clusternameid)
	);
```