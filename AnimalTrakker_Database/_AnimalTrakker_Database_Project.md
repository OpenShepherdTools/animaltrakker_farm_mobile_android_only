- [ ] #task --
publish: false
aliases: [ ]
startdate:  2022-12-28
enddate:
tags:
- project
---
# AnimalTrakker Database

# Summary
All the items required to convert the current Grassroots data out and into LambTracker as a preliminary to getting it all into an AnimalTrakker database structure. 
1. Extract all data out of Grassroots. 
2. Verify all data and update based on recently acquired historical records. 
3. Import into a LambTracker database structure. 
4. Convert from a LambTracker database into an AnimalTrakker database. 
# Milestones

# Flock Book
- [x] #task Move some of Flock Book 5 animals into Flock Book 6 and 7 #Context/Grassroots ✅ 2022-12-16
- [ ] #task Reprint Flock Book 5 after edits I made from the sheep_table inserts or else edit the existing volume 5 document #Context/Grassroots 🔼
- [ ] #task Do a trial print of Flock book 6 #Context/Grassroots
- [ ] #task Do a trial print of Flock book 7 #Context/Grassroots
- [ ] #task Start trying to replicate flock book 3 as a PDF file  #Context/Grassroots 
- [ ] Publish Flock Book number 5 #Context/Grassroots 
- [ ] Publish Flock Book number 6 #Context/Grassroots 
# Misc Tasks
- [x] #task Create task items to handle conversion of the 12 remaining batches of records out of Grassroots into LambTracker following [[Workflow_for_LambTracker_database_update]] #Context/Obsidian ✅ 2022-12-29
- [x] #task Alert members that everything will be down for conversion #Context/Internet ✅ 2022-11-07
- [ ] #task Create a simple LambTracker DB using UUIDs for the primary keys and see whether it works with existing mobile code #Context/MiscMac 
- [ ] #task Create a simple AnimalTrakker DB using UUIDs for the primary keys and see whether it works with existing desktop code #Context/MiscMac 
- [ ] #task Find and fix all the gestational errors in the existing Grassroots database #Context/Grassroots 
	- paper with errors in paper action support file
- [x] #task Create a test Canvas file of the DB links for foreign keys #Context/Obsidian ✅ 2023-01-18 **Tested and it fails miserably**
- [ ] #task Update death dates of Val Fiddler's sheep #Context/Grassroots 
- [ ] #task Update death dates of Czack's sheep #Context/Grassroots
- [ ] #task Update death dates of Andriano's sheep #Context/Grassroots
- [ ] #task Update death dates of Irene's sheep #Context/Grassroots
- [ ] #task Add ERRATA and Corrected prefix of breeder for Dowkes Flock Book 5 for sheep_ids 9612 -009083, 9613 009084, 9614 009085 9615 009086 #Context/Grassroots 
 - [ ] #task Add ERRATA and corrected birthdates for 5909 Delilah, all the WKW sheep and  all the Kenny Rogers SGS sheep #Context/Grassroots 
 - [ ] #task Get Mitch the DigitalOcean login info so he can deploy the Flask app on a new droplet #Context/Internet 
 - [x] #task Verify Triple R Bastion and Triple R Brynn breeder by dates of dam transfer. ✅ 2023-01-26
# Create Update for sheep_table for Batch 10
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [x] #task Insert Death Date from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-30
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 10 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 10 #Context/Grassroots ✅ 2022-12-29
- [x] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 10 #Context/Grassroots ✅ 2022-12-29
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 10 #Context/Grassroots
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 10 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 11
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [x] #task Insert Death Date from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-30
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 11 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 11 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 11 #Context/Grassroots 
- [x] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 11 #Context/Grassroots ✅ 2022-12-29
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 11 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 12
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [x] #task Insert Death Date from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-30
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 12 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 12 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 12 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 12 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 12 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 13
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [x] #task Insert Death Date from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-30
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 13 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 13 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 13 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 13 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 13 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 14
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [x] #task Insert Death Date from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-30
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 14 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 14 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 14 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 14 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 14 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 15
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [ ] #task Insert Death Date from 2021-02-24_animals_full for batch 15 #Context/Grassroots 
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 15 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 15 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 15 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 15 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 15 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 16
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [ ] #task Insert Death Date from 2021-02-24_animals_full for batch 16 #Context/Grassroots 
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 16 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 16 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 16 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 16 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 16 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 17
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-29
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [ ] #task Insert Death Date from 2021-02-24_animals_full for batch 17 #Context/Grassroots 
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 17 #Context/Grassroots 
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 17 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 17 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 17 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 17 #Context/Grassroots ✅ 2022-12-29
# Create Update for sheep_table for Batch 18
- [x] #task Insert Birth Date from 2021-02-24_animals_full for batch 18 #Context/Grassroots
	- For missing Birth Dates use info from the animal's progeny and the dams progeny to calculate a year of birth
