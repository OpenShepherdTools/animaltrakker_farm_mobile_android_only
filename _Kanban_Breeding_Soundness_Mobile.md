---

publish: false
kanban-plugin: basic

---

## Ken In Process



## Ideas and Issues

- [ ] **Scrub for Bull**<br>Scrub entire system for Bull and make it according to species or generic male animal.
- [ ] **Premise ID Issues**<br>No way to add multiple Premise ID's to a contact. Premise ID's not properly attached to animal location records.
- [ ] **Multiple BS Scoring Schemes**<br>Need to add way to set which of the various breeding soundness scores we are using, generic vs Geri's 4 level score. 
- [ ] **Show Previous Results**<br> Geri and others want to see at least the scrotal and body condition score from the previous test with a date done. Not sure how to do this within the space available on the screen.
- [ ] **Age Descriptions**<br>In addition to year and month descriptions there needs to be a Lamb and an Aged option for ages. Not sure how to handle this given how I use Birth Date in all my queries and in the database. Have asked federal vets for guidance as they also require birthdates. 
- [ ] **Multiple Defaults**<br>Implement multiple defaults so there can be a different one for each species. This will require changes to where I fill the defaults and the ability to choose a set on the mobile app. Maybe expand to handle multiple people not just by species? 
- [ ] **Clear Button on BSE Screen**<br>Need to have some sort of clear out totally button on the breeding soundness screen. Issue is how I use data on the screen when updating and adding tags
- [ ] **Trich Tag size limit**<br>Need to enforce only 5 digits for a trich tag
- [ ] **Use tag defaults**<br>Set the update tag spinners from defaults. Use them for tag color, location and type. Depends on an onItemSelected for a tag type change
- [ ] **Fix typos**<br>Need some sort of way to fix typos for at least a brief time period, maybe 30 minutes to a couple of hours.
- [ ] **Create a troubleshooting document**<br>For not printing labels:Printer paired with tablet, Checking bluetooth turned on, That printer selected in label setting (off main page in AT), setting permissions for AT to allow access to storage if you hit the print button and get the screen then AT is working to create the file and print should then go to printer and print it.(only with autoprint turned off)  Before the screen it's AT code after it's the start menu code and then the printer
- [ ] [[Animal_Owner_Issues]]<br>How handle owner change on a previously tested animal?
- [ ] **Implement Breed Percentage Table**<br>Add a breed percentage table for breeds that use percentages to make custom crosses. In DB but not in code yet.
- [ ] **Backup DB**<br>Document procedure to restore from backed up copy of DB on SD card
- [ ] **Bobby Tables**<br>Clean up all SQL queries to sanitize against SQL injection
- [ ] **Manage Database**<br>Consider using color for the task buttons
- [ ] **Required Fields?**<br>Identify the required fields in Breeding Soundness
- [ ] **Update DB become Save?**<br>Should we change the Update Database buttons to say Save in all places?
- [ ] **Save on Scan EID?**<br>Could we include the save to database structure as part of the Scan EID button to prevent inadvertent data loss?
- [ ] **Test pet chips**<br>Get some of each variety of pet chip and test them for possible Alpaca version


## Oogie In Process

- [ ] **Set type of Evaluation**<br> Add in the Set Defaults to pick form the 2 types of evluations, standard or Geri's 4 type version. Will then update the last evaluation table with the new info. 
- [ ] **Bug-Trich Autoincrement General**<br>Don't autoincrement trich tag numbers unless the setting is set to true
- [ ]  **Bug-Trich Autoincrement via Update**Adding a trich tag via update tags does not auto increment
- [ ] **Scan and Print**<br>Change Trich tag label to be more generic or based on user settings for first, second and third tag
- [ ] **multi_species**<br>Update to handle multiple species breeding soundness


## Done

- [ ] **Bug-Tag Colors wrong in Add Bull**<br>Not setting colors properly from defaults in AddBull. Is using the display order for the color not the actual key.
- [ ] **Bug-Breeds incorrect if switch species**<br>Fix the breed dropdown to handle the multiple species testing we are doing now.
- [ ] **Main Screen Logo**<br>Change Bull Test to be Breeding Soundness in both logo and button.
- [ ] **Breed Dropdown**<br>Change breed drop down tin Bull Breeding Soundness to be by species from the defaults
- [ ] **Breed table defaults**<br>Need to set breeds as a defined table and add them all in including all the common sheep breeds and all Livestock Conservancy breeds.
- [ ] **Bug-Crash on Update Database with empty Bull**<br>Fix issue where trying to update the database with an empty bull crashed AT **Can't duplicate**
- [ ] **Change order of tag type, color, location and number**<br>Consider changing the order of the fields in update tags to be tag type, location, color and then number and change them as soon as you fill out the type based on defaults
- [ ] **Add Bull Add Fixed Fields for Trich and Farm Tags**<br> Consider adding fixed field names with the defaults for adding tags in the add bull section so it can all be done at once.
- [ ] **Auto-Increment tag Nos**<br> Option to automatically increment the next trich tag number by 1 once autoinc preference is set. Decide whether to store in settings or in DB. Either set up Add tag to increment from last new tag
- [ ] **Fix Add Tag keyboard**<br>Currently it hides the add Tag button so there are extra steps to actually add a tag
- [ ] **Bug-predefined_note 1**<br>All notes are getting a predefined note id of 1 in addition to the regular note. Fixed in 0.1.7
- [ ] **Bug-null tag_off date**<br>Had some tags with a null as text in tag_date-off from the bulls with edited tags.
- [ ] **Bug-remove_reason 0**<br>Get a remove_reason of 0 for all trich tags entered
- [ ] **Bug-official_id 0**<br>Get an official ID of zero for all Trich tags entered and for all 840 tags entered
- [ ] **Bug-flock_id 0**<br>Get a flock ID of zero for all Trich tags entered
- [ ] **Ken-Battery Life Reader**<br>Need to decide how to handle this issue. Solution is use the batter pack to run the reader.
- [ ] **Ken-Create Google Play Distribution**<br>Create the distribution of the executable and get it on Google Playstore
- [ ] **Bug-db**<br>load a db add a bull update db go back to db mgmt load the same db now reports an additional bull consistent error it’s somehow updating the on card db Update-Seems to be an artifact of Android system 9
- [ ] **Bug-Crash on BU DB if no DB** <br>Will crash when try to backup database w/o a DB installed.
- [ ] **BUG-Crash on Add Owner**<br>can't add an owner in the add ranch screen
- [ ] **Bags and Pens**<br>Get bags and pens on order. Deliver 3/15-3/17
- [ ] **Ken-sensorPortrait Mode**<br>Fix screen display to allow for PortraitSensor mode to handle the tablets with buttons on top and bottom
- [ ] **Ken-Help me Upgrade Android Studio**<br>Help me get my system up to the latest version.
- [ ] **Implement a vet license table**<br>Separate out the licenses to handle multiple licenses per vet.
- [ ] [[Set_Defaults]]<br>Need to decide how and what defaults to set
- [ ] **BUG-Age Wrong** <br>Using DOB calcs does not properly calculate year/months of age for the spinners
- [ ] **Ken-Scan EID in Add tag**<br>Add all the scan EID services in Add Tag to replace broken EIDs or add one to replace a NUES tag
- [ ] **Ken-Bug-Scan and Print** <br>Should clear out the EID if you hit back at the label without printing, Force a new re-scan
- [ ] **Bug-Can't Add DB initially**<br>First time try to create DB it crashes works every time after that. 2/22 update-seems to work ok on new tablets
- [ ] **POG Bull Test Demo Alerts**<br>Add alerts for recheck bulls and the rest of the data from the Pot of Gold Bull Testing. Consider adding for trich positive bulls.
- [ ] **Ken-Battery Life Printer**<br>Printer can recharge from battery pack.
- [ ] **Implement a lab table and a vet table**<br>Separate out labs and vets to make data entry easier in tissue sampling.
- [ ] **Update Ownership and Location tables**<br>Need to do proper updates to ownership and location tables when adding a bull or if the data are changed in a soundness exam.
- [ ] **Breed auto-populate**<br>Save the breed for next bull but allow changes on the fly and update the bull info
- [ ] **Multiple Labs**<br>Set a lab spinner to get the lab for trich tubes.
- [ ] **Edit Bull**<br>Need to edit breed and birth date if have better info
- [ ] **Ken-Autoprint working**<br>Get Autoprint working with new printers
- [ ] **Scan and Print Spinner**<br>make farm tag label a spinner default to farm tag so we can add NUES tags if required.
- [ ] **Bug-Times Wrong**<br>All the evaluation times re incorrect. Lots have the same time when they were clearly at different times.
- [ ] **Add Owner Country**<br>Update Add Owner to properly set country based on selected state or province
- [ ] **Implement Remove Tag**<br>add remove tag button to Update tags
- [ ] **Separate Add Animal**<br>Make a separate activity for adding a bull to solve the bug with multiple alerts.
- [ ] **Add Composite as breed**
- [ ] **Add more than 3 tags**<br>Allow adding more than 3 tags or id's to a bull
- [ ] **Add notes**<br>Add a place to type in some notes for the bull
- [ ] **CM in Scrotal Display**<br>Add centimeters in the label for scrotal circumference
- [ ] **Default Yes take Tissue Sample**<br>Change the default to be checked for the take tissue sample checkbox
- [ ] **Implement Update Database**<br>get the update database button to properly handle all inputs for a bull breeding soundness test.
- [ ] **Bug-Require data can't display multiple alerts**<br>Issue is potentially duplicated partial Bull records if fail partway through the add Bull section. Consider doing an update instead of insert?
- [ ] **Fix print in Breeding Soundness**<br>Figure out why Print Label doesn’t work from Breeding Soundness code
- [ ] **Data Transfers**<br>Need to figure out how we move data on and off the mobile device easily
- [ ] **Bug-UpdateTags**<br>re-enable the remove tag button after finish
- [ ] **Bug-Display Order ignored**<br>affects all spinners
- [ ] **Bug-look up EID w/ Name**<br> Selection is look up by EID but you've entered in a name or farm tag and a new bull record is created. Might be fixed with the new separate Add Animal activity
- [ ] **Clean up the Manage db**<br>screen making the buttons larger
- [ ] **Bug-Load Database Crash**<br>Trying to Load Database from storage crashes with a corrupted DB message but DB looks good upon inspection.
- [ ] **Owner Changes Chute Side**<br>If owner changes assume location changes to match. Must edit both owner and location history tables
- [ ] **Bug-Update Breeds**<br> add sheep breeds and other tables with prefilled items verify code still works
- [ ] **Remove Reason**<br>Add tag remove reasons spinner in update tags section
- [ ] **Default Lab**<br>Add on Breeding Soundness Screen a spinner for default lab. Consider moving radio buttons to one line? or after container exp. date
- [ ] **BUG-No trait name links**<br>Breeding Soundness did not put in the correct trait names into the animal_evaluation_table. Actually NONE were entered at all!
- [ ] **Edit DB Table Creates**<br>Eliminate all defaults of NULL and replace with defaults of '' so as to avoid the issue with NULLs in the DB causing query problems later.
- [ ] **Trich Tag Colors on Label**<br>need them printed on the label
- [ ] **Add a Premise Table**<br>Go back to a premise table that links to the contacts table with state and federal premise IDs


## Won't Do

- [ ] **POG Add Data**<br>Add the rest of the data in for the PoG bulls. Esp add in the BVD testing with an ear notch tissue sample.**Not needed now**
- [ ] **POG Bull Test Tattoo**<br>Add the tattoo into the ID's for the bulls**Not needed now**
- [ ] **Ear Tag Number Pad**<br>Start with a number pad when entering in an ear tag but allow characters in update tags screen. **not possible in Android**
- [ ] **Print w/o EID?**<br>Can we print a label and bar code w/o an EID tag? Maybe use NUES tag as official? **only in full AnimalTrakker**
- [ ] **Last Test Lookup**<br>Show the last test results as an option? **only in full AnimalTrakker**
- [ ] **NUES tags are Official tags**<br>Can it go on the label as the bar code tag? Yes but decided not to in Bull Test. **only in full AnimalTrakker**




%% kanban:settings
```
{"kanban-plugin":"basic"}
```
%%