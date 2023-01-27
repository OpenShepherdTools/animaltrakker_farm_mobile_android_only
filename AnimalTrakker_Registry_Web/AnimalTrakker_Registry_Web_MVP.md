3# AnimalTrakker Web App
#AOF/LambTracker_AnimalTrakker

## General Notes
Web app is used to collect the data for input to the registry but it does not change the existing database. 

The Registrar must approve of all changes and modifications before adding them to the local official copy of the database.

This will require automatic conversion from SQLite to the web hosted version unless the web system works in SQLite all the time.

The format of the download file is TBD but should probably be .CSV or plain text. We could consider markdown or .XML to separate sections and types of entries if needed. 
# Minimum Needed to Convert from Grassroots
All entries should first verify that the person has paid dues and is a current member and if not should require that purchase membership is one task that will be done.

Many of these will add things to a Paypal shopping cart. If there is anything in the cart the user must be prompted to pay before they can leave? or somehow get them to complete transactions. Current system often leaves stuff hanging and it's impossible to clean up later. 
## Members able to do the following tasks
1. [[Collect_Birth_Notifications]]
2. [[Collect_Registrations]] 
3. [[Collect_Deaths]]
4. [[Collect_Transfers]]
5. [[Collect_ID_Updates]]
6. [[Purchase_other_items]] on hold for now
7. [[Checkout_and_Pay]] on hold for now 
8. [[Mark_animals_for_sale_or_stud]]
9. [[Change_Contact_Information]] 
10. [[Display_Flock_Data]] 
11. [[Search_for_Animals]]
12. [[Search_for_Members]]

If any of the activities resulted in data that the registrar needs to approve them the system should automatically send an email to the registrar saying there are items to process. 

## Registrar able to do the following tasks
1. Download all update files or the one large update file depending on how the files are created.
2. Process those files by reviewing transactions and be able to edit, approve or deny each one before inclusion into the official AnimalTrakker Registry database using the AnimalTrakker Desktop system
3. Upload the newly updated database to web site
	1. Automatically Convert to another DB system if the web app does not use SQLite.
