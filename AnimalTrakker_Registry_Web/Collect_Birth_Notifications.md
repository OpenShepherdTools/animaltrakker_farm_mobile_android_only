---
publish: false
---
# Collect Birth Notifications 
These are based on ewes owned by breeder at time of birth and sired by rams also owned by the breeder. 
	1. Can use other sires but must be flagged for special approval so registrar can verify there is a proper stud service agreement in place. i.e. Leased rams
	2. Birth Notify names are temporary and may not be the final name for the animal. 
# Procedure
1. Log in and select births from main screen
2. Present the user with a search box for the mothers or an option to see a list of them all
3. Present user with a list of females alive and owned by them
4. User selects the mother
5. Present user with a list of rams owned by them with an option to search among all rams
	1. If the ram is not owned by them then there needs to be a flag to verify the sire for the registrar.
6. User selects the father
	1. Once a ram is selected at the father then for the subsequent births the same ram is automatically filled in but there must be a step to verify that the ram is correct before continuing to get the lamb information. Some sort of quick click so the user doesn't have to search among all rams for every birth. 
7. Get the birth date - Use some sort of calendar picker
8. Get number of lambs born - Note should indicate that ALL lambs from that birthing whether dead or alive must be reported. This is used to calculate the birth type field in the database. 
9. Then for each lamb collect the following information
	1. registration type
		1. Can be either alive or stillborn
		2. If stillborn we don't need as much information only the sex is required. 
	2. sex 
		1. unknown is only allowed for stillborn lambs
	3. name
		1. Names for stillborn lambs are created using the following pattern YYYY-full name of dam-Stillborn-birth number
		2. If the name is a duplicate of any name the breeder has used before let them know but go ahead and allow the duplicate
		3. Names always have the Breeder Flock Prefix prepended.
			1. The breeder flock prefix is the owner of the mother at the time she was mated. Calculate the owner by looking back in the ownership history and use a range of from 141 to 159 days prior to birth for when the ewe was bred. 
	4. Alive lambs require at least one ID. This is the data collected for each ID. Multiple IDs can be added as long as there is only 1 official id which can be either a Federal tag or an official EID tag or a NUES tag or a Bangs tag
		1. ID type - from the ID types menu
			1. If the tag is a Federal tag then prefix the number with the person's scrapie flock ID.
			2. If the tag is an EID tag then ask if it is an official EID tag. 
				1. If yes the prefix the number with the country code for the location where that person resides
				2. If no then ask for the full 15 digits of the tag in the number section
		2. tag number - is actually a text field as it can include characters
			1. If the tag is an official EID the rest of the number must be a total of 12 digits only no spaces allowed
			2. If the tag is an EID but not an official one then require all 15 digits of the tag number
			3. all official tags must be unique across the entire database
			4. Farm tag numbers can be duplicated but the user  should be notified if they have a duplicate tag number among any of their current alive sheep. 
		3. Color of tag for the male side from the allowed colors only
		4. Color of tag for the female side from the allowed colors only
		5. location
			1. Electronic, Farm, Federal, Trich, NUES and Bangs can go in ears only. 
			2. Tattoos can co in ears or tail web.
			3. Paint brands can go on the side, right or left flank
			4. Freeze brands can go on the left or right neck or left or right flank
			5. split and notch only on ear locations
		6. Use a button or something to add the animal and all the data to the list of things to be sent to the registrar. 
		7. Loop until all the lambs from this mother are entered
	5. Then ask if there are more mothers
	6. Loop until the answer is no.
	7. Before going back to the main menu present the user with a list and allow editing of any given animal individually.
	8. To edit pre-fill the selections with the data on that animal and allow edits and changes.
10. When done return to the main menu
11. All the data are added to the file that the registrar will download for review before entry into the real database.