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

I found this youtube video 
https://www.youtube.com/watch?v=b5Ncv6_D0hU
That describes using PHP and an SQlite database for a web app so we might be able to get away with keeping it all in one DB structure but not sure. This one was writing to the on-line DB which I do NOT want. 

Then there is this which talks about using a python app to handle web stuff using an SQLite DB
https://pwp.stevecassidy.net/bottle/bottle-sqlite/