- [ ] #task Insert Death Date from 2021-02-24_animals_full for batch 18 #Context/Grassroots
	- For missing death date on status DEAD sheep we use either 15 or 20 years as the maximum age. 15 for ones that are shown dead but no date of death recorded and 20 for all new administrative deaths, For culled look at the last offspring and put the death date as administrative on the next January 1 in the year after the last offspring was born. Administrative Death dates are in format YYYY-01-01
- [ ] #task Fill in the Death Reason from the notes or the actual reason for batch 18 #Context/Grassroots
	- If the reason has other notes like type of predator or an auction or sale name or an injury or disease add a note for that sheep in the update_sheep_note_table
- [x] #task Insert id_flockprefixid from 2021-02-24_animals_full for batch 18 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert id_breederid from 2021-02-24_animals_full for batch 18 #Context/Grassroots ✅ 2022-12-30
- [x] #task Insert the sex from 2021-02-24_animals_full for batch 18 #Context/Grassroots ✅ 2022-12-29
- [x] #task Insert the birth_type from the litter_siz column from 2021-02-24_animals_full for batch 18 #Context/Grassroots ✅ 2022-12-29
- [x] #task Make all animals with a birth_type of 1 have a rear type of 1 for batch 18 #Context/Grassroots ✅ 2022-12-29
- [ ] #task Show the dam in 2021-02-24_animals_full and mark all animals with same birth date and same dam as 2 or 3 as appropriate for batch 18 #Context/Grassroots 
- [ ] #task For the remaining missing rear types look up the dam in Grassroots and verify by looking for additional stillborn or birth notified lambs on the same date for batch 18 #Context/Grassroots 
- [x] #task Fill in the inbreeding from 2021-02-24_animals_full for batch 18 #Context/Grassroots ✅ 2022-12-29

# Create Update for the id_info_table for batch xx (need to start with Batch 9)
- [ ] Copy the sheep_id column and insert it in the sheep_id column for batch xx #Context/Grassroots 
- [ ] Copy the date_of_bi column and insert it in the tag_date_on column for batch xx #Context/Grassroots 
- [ ] Use the next 2 blank columns as working storage for batch xx #Context/Grassroots 
- [ ] Copy the tag_no column and insert it into the rightmost added column for batch xx #Context/Grassroots 
- [ ] Make the next empty row after the last record Red background so you can tell where the 2 batches of tags start for batch xx #Context/Grassroots 
- [ ] Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row for batch xx #Context/Grassroots 
- [ ] Copy the data in the date_of_bi column (not the whole column this time) and insert it in the tag_date_on column after the red row for batch xx #Context/Grassroots 
- [ ] Copy the data in the tattoo column and insert it into the rightmost added column for batch xx #Context/Grassroots 
- [ ] Delete any rows that have nothing in the tag_number field in both groups as they won’t have a tag record for that tag type for batch xx #Context/Grassroots 
- [ ] Delete any rows in the first batch above the red line that have only a scrapie flock ID but no other data. (example  WI598 only rather than WI598/82/R/O) for batch xx #Context/Grassroots 
- [ ] Insert the tag_type data for batch xx
	- The first batch is all Federal or Electronic. The second batch is all Farm. Tags that start CA_502573441/R/Y  or just a 502  or 500 number are Canadian Federal tags and will need to have the 124_ and padded with zeros as necessary to make them 15 digit numbers with a single underscore character between the country prefix and the rest of the number #Context/Grassroots 
- [ ] Sort just the top batch above the red line by the column that has the data from the 2021-02-24_animals_full.ods spreadsheet for batch xx  #Context/Grassroots 
- [ ] Cross reference the scrapie flock numbers with the beginning of the federal tag part using the 2022-02-08_scrapie_flock_table.ods spreadsheet. The flock_id number in the update spreadsheet is the id_scrapieflockid that corresponds to the federal flock id portion of the tag. (ex CO43 is flock id 7 for batch xx) #Context/Grassroots 
- [ ] Fill the top batch with a 1 in the official_id field for batch xx #Context/Grassroots 
- [ ] Create the actual tag numbers by using formulas on the data from the original source and the blank column as the result. It may take some fiddling to get them all to work.  for batch xx  #Context/Grassroots 
	- To get just the EID tag number into a working column by pulling off the first 16 characters using =LEFT(M5,16)  I build the formula in one cell and the M5 is the cell with the full tag number. Copy the formula into all cells that follow that pattern. Then I paste the results of that formula column into the number by using paste special and then the drop down unformatted text. (the one at the top won't work)
	- You can also add the _ that goes between the 840 or 124 in EID that are missing it with  a combination of CONCATENATE and MID functions. This 840003215684628/L/W using this =CONCATENATE(MID(M161,1,3),"\_",(MID(M161,4,12))) becomes this 840_003215684628
	- You can do the same thing to get the ear and the tag color fields with some fiddling. If the tag number field is this WI598/98/R/O then the formula =MID(M19,10,1)  gets you the R. Copy the formula for all fields with the same pattern 
- [ ] copy the results of that column into the tag_location field for batch xx #Context/Grassroots 
- [ ] Replace the L and R with 2 and 1 respectively within that selection only for batch xx #Context/Grassroots 
- [ ] Any with no location data fill with a 6 for batch xx #Context/Grassroots 
- [ ] Similar functions can extract out many of the color codes that you can fill quickly replace once you have the color abbreviation in a field for batch xx  #Context/Grassroots 
- [ ] Then go and do the bottom batch in much the same manner but they are all farm tags and are often more varied in how they got entered for batch xx  #Context/Grassroots 
- [ ] When all the tag numbers are entered then delete the red row that separates the batches. Select the entire table and sort on sheep_id for batch xx #Context/Grassroots 
- [ ] Then you can go back to the source 2021-02-24_animals_full.ods spreadsheet and verify each sheep in sequence for batch xx #Context/Grassroots 
	- It helps to hide the columns you don't need.  
- [ ] If you find any tags in the description field this is when I add them in by inserting a row and doing it manually for batch xx #Context/Grassroots 
	- Usually there are so few that's the fastest way to do it.  
- [ ] **I'll do this when I import the files as it may change if we have to replace any tags on our sheep in the meantime.** Fill in the id_infoid from the current database so as not to conflict with existing data.  #Context/Grassroots 


Starting with Batch 11 the BN sheep are in a separate sheet completely. 
# Create Update for the sheep_registration_table  for Batch 9
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-02
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-02
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-02
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 9 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 10 
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 10 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 11
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch for batch 11 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 12 
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 12 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 13
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch xx #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch xx #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 13 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 14
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 14 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 15
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch xx #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 15 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 16
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 16 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 17 
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 03 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 17 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
# Create Update for the sheep_registration_table  for Batch 18
- [x] #task Copy the sheep_id column and insert it in the sheep_id column for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Highlight the next empty row red to distinguish between birth notify batch and the register batch for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the sheep_id column (not the whole column this time) and insert it in the sheep_id column after the red row. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the birth_noti column and insert it in the registration_date column. This is the date sheep were Birth Notified. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the registered column (not the whole column this time) and insert it in the registration_date column after the red row. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Copy the data in the reg_no field and insert it in the registration_number column in the second batch. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the id_flock_bookid by copying the vol-no column and then doing a data text to columns. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
	- This will convert flock books 1-5 into numbers. 
- [x] #task Find and replace 6 with  50 because that is flock book number 0006 id_flock_bookid for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Go down the first batch and delete any rows that do not have a date in the registration_date column. for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
	- That will eliminate the sheep that were not birth notified before registration.
- [x] #task Fill all the registration_contact fields with 25 for the ABWMSA Registry in both batches for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 1 for Birth Notify for the first batch. for batch xx #Context/Grassroots ⏫ ✅ 2023-01-03
- [x] #task Fill in the registration type of 2 for Registered or for Chocolate or White or UK as appropriate for the second batch  for batch 18 #Context/Grassroots ⏫ ✅ 2023-01-03
	- Fill in the id_sheep_registrationtypeid by cross referencing the sheep_registration_type_table to get the correct id_sheep_registrationtypeid to enter in as the id_sheep_registrationtypeid in the sheep_registration_table. 
- 
# Create the update for the sheep_registration_table for the birth notified sheep who were later registered
- [x] #task Cross reference all birth notified animals that eventually got registered in all batches with the list of old BN numbers and update the list to add their BN registrations. #Context/Grassroots ✅ 2023-01-26
- [x] #task Create .CSV to insert all the registration and birth_notification updates for the sheep_registration_table. #Context/Grassroots ✅ 2023-01-267
- [x] #task Run the insert code to do the update for the sheep_registration_table #Context/Grassroots ✅ 2023-01-26
- [x] #task Pull out of the sheep_registration_table all animals with final registration numbers of 009037 to 010480 and change their id_flock_book_id to be 50 for Flock Book 6. Must include their birth notification records too. #Context/Grassroots ✅ 2023-01-26
- [x] #task Pull out of the sheep_registration_table all animals with final registration numbers of 010481 to 011353 and change their id_flock_book_id to be 51 for Flock Book 7. Must include their birth notification records too. #Context/Grassroots ✅ 2023-01-26



# Corrections
- [ ] #task Fix BN numbers on Chocolate Welsh sheep once I decide on how to handle the BN in AnimalTrakker
- [ ] 