---

publish: false
kanban-plugin: basic

---

## Ideas

- [ ] **LambTracker to AnimalTrakker Conversion**<br>Start planning for a program to convert the LambTracker DB structure into the AnimalTrakker database structure. Needed by 30 November 2022. <br>Canadian import delays meant this is at least 2 month behind.
- [ ] **Consider changes to breed_table**<br>Consider changing the breed abbreviations to be 3 character ones that match the SheepGenomes table of breeds. Need to verify it will still work with USDA and Canadian official systems. See [[SheepGenomesDB_SheepBreedCodes.xlsx]] file for the codes. It also has different breeds than the US and Canadian systems. Missing a lot of ours and adding some we don't have.
- [ ] **Flock Book Query**<br>Design Query for printing flock books that show the ERRATA along with the original flock book volume number.
- [ ] **County Presets**<br> Add all Utah Counties
- [ ] **County Presets**<br> Add all Wyoming Counties
- [ ] **County Presets**<br> Add all California Counties
- [ ] **County Presets**<br> Add all Washington Counties
- [ ] **County Presets**<br> Add all Vermont Counties
- [ ] **County Presets**<br> Add all Michigan Counties
- [ ] **County Presets**<br> Add all Pennsylvania Counties
- [ ] **Bug-Death Reasons et al**<br>Need to have a series of death reasons for a generic or not tied to a registry contact. There are more tables like that that may need a generic version of the data.
- [ ] **Stillborn Query**<br>Design Query for getting all Stillborn Lambs Registration Info and adjust names in old database as required to meet new rules. See [[_Kanban_AnimalTrakker_Registry]] and [[_Kanban_AnimalTrakker_Web_App]]
- [ ] **Combine DBs**<br>Start planning how to combine 2 or more AnimalTrakker databases into one with all the foreign key links.
- [ ] **Split DBs**<br>Start planning how to split an AnimalTrakker database into 2 or more importable sets.
- [ ] **Test Database**<br>Create a good test database with all sorts of animals and data to test programs on.


## In Process

- [ ] **UUID as Primary Key?**<br>Investigate Conflict-free Replicated Data Type UUIDs as the primary keys for all tables to make every row in every table unique. Looking at type 4 UUIDs.
- [ ] **Foreign Keys**<br>Document all the foreign key constraints I have by adding foreign key clauses in all table creation statements. 
- [ ] **FEC by Species**<br>Add the FEC by parasite species as test types
- [ ] **Refactor Animals**<br>Refactor the animal_table. The animal name needs to be a field that is tracked. For example different registries may have different names for the same animal. Other animal table changes include sex to handle castrations and spays with dates of each. Alerts and management group because those things change frequently over time.
- [ ] **Color as Genetic Characteristic**<br>Consider whether to make changes to the genetic characteristic tables to have color be one of the choices along with scrapie codons.
- [ ] **Created and Modified Dates**<br>Add a created and last modified date time to all tables using  _YYYY-MM-DD HH:MM:SS_ as the text field to store each date
- [ ] **Company as table?**<br>Decide whether to split out the company as a different set of tables. Must handle labs and veterinarians well if I do. 


## Done

- [ ] **Horns as Genetic Characteristic**<br>Make changes to the genetic characteristic tables to have horns be one of the choices along with scrapie codons.
- [ ] **Refactor Contacts**<br>Refactor contact tables to handle N phone numbers, emails, websites and not restrict how many one person is allowed. We also need to look at multiple physical and mailing addresses.
- [ ] **Multiple Premises**<br>Decide how to handle multiple premises to a single contact. People can have many premises. Also what if there is no premise ID available for historical locations/owners?
- [ ] **Codon 112**<br>Add a table for scrapie codon 112 which codes for either methionine (M) or threonine (T).
- [ ] **Test/Form/Lab Cross Ref Table**<br>Create a new table that handles the cross reference of a test with the PDF file for the form for that test for each lab that can or does perform that test.**Done in ver 5 of the DB lab_test_external_submission_form_table**
- [ ] **GIT for DB Creation**<br>Split my Rev 3 and Rev 4 database creation code into separate files and figure out how to get it under GIT control within Obsidian
- [ ] **Predefined Contacts**<br>Update version 3 and 4 creation statements to include the predefined contact info
- [ ] **Birth Types**<br>Add more birth and rear types to cover pig litter sizes in the predefined table.
- [ ] **Tissue Tests**<br>Add FEC as a possible test. Consider adding all the specific tests from my LambTracker evaluations.
- [ ] **BUG-Sheep Breed Display Order**<br>Correct Florida Cracker Sheep to be display Order 59 and Coopworth Sheep to be display order 60.
- [ ] **BUG-Beefalo Abbreviation**<br>Fix Beefalo abbreviation in Breeds table to be BE not be
- [ ] **Create Counties table**<br>Add a table for counties by state.
- [ ] **County Presets**<br> Add all Colorado Counties
- [ ] **Create Breed table**<br>Add all Livestock Conservancy Breeds and most common breeds for all species as a standard table. See approved abbreviations and breed in iPhone pix starting on 27 October 2021
- [ ] **Create Defaults Table**<br>Define the fields that we need to have defaults for and write the table creation code.


## Won't Do

- [ ] **EAR Model**<br>Start learning about the entity, attribute and relationship model for the refactoring of the database structure. Consider a dictionary of traits as an example.**Not at this time**




%% kanban:settings
```
{"kanban-plugin":"basic"}
```
%%