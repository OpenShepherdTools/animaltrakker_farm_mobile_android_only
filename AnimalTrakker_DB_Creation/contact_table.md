---
publish: false
aliases: 
tags:
- 
---
## contact_table

```SQL
CREATE TABLE "contact_table" 
	("id_contactid" INTEGER PRIMARY KEY
	, "contact_last_name" TEXT NOT NULL
	, "contact_first_name" TEXT NOT NULL
	, "contact_middle_name" TEXT NOT NULL
	, "contact_title" INTEGER NOT NULL
	, "contact_company" TEXT NOT NULL
	);
```

#wip add the Insert statements to pre-fill the table with defaults This would be so much easier if the UUID was already implemented but I am not sure I should do it all at once.

```SQL
INSERT INTO contact_table
	(id_contactid
	, contact_last_name
	, contact_first_name
	, contact_middle_name
	, contact_title
	, contact_company)
	VALUES (1, "Unknown", "", "", "", "Unknown")
```