---
publish: false
aliases: 
tags:
- 
---
## flock_book_table
```SQL
CREATE TABLE "flock_book_table" 
	("id_flockbookid" INTEGER PRIMARY KEY
	, "registry_id_contactid" INTEGER NOT NULL
	, "flock_book_volume_name" TEXT NOT NULL
	, "flock_book_publication_date" TEXT NOT NULL
	, "flock_book_volume_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (registry_id_contactid) REFERENCES contact_table (id_contactid)
	);
```