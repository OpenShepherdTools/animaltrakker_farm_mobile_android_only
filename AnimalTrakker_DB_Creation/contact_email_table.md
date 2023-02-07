---
publish: false
---
# contact_email_table
```SQL
CREATE TABLE "contact_email_table" 
	("id_contactemailid" INTEGER PRIMARY KEY
	, "id_contactid" INTEGER NOT NULL
	, "id_contactemailtypeid"INTEGER NOT NULL
	, "contact_email" TEXT NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	, FOREIGN KEY (id_contactid) REFERENCES contact_table (id_contactid)
	, FOREIGN KEY (id_contactemailtypeid) REFERENCES contact_email_type_table (id_contactemailtypeid)
	);
```

Insert statements to pre-fill the table with defaults 
```SQL
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (1,2,3,'drdal2008@gmail.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (2,3,1,'support@animaltrakker.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (3,3,2,'oogiem@animaltrakker.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (4,5,1,'dlab@colostate.edu');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (5,6,1,'cvmbs-vdl_rockyford@colostate.edu');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (6,7,1,'vdl_western_slope@colostate.edu');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (7,8,1,'pete.rolfe@state.co.us');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (8,8,3,'horsedoc15@gmail.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (9,9,1,'straft@msn.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (10,10,1,'snyderranch56@gmail.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (11,11,1,'geri.parsons@optimalag.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (12,11,3,'geriparsons2@gmail.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (13,12,1,'genecheck@genecheck.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (14,13,1,'Karissa.Isaacs@SuperiorFarms.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (15,14,1,'jhsperry2@gmail.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (16,15,1,'ernieetch@aol.com');
INSERT INTO contact_email_table(id_contactemailid,id_contactid,id_contactemailtypeid,contact_email) VALUES (17,15,3,'etchart4@msn.com');

```