# AnimalTrakker Web App
#AOF/LambTracker_AnimalTrakker
James Czack is willing to work on this. 
update 2021-He had to focus on his farm COVID destroyed his market so no time to do other stuff. Still not able to work on it in 2022

## General Notes
Web app is used to collect the data for input to the registry but it does not change the existing database. 

The Registrar must approve of all changes and modifications before adding them to the local official copy of the database.

This will require automatic conversion from SQLite to the web hosted version unless the web system works in SQLite all the time.

The format of the download file is TBD but should probably be .CSV or plain text. We could consider markdown or .XML to separate sections and types of entries if needed. 

# Minimum Needed to Convert from Grassroots
All entries should first verify that the person has paid dues and if not should require that update membership is one task that will be done.
## Members able to do the following tasks
1. Collect Birth Notifications based on ewes owned by breeder at time of birth and sired by rams also owned by the breeder. 
	1. Can use other sires but must be flagged for special approval so registrar can verify there is a proper stud service agreement in place. i.e. Leased rams
	2. Births require a date of birth and at least 1 tag. 
	3. Show an Alert if the sheep name is a duplicate of that name for that breeder but system should allow duplicates. 
	4. Birth Notify names are temporary and may not be the final name for the animal. 
3. Collect Registrations - See above for same issues as Birth Notify 
	1. Federal tag is a requirement for registrations.
	2. Allow a name change at registration but again alert for duplicates but allow them. 
4. Collect Deaths
	1. Require the death date
	2. Require the death reason (from the approved death reasons only)
	3. Allow for additional notes (ex. type of predator, disease or type of injury)
1. Collect Transfers to an existing member. 
	1. Select a list of sheep to transfer.
	2. Then select the new owner from a list of current members.
	3. Require a date of transfer for all transfers. 
	4. If the transfer is for a Birth Notified but not Registered sheep we need to alert the owner and suggest that they finish the registration at the same time. Or else we need to decide not allow it and only transfer registered sheep.
2. Collect Transfers to a new member and flag so I can add the member properly.
	1. Select the sheep to be transferred. 
	2. Collect the name and address information for the new owner. 
		1. Use the tables to be sure we get the state, province etc in the proper format
		2. Require physical address and mailing address
		3. Require  basic info (name, address, phone)
		4. Allow adding emails and web sites
	3. Require a date of transfer for all transfers. 
	4. Allow entering in a prefix for a new owner but verify it is unique
		1. Allow all caps prefixes and also prefixes with camel case. examples: ELF and StoryBrook
3. Mark Animals for Sale or at Stud
4. Change their own contact information including addresses, emails, phone numbers etc.
5. Collect tag data for all Birth Notifications and Registrations
	1. Births must have a single tag of either type.
	2. Federal tag numbers required for Registrations
		1. either official EID tags or official Federal Scrapie tags with the proper Flock ID 
		2. Pre-fill flock ID for Federal scrapie tags based on the breeder of not using EID tags
		3. System should not allow any duplicate federal tags. 
	3. Tag color and location selected from a list of approved choices. 
	4. Farm tag numbers can be duplicated but system should notify of the duplicate number. 
	5. Require the Date tag put on.  
6. Tag Updates
	1. Require tag type, number, color and location as above for births.
	2. Require date tag was removed
	3. Require reason tag was removed
7. Display flock data
	1. List of males and females owned by a person. 
8. Search for sheep by owner, breeder, state or region
9. Allow purchase of memberships, flock books and other items that may be available. (send off to Paypal for payments)
10. Send package of transaction fees off to Paypal for payments of fees based on what the registry requires.
	1. Count registrations and add the fees
	2. Count transfers and add the fees
	3. Add any additional item fees including membership renewals and flock book purchases
11. Create .CSV or other files of animal and member updates and sales transactions for download by the registrar.
	1. Files should indicate the flock or member that those transactions relate to.
12. Alert the registrar via email that there is new data to download and incorporate into the database.

## Registrar able to do the following tasks
1. Download all animal and member update files.
2. Process those files by reviewing transactions and be able to edit, approve or deny each one before inclusion into the official AnimalTrakker Registry database.
3. Upload the newly updated database to web site
	1. Convert to another DB system if necessary for the web app
