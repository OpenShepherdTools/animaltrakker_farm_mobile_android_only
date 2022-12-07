---
publish: false
---
These are several different queries I use to manage the alerts in the database. 

```SQL
UPDATE sheep_table SET 
	alert01 = replace(alert01, 'Natural', '')
WHERE
	alert01 Like '%Natural%'
```


This one removes excess CR in the alert field.
```SQL
UPDATE sheep_table SET 
	alert01 = replace(alert01, 'Slaughter Withdrawal is 22 Days from 2016-11-14
', '')
WHERE
	alert01 Like '%Slaughter Withdrawal is 22 Days from 2016-11-14
'
```

And here is another that removes lots of blank CR in the alert field
```SQL
UPDATE sheep_table SET 
	  alert01 = replace(alert01, '
', '')
WHERE
	 alert01 LIKE '%
%'

```