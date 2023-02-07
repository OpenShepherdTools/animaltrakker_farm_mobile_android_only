---
publish: false
aliases: 
tags:
- 
---
## lab_test_external_submission_form_table
```SQL
CREATE TABLE "lab_test_external_submission_form_table" 
	("id_labtestexternalsubmissionformid" INTEGER PRIMARY KEY
	, "id_externalfiletypeid" TEXT NOT NULL
	, "id_tissuetestid" TEXT NOT NULL
	, "id_contactsid" TEXT NOT NULL
	, "lab_submission_form_filename" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_externalfiletypeid) REFERENCES external_file_type_table(id_externalfiletypeid)
	, FOREIGN KEY (id_tissuetestid) REFERENCES tissue_test_table(id_tissuetestid)
	, FOREIGN KEY (id_contactsid) REFERENCES contacts_table(id_contactsid)
	);
```

Insert statements to fill the form with the Colorado lab reports for major tests This is a dummy record. 
```SQL
INSERT INTO 
lab_test_external_submission_form_table(id_labtestexternalsubmissionformid,id_externalfiletypeid,id_tissuetestid,id_contactsid,lab_submission_form_filename, created, modified) 
VALUES (1,0,0,1,"file name goes here", '', '');

```
