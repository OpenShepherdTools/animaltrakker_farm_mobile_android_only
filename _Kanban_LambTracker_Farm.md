---

publish: false
kanban-plugin: basic

---

## Issues



## In Process

- [ ] **Add Color in Lambing**<br> Add what color in lambing screen
- [ ] **Bug-Ram Breeding Records**<br>Creating a new male breeding record pulls in all the rams we bred not just the ones we own to choose from.
- [ ] **Bug-Show Pedigree**<br>show Pedigree code does not properly clear out empty pedigree places so shows an incorrect pedigree on the next animal searched for.
- [ ] **Bug-Sell Animal**<br>Doesn't save the info on buyer or seller for multiple animals. Can't do a change of ownership and location separately.
- [ ] **Bug-Animal Management Button colors** <br>in Animal Management Individual Management if you look up by Farm or by Name it does not show the button colors and status correctly. All are gray but active.
- [ ] **Bug-Evaluations**<br>adding weights does not put empty in the number sheep ranked and sheep rank fields. They are filled with NULL.
- [ ] **Bug-Wean Box**<br>Should stay checked like the vaccine and wormer boxes in Individual Sheep management
- [ ] **Bug-Manage DB Buttons**<br>Clean up the Manage database screen making the buttons larger and using color for the tasks


## Done

- [ ] **Bug-Ewe breeding error**<br>2022-01 Didn't get Asa Tie or Carra Sue as ewes we want to breed. Both are black, both had proper location and ownership records.
- [ ] **Birth Sex Radio Buttons**<br>Update Add Offspring screen to handle multiple species and proper sex names
- [ ] **Bug-Location error on stillborn birth**<br>In birthing animal if a lamb is marked stillborn the system does not insert the proper location record showing the lamb from nothing to the location of birth. It does do the second one of location of birth to nothing correctly.
- [ ] **Bug-Codon141**<br>Not calculated puts in null causes queries to fail later


## Won't Do





%% kanban:settings
```
{"kanban-plugin":"basic"}
```
%%