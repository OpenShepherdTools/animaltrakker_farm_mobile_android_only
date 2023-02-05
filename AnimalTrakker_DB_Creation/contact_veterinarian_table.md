## contact_veterinarian_table
```SQL
CREATE TABLE "contact_veterinarian_table" 
	("id_contactveterinarianid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```