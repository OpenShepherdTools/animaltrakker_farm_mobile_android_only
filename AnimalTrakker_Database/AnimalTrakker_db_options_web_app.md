---
publish: false
aliases: 
tags:
- 
---
As best I can figure out there are really only 3 options for the on-line version of the AnimalTrakker database:
-   MySQL
-   MariaDB
-   PostgreSQL

The determination of which to choose is going to depend on which one is the easiest to convert to from an SQLite DB. 

The on-line version is really only read-only for the users. It's the offline registrar who will have to make the changes and then upload those changes to the on-line version. All work done in the web app will first come down to the registrar for final approval before being accepted for inclusion in the database. 