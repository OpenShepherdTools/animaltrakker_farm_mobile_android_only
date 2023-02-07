## contact_veterinarian_table
```SQL
CREATE TABLE "contact_veterinarian_table" 
	("id_contactveterinarianid" INTEGER PRIMARY KEY
	, "id_contactid" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_veterinarian_table(id_contactveterinarianid, id_contactid, created, modified) VALUES (1,2, '', '');
INSERT INTO contact_veterinarian_table(id_contactveterinarianid, id_contactid, created, modified) VALUES (2,8, '', '');
INSERT INTO contact_veterinarian_table(id_contactveterinarianid, id_contactid, created, modified) VALUES (3,17, '', '');

```