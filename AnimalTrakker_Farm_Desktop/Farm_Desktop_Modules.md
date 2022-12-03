---
publish: false
---
**Functional Specification for AnimalTrakker Farm Desktop Application**
# Overview
This is the companion app to the mobile tablet system. Everything that is done in the tablet can be done here as well so the user can run a strictly desktop system by hand entering in all data. However if the user also uses the tablet app then it must correctly interact with this app for data collection.

This spec is not complete. Graphics and layout will be modified over time. Additional modules may be required and additional population analysis algorithms may be included. This will evolve over time with discussions with users. This spec does not explain how the coding is done, only what the users will see and how they interact with the data. The details of how this is accomplished are part of the Technical Specification.

Items in _italics_ are for future development
# Major Modules in Farm Desktop
## Look up Animal Information
Individual ID is required but it can be a name, tag or tattoo
EID is not mandatory but interacts better and faster with the tablet system
## Animal Management
- Individual animal management examples include:
	- Enter in toe trims, drugs and dewormers, shearing, weaning
- Birthing Animal and document offspring including pedigree
- Draw Blood, tissue samples, semen samples for routine or disease testing
- Evaluate Animal
	- Weights are most common
	- Individual evaluations over time for every animal with custom characteristics
- Animal Death
- Animal Sale
- Animal Slaughter
- EBV display
	- Input EBVs from other sources
	- NSIP
	- LambPlan
	- Should be able to do Signet as well but I have no data to test with
	- Need to learn how other species collect and disseminate EBV data
- Remove Drug (used for CIDRs and other removable drugs)
- Purchase drugs and other treatments and make them available for animal management
	- Track slaughter withdrawals etc.
## _Group Animal Management_
- Sort Animals
- Feed Efficiency by Group
- Tracking feed consumption and costs
## Manage Animal Database
- Identification Management
	- Add ID
	- Update ID (handle lost tags or paint brands)
- Create Animal Evaluation
- Set Farm and User Defaults

