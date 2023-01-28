## owner_registration_table
```SQL
CREATE TABLE "owner_registration_table" 
	("id_ownerregistrationid" INTEGER PRIMARY KEY
	, "id_contactsid" INTEGER NOT NULL 
	, "membership_number" TEXT NOT NULL
	, "id_registry_id_contactsid" INTEGER NOT NULL 
	, "date_joined" TEXT NOT NULL
	, "dues_paid_until" TEXT NOT NULL
	, "date_resigned" TEXT NOT NULL
	, "online_password" TEXT NOT NULL
	, "id_membershipregionid" INTEGER NOT NULL
	, "id_flockprefixid" INTEGER NOT NULL
	, "id_registrymembershipstatusid" INTEGER NOT NULL
	, "id_registrymembershiptypeid" INTEGER NOT NULL
	, "board_member" INTEGER NOT NULL
	, "last_census" TEXT NOT NULL
	);
```