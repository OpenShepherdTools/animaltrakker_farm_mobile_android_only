---
publish: false
aliases: 
tags:
- 
---
## contact_veterinarian_license_type_table
```SQL
CREATE TABLE "contact_veterinarian_license_type_table" 
	("id_contactveterinarianlicensetypeid" INTEGER PRIMARY KEY
	, "vet_license_type" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```
	
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_veterinarian_license_type_table(id_contactveterinarianlicensetypeid, vet_license_type, created, modified) VALUES (1, 'USDA LEVEL 1', '', '');
INSERT INTO contact_veterinarian_license_type_table(id_contactveterinarianlicensetypeid, vet_license_type, created, modified) VALUES (2, 'USDA LEVEL 2', '', '');
INSERT INTO contact_veterinarian_license_type_table(id_contactveterinarianlicensetypeid, vet_license_type, created, modified) VALUES (3, 'STATE', '', '');

```