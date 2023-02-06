---

publish: false
kanban-plugin: basic

---

## Ideas

- [ ] **Range Lambing**<br>Consider how to handle lots of lambs and tagging in big flocks. Want dam and number live lambs born and then also number of lambs coming back off the mountain. Make it a video game? Ewe in a pen and add or subtract lambs?Pictures not words. Boy lamb, girl lamb dead lamb? Too many languages
- [ ] **Range Deaths**<br> scan the tag of the dead sheep, pictures of the defined predator, take a picture of the sheep and track the location and the date and time for reporting for compensation.
- [ ] **Meat data Activity**<br>Look at developing a simple activity to collect the meat data from each carcass (cut, weight and any grading) and attach as a final evaluation for each animal
- [ ] **Wool data Activity**<br>Look at developing a simple activity to collect the wool data from each fleece. Scan the Bar code of the label and then enter in the info from my paper sheets as an evaluation for each sheep.
- [ ] **EBVs over time**<br>Write query to see an animals EBVs over time with accuracy at each data point
- [ ] **Spinner Text Size**<br>Individual Animal management needs the larger text size on spinners.
- [ ] **Tag number Search**<br>Search for partial tag numbers
- [ ] **Multiple Labs?**<br>select a lab for each type of test esp. allow multiple tests on an animal in a general testing screen?
- [ ] **Multiple Tests?**<br> consider adding multiple tests at the same time for individual animal management. Or some sort of add a test button.
- [ ] **Test Results?**<br>Define the result of a standard test as appropriate and then only update for any differences? Asked for by some veterinarians.
- [ ] **Use Libraries**<br>Move all the EID code and service handlers into a library so there is only one place to edit it rather than having it all in every single activity
- [ ] **Last Test Lookup**<br>Show the last test results as an option?
- [ ] **Print w/o EID?**<br>Can we print a label and bar code w/o an EID tag? Maybe use NUES tag as official?
- [ ] **Owner Lookup**<br>Consider implementing a partial look-up based on owner last name on the fly.
- [ ] **Last EBV**<br>Add EBV Display in animal lookup
- [ ] **Add Alerts in Mgmt**<br>Way to add an alert to an animal in individual animal management
- [ ] **Stillborns Unique Name**<br>Handle giving stillborns a unique name by adding a number to the existing year_dam_stillborn structure
- [ ] **Toe Trimming**<br>Terri Lamer wants to know how often she has to trim toes on rams. Labor savings would be huge to select against toe trims.
- [ ] **Wool Evaluations**<br>Investigate using the Baa Code scanner on the wool bag labels to bring up my wool evaluation screen and info.
- [ ] **Baa Code Vaccines?**<br>Investigate using the Baa Code scanner on vaccine bottles to get the lot numbers and other info


## Issues

- [ ] **Multiple Devices**<br>Need to really think how to handle multiple devices and  how to combine and separate databases based on various queries. Scenario is Geri and her multiple ranches breeding soundness tests but it extends to 1 ranch with multiple devices like at Joe Sperry's place. Probably can't sync between devices but will need something later.


## Ken In Process



## Oogie In Process

- [ ] **variable screens**<br> need to handle variable space and accommodate smaller i.e. phone screen sizes. also need to handle a up to a maximum of the size space.
- [ ] #task **Electron App**<br>Investigate Electron as a framework for the farm mobile app. #Context/Internet
- [ ] **Shearing Activity**<br> Start new Farm app with Shearing Activity using lates rev 5 AnimalTrakker db schema

## Done

- [ ] **Ken-Duplicate EID Code**<br>Can the duplicated code in each activity be moved into a library with a single place to edit/update it? **Answer not easily**
- [ ] **downloadable .apk**<br>Create downloadable .apk files and test how to install from file. Update the published documentation for how to do this.


## Won't Do





%% kanban:settings
```
{"kanban-plugin":"basic"}
```
%%