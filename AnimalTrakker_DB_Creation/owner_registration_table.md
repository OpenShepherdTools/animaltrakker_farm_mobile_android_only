---
publish: false
aliases: 
tags:
- 
---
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
	, "id_registrymembershipregionid" INTEGER NOT NULL
	, "id_flockprefixid" INTEGER NOT NULL
	, "id_registrymembershipstatusid" INTEGER NOT NULL
	, "id_registrymembershiptypeid" INTEGER NOT NULL
	, "board_member" INTEGER NOT NULL --BOOLEAN TRUE = 1 for members of hthe Board of Directors of this registry
	, "last_census" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactsid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_registry_id_contactsid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_registrymembershipregionid) REFERENCES registry_membership_region_table (id_registrymembershipregionid)
	, FOREIGN KEY (id_flockprefixid) REFERENCES flock_prefix_table (id_flockprefixid)
	, FOREIGN KEY (id_registrymembershipstatusid) REFERENCES registry_membership_status_table (id_registrymembershipstatusid)
	, FOREIGN KEY (id_registrymembershiptypeid) REFERENCES registry_membership_type_table (id_registrymembershiptypeid)
	);
```