## flock_book_table
```SQL
CREATE TABLE "flock_book_table" 
	("id_flockbookid" INTEGER PRIMARY KEY
	, "id_registry_id_contactsid" INTEGER NOT NULL
	, "flock_book_volume_name" TEXT NOT NULL
	, "flock_book_publication_date" TEXT NOT NULL
	, "flock_book_volume_display_order" INTEGER NOT NULL
	);
```