---

publish: false
kanban-plugin: basic

---

## Ideas

- [ ] **Create Set Report Defaults Screen**<br>May not need this for a while yet. Write tkinter code for report defaults screen
- [ ] **Publish FAQ**<br>investigate Obsidian Publish for FAQ, Website and download areas


## Issues

- [ ] **BUG-EID Tag format** <br>The .CSV files can't have special characters in the number. Use Python strings to remove the \__
- [ ] **.CSV Report**<br> All testing done this date by owner<br>sorted by lab they go to
- [ ] **Dates**<br>Date on report is the date animal is sampled. Date should be in the .CSV filename
- [ ] **Add/Edit Contacts**<br>Write add/edit contacts code-Mitch Doing
- [ ] **Contact Searches**<br>Write searching contacts code
- [ ] **PDF report**<br>Fillable PDF based on selected lab or a preference in Desktop App by Owner
- [ ] **Animal Search**<br>Write searching animals code
- [ ] **Add/Edit Animals**<br>Write add/edit animals code
- [ ] **Animal Transfers**<br>Write animal transfer code<br>Issues with premise ID and location being handled properly
- [ ] **Create Lab Submission File(s)**<br>Write code to create proper lab submission header sheets for testing for each lab. Save them all to a user designated folder.
- [ ] **Report Defaults**<br>Write code to set and edit the defaults for the various reports
- [ ] **Animal Reports?**<br>What about a list of all Recheck or Unsatisfactory test animals? Option to set alerts so they pop up in the mobile app?
- [ ] **Set/Update Display Order**<br>Implement Ken's idea on setting the display order for dropdowns.
- [ ] **Print Defaults**<br>Print list of  Default table field names
- [ ] **Try Git Pull**<br>Try a pull request with several commits and see if I can squash them to make the history cleaner.
- [ ] **State and Federal Premise IDs**<br>Figure out how to handle the 2 kinds of premise ids
- [ ] **Contacts Full Address**<br>Add City, state and zip to fields to display on Contacts search screen
- [ ] **PDF Fill In**<br>Fill in PDF forms by using the name of the fields
- [ ] **Treeview get Selected**<br>Get selected rows in treeview and pass to a new screen Will be used for both animals and people searches
- [ ] **Expand addresses** <br>to include city, state and zip code fields in search screen
- [ ] **Treeview Sort**<br>Investigate how to sort treeview rows based on a click on a column header.


## In Process

- [ ] **Bug-Duplicate Records in .csv**<br>Query on desktop to create .CSV reports not getting the most recent owner so get duplicated records if more than 1 ownership record in database.
- [ ] **Create Linux Distribution**<br>Document steps to create the executable distributions for Linux operating systems. Ken has it on his Linux system just need to get it from Asgard/Common
- [ ] **Bug-Contact Search**<br>If the contact has 2 emails the next column is the second email. Probably a query issue. Consider adding primary email vs secondary?
- [ ] **Code for Search Contacts**<br>Write the code for the Search Contacts screen including the set up to edit contacts list and print .CSV file of contact data
- [ ] **Create Lab Submission Screen**<br>Write tkinter code for lab submission screen. Add all labs, all tests and all owners as in the spinners.<br><br>Code for UI done, need to implement getting the data.
- [ ] **Create Mac Distribution**<br>Write the code to create the executable distributions for Mac operating systems
- [ ] **Relative vs Absolute Path names**<br>Investigate relative vs absolute paths as issues with the module names and my PyInstaller problem on Mac
- [ ] **Create .CSV File Screen**<br>Write tkinter code for .CSV file creation screen. Currently missing the report options.
- [ ] **Bobby Tables**<br> Make sure my queries are in try/catch loops and use proper formatting to avoid SQL Injection
- [ ] **Animal Search**<br>Write query for animal search
- [ ] **Logos in Executable**<br>Figure out why PyInstaller doesn't embed the logo files in the executable and try to fix it.


## Done

- [ ] **Create Windows Distribution**<br>Document steps to create the executable distributions for Windows operating systems<br>PyInstaller is now working, needs working assets folder see other issues being worked on.
- [ ] **Create Downloads on web site**<br>Create the location and a way to download the Mac, Linux and Windows executables.<br>Added a place on Google Drive for .zip files
- [ ] **Choose Database**<br> Write code to handle choosing and loading a database going both to and from the tablet computer. Done using standard file xfer stuff provided byGoogle
- [ ] **OS Module**<br>Create code that sets the theme based on what OS is in use and also handle the Babel.Numbers issue on Windows
- [ ] **Lab Submission Screen Text**<br>Change the text to reflect breeding soundness not just bulls
- [ ] **CSV Screen Text**<br>Change the text to reflect breeding soundness not just bulls
- [ ] **Multiple Labs?**<br>Do we need to handle multiple labs on a single day's collections? Yes based on what test is done.
- [ ] **BUG-Breed dropdown**<br>Animal Search Breed Display and Animal Add/Edit breed display incorrect. Showing the primary key not the breed names.
- [ ] **Bug-animal_id in .CSV file**<br>remove the animal_id number from .CSV query once debugging is done and it's not needed.
- [ ] **General Defaults**<br>Write code to set and edit the defaults for the general operations
- [ ] **Create Set General Defaults Screen**<br>Write tkinter code for general defaults screen
- [ ] **Vet or Lab checkbox**<br>Add tkinter code for either a laboratory or a veterinarian in the Add/Edit contacts screen
- [ ] **Bug-Sale Order in .CSV file**<br>Need to remove the sale order tag from the.CSV query
- [ ] **Python programming**<br>Ask Python tutor re what he gets per hour for tutoring<br>Consider creating some specs for pieces he can write that he can do a firm fixed price bid on.
- [ ] **Bug-Sale Order in .CSV file**<br>Need to remove the sale order tag from the.CSV query
- [ ] **Create .CSV File(s)**<br>Write code to create .CSV file of bull testing by date or within a range
- [ ] **Updated Official Forms**<br>Get versions of the forms that have named fields so I can update automatically
- [ ] **Add field names into PDF forms**<br>mail updated forms to Dr. Love so the lab can correct them
- [ ] **Tuple or Dict for the Defaults**<br>Implemented a dictionary. Use either a tuple or a dictionary for storing the defaults in the config file so it's always available to all pieces.
- [ ] **Edit DB Table Creates**<br>Eliminate all defaults of NULL and replace with defaults of '' so as to avoid the issue with NULLs in the DB causing query problems later.
- [ ] **App Top Screen**<br>Write tkinter code for Top screen
- [ ] **Code for App Top Screen**<br>Implement show child screens
- [ ] **Choose Database Screen**<br>Write tkinter code for choose database screen
- [ ] **Contact not Owner in Screens**<br>Edit screen designs to say contact not owners or members applies to AT Registry and AT mobile apps as well
- [ ] **Add/Edit Contact Screen**<br>Write tkinter code for contact adds and edits screen
- [ ] **Contact Search Screen**<br>Write tkinter code for contact search screen
- [ ] **Animal Search Screen**<br>Write tkinter code for animal search screen
- [ ] **Animal Add/Edit Screen**<br>Write tkinter code for animal add/edit screen
- [ ] **Animal Transfer Screen**<br>Write tkinter code for animal transfer screen


## Won't Do





%% kanban:settings
```
{"kanban-plugin":"basic"}
```
%%