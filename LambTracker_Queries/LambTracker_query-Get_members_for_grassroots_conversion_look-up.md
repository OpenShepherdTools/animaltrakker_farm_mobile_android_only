---
publish: false
---

```SQL
-- Gets whole list of members with due dates hard coded for the ABWMSA registry and either on hold or active status

SELECT 
	contacts_table.id_contactsid
	, contacts_table.contact_first_name
	, contacts_table.contact_last_name
	, contacts_table.contact_company

	, owner_registration_table.membership_number
	
FROM contacts_table
	
INNER JOIN owner_registration_table 
	ON contacts_table.id_contactsid = owner_registration_table.owner_contactid 
LEFT JOIN registry_membership_status_table 
	ON registry_membership_status_table.id_membershipstatusid = owner_registration_table.membership_status
LEFT JOIN registry_membership_type_table 
	ON registry_membership_type_table.id_registrymembershiptypeid = owner_registration_table.membership_type
LEFT JOIN scrapie_flock_table 
	ON scrapie_flock_table.id_contactsid = contacts_table.id_contactsid

WHERE 
--	This is coded so that On Hold and Active members are included 
--	On Hold is status 1 and Active is status 2 for the ABWMSA
	(owner_registration_table.membership_status = 1 OR owner_registration_table.membership_status = 2 OR owner_registration_table.membership_status = 3)

--	uncomment to get all resigned members
--	owner_registration_table.membership_status = 3

--	Uncomment if you want to select from specific membership types
--	Otherwise all membership types are included
--	1 = Full,  2 = Associate, 3 = Youth, 4 = Life and 5 = Overseas 
--	AND owner_registration_table.membership_type = 1

--	ABWMSA is contact ID 25 can change to be any other registry if required
	AND owner_registration_table.registry_contactid = '25'

--	Uncomment if you want to restrict to specific year
--	AND owner_registration_table.dues_paid_until LIKE "2020%"

ORDER BY 
	contacts_table.contact_last_name
--	owner_registration_table.dues_paid_until
--	, registry_membership_status_table.membership_status
--	, contacts_table.contact_last_name
```
