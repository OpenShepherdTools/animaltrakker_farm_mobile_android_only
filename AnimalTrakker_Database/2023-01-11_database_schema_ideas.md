---
publish: false
aliases: 
tags:
- 
---
Still not getting the EAV model but I was thinking more on the animal table and how to consider changing it.

Things that are unique for any given animal:
genetic sire
genetic dam
foster dam (after birth)
surrogate dam (embryo transfer)
birth type
rear type
birth time and date
birth weight
weaned date
death date
death reason

Things that there are multiples of:
names
registration numbers
sex (because it can change over time and how you deal with them changes based on their sex)
inbreeding coefficients (because it depends on the formula, Wrights, using average inbreeding for pedigree holes, full path, via genomic data and possibly more)

Possible either could be unique or multiple:
Breeder (since who is the breeder can change by registry rules. example: owner of dam at time of mating vs owner of dam at time of birth)

Things to consider:
How does the database handle clones?
Should every record have a created date and time and a changed date and time and perhaps an obsolete or end date and time?
How to implement not ever deleting data or only deleting under very rare circumstances