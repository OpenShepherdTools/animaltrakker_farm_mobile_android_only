## codon112_table
```SQL
CREATE TABLE "codon112_table" 
	("id_codon112id" INTEGER PRIMARY KEY
	, "codon112_alleles" TEXT NOT NULL
	, "codon112_display_order" INTEGER NOT NULL
	, "created" TEXT NOT NULL
	, "modified" TEXT NOT NULL
	);
```

Insert statements to pre-fill the table with defaults
```SQL
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (1,'??',1,'','');
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (2,'M?',2,'','');
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (3,'MM',3,'','');
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (4,'MT',4,'','');
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (5,'T?',5,'','');
INSERT INTO
codon112_table (id_codon112id, codon112_alleles, codon112_display_order, created, modified)
VALUES (6,'TT',6,'','');


```