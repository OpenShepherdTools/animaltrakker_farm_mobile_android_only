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
	, "vet_license_type" TEXT NOT NUll
	);
```
	
Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO contact_veterinarian_license_type_table(vet_license_type) VALUES ('USDA LEVEL 1');
INSERT INTO contact_veterinarian_license_type_table(vet_license_type) VALUES ('USDA LEVEL 2');
INSERT INTO contact_veterinarian_license_type_table(vet_license_type) VALUES ('STATE');
```