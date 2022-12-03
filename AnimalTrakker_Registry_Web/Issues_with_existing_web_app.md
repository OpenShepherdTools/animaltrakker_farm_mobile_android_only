---
publish: false
---
There are the following major issues that the AnimalTrakker Web app must solve

# Grassroots Issues to Solve- These are current problems with the online system
1.	Users enter in all the data on all the lambs and get a final review but if you say you have to change something you have to re-enter it all in from the beginning. We should allow edits of individual animals in a group.
2.	Does not collect tag type, location and color accurately
	1. Must be from a defined set of approved colors, locations and types
	2. EID Tags must have the country code (840 for US 124 for Canada) followed by an \_ then the remaining 12 digits. No other characters allowed. Should set the country code based on country of the member. EID Tags cannot be duplicated anywhere. They MUST be unique.
	3. Federal tags must get the proper scrapie flock ID form the user contact info and then the number. The combination of flock ID and number cannot be duplicated anywhere. They MUST be unique.
3. Does not track the history of tags put on an animal.
	1. So when changing a tag require the date the tag was removed (or noticed as gone) and the reason from the possible set of reasons. 
5. Pull Farm and Flock prefix from Database and maintain capitalization
6. Allow member to request changes to address, phone and email but not farm name or prefix (related is desktop needs to handle the changes easily)
7. Gestational errors need to be caught at data input for births or registrations not wait until later. This means verifying that there are no other lambs born within the time. 
8. Cannot handle entering lambs born days apart (across a date boundary) or later when you find out a ewe really had twins.
9. Date issues between US, Canadian and how to get the dates from the user accurately. 
10. The name of a sheep at Birth Notification is also the name at Registration. This is wrong. Need to be able to change the name when doing the registration.
11. Must suggest a different name if there is a duplicated name but allow duplicates. 
12. Must require the birth type and get all lambs even stillborn
13. Tag Requirements for birth type incorrect
	1. No tags required for stillborn
	2. 1 tag required for births
	3. Federal tag required for registrations or transfers
14. Breeding issues-System should allow a dead ram as sire if the service type is AI or the ram was alive for natural service the typical gestation period before the birth date of the animal. Don't automatically flag dead rams as issues if they could have bred the ewes. 
15. Must require a date of death and a death reason
16. Must require a date of sale or transfer and a transfer reason
17. Have a log off button on the main screen also implement a timeout so that you are logged off after some defined period of time.
18. Must have a clear go back to top or home button
19. Allow users to change the password but send it to the registrar as well
20. Require a membership if they are out of date but allow log-ons for a specified (by the registrar) time after the membership is past due to get people to update. Do not accept any transactions until they have purchased the membership. 
21. Log on should not require the leading zeros but allow them for username 
22. Search for animals owned or bred or for sale by member number, member name or partial name or member prefix.
23. Search for males with semen available for AI  
24. Sorting a returned list of members should sort based on the last name not on the first name.
25. Search for members or animals by region or groups of regions.
26. Search for animals alive or dead by year of birth or multiple years of birth. 
27. Integrate with MailChimp for ease of sending out newsletters. 
28. Email notification to Registrar when there are things to download
29. Registrar log-in should have clear list of what's there to download
30. Web site must handle varying screen sizes and allow scrolling right to left if fixed size items are smaller than the user screen size.
31. On-Screen help should be a pop-up not force the action buttons to the bottom
32. Animal search should allow searching dead animals as well as current ones

# Grassroots Features to Include
1. Check mating plans is useful but should show kinship as well
2. Link to Paypal for payment of all fees
3. Support either open or closed system (i.e. public access of breeders and sheep data)
	1. Ideally would allow open for those members who want it and closed for others.
	2. Support for GDPR rules on data sharing and collection
		1. https://www.itgovernance.eu/blog/en/summary-of-the-gdprs-10-key-requirements
4. Support for different fees based on age of the animal being registered
5. Showing number of animals added or changed
6. Showing number of members added or changed
7. Verification of updates properly entered into the registry DB before closing or losing the update files
