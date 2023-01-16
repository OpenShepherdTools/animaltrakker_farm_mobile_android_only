---
publish: false
---
Code from David to do the UUID conversions. I ran it against my big LambTracker DB but then the mobile app crashed. 

- [ ] #task Investigate David's UUID conversion code and try to debug why it won't run on LambTracker Farm mobile once I converted a LambTracker database #Context/AnimalTrakker 


```SQL
--
-- The management group table

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_management_group_t (
      id_managementgroupid           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , management_group               TEXT
    , management_group_display_order INTEGER
    , id_registry_contactsid         UUID REFERENCES contacts_table
);

INSERT INTO new_management_group_t
    SELECT *
    FROM   management_group_table;

UPDATE new_management_group_t SET
      id_managementgroupid =   (SELECT uuid
                                FROM   key_map K
                                WHERE  K.id = id_managementgroupid AND K.table_name = 'management_group_table')
    , id_registry_contactsid = (SELECT uuid
                                FROM   key_map K
                                WHERE  K.id = id_registry_contactsid AND K.table_name = 'contacts_table')
    ;

DROP TABLE management_group_table;
ALTER TABLE new_management_group_t RENAME TO management_group_table;
COMMIT TRANSACTION;

--
-- The death reason table

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_death_reason_t (
      id_deathreasonid           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , death_reason               TEXT NOT NULL
    , death_reason_display_order INTEGER
    , registry_id_contactsid     UUID REFERENCES contacts_table
);

INSERT INTO new_death_reason_t
    SELECT *
    FROM   death_reason_table;

UPDATE new_death_reason_t SET
      id_deathreasonid =       (SELECT uuid
                                FROM   key_map K
                                WHERE  K.id = id_deathreasonid AND K.table_name = 'death_reason_table')
    , registry_id_contactsid = (SELECT uuid
                                FROM   key_map K
                                WHERE  K.id = registry_id_contactsid AND K.table_name = 'contacts_table')
    ;

DROP TABLE death_reason_table;
ALTER TABLE new_death_reason_t RENAME TO death_reason_table;
COMMIT TRANSACTION;

--
-- The Sheep table

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_sheep_t (
      sheep_id           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , sheep_name         TEXT
    , id_flockprefixid   UUID REFERENCES flock_prefix_table
    , sex                INTEGER(1)
    , birth_date         TEXT
    , birth_type         UUID REFERENCES birth_type_table
    , birth_weight       REAL
    , rear_type          INTEGER(1)
    , death_date         TEXT
    , lambease           INTEGER(1)
    , sire_id            UUID REFERENCES sheep_table
    , dam_id             UUID REFERENCES sheep_table
    , alert01            TEXT
    , sheep_birth_record INTEGER
    , codon171           UUID REFERENCES codon171_table
    , codon154           UUID REFERENCES codon154_table
    , codon136           UUID REFERENCES codon136_table
    , nsip_id            TEXT
    , id_sheepbreedid    UUID REFERENCES sheep_breed_table
    , birth_weight_units UUID REFERENCES units_table
    , birth_time         TEXT
    , id_breederid       UUID REFERENCES contacts_table
    , weaned_date        TEXT
    , inbreeding         REAL
    , management_group   UUID REFERENCES management_group_table
    , death_reason       UUID REFERENCES death_reason_table
    , codon141           UUID REFERENCES codon141_table
);

INSERT INTO new_sheep_t
    SELECT *
    FROM   sheep_table;

UPDATE new_sheep_t SET
      sheep_id =           (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = sheep_id AND K.table_name = 'sheep_table')
    , id_flockprefixid =   (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = id_flockprefixid AND K.table_name = 'flock_prefix_table')
    , birth_type =         (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = birth_type AND K.table_name = 'birth_type_table')
    , sire_id =            (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = sire_id AND K.table_name = 'sheep_table')
    , dam_id =             (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = dam_id AND K.table_name = 'sheep_table')
    , codon171 =           (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = codon171 AND K.table_name = 'codon171_table')
    , codon154 =           (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = codon154 AND K.table_name = 'codon154_table')
    , codon136 =           (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = codon136 AND K.table_name = 'codon136_table')
    , id_sheepbreedid =    (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = id_sheepbreedid AND K.table_name = 'sheep_breed_table')
    , birth_weight_units = (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = birth_weight_units AND K.table_name = 'units_table')
    , id_breederid =       (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = id_breederid AND K.table_name = 'contacts_table')
    , management_group =   (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = management_group AND K.table_name = 'management_group_table')
    , death_reason =       (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = death_reason AND K.table_name = 'death_reason_table')
    , codon141 =           (SELECT uuid
                            FROM   key_map K
                            WHERE  K.id = codon141 AND K.table_name = 'codon141_table')
    ;

DROP TABLE sheep_table;
ALTER TABLE new_sheep_t RENAME TO sheep_table;
COMMIT TRANSACTION;

--
-- Drugs and administration

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_drug_type_t (
      id_drugtypeid           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , drug_type               TEXT NOT NULL
    , drug_type_display_order INTEGER
);

INSERT INTO new_drug_type_t
    SELECT *
    FROM   drug_type_table;

UPDATE new_drug_type_t SET
    id_drugtypeid = (SELECT uuid
                     FROM   key_map K
                     WHERE  K.id = id_drugtypeid AND K.table_name = 'drug_type_table')
    ;

DROP TABLE drug_type_table;
ALTER TABLE new_drug_type_t RENAME TO drug_type_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_drug_t (
      id_drugid             UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , drug_type             UUID NOT NULL REFERENCES drug_type_table
    , official_drug_name    TEXT NOT NULL
    , drug_lot              TEXT
    , drug_expire_date      TEXT
    , drug_purchase_date    TEXT
    , drug_meat_withdrawal  INTEGER
    , meat_withdrawal_units UUID REFERENCES units_table
    , user_meat_withdrawal  INTEGER
    , generic_drug_name     TEXT
    , drug_dispose_date     TEXT
    , official_drug_dosage  TEXT
    , drug_amount_purchased TEXT
    , drug_cost             REAL
    , off_label             INTEGER
    , off_label_vet         UUID REFERENCES contacts_table
    , user_drug_dosage      TEXT
    , user_task_name        TEXT
    , drug_gone             INTEGER
    , drug_cost_units       INTEGER
    , drug_removable        INTEGER
    , drug_milk_withdrawal  INTEGER
    , milk_withdrawal_units UUID REFERENCES units_table
    , user_milk_withdrawal  INTEGER
);

INSERT INTO new_drug_t
    SELECT *
    FROM   drug_table;

UPDATE new_drug_t SET
      id_drugid =             (SELECT uuid
                               FROM   key_map K
                               WHERE  K.id = id_drugid AND K.table_name = 'drug_table')
    , drug_type =             (SELECT uuid
                               FROM   key_map K
                               WHERE  K.id = drug_type AND K.table_name = 'drug_type_table')
    , meat_withdrawal_units = (SELECT uuid
                               FROM   key_map K
                               WHERE  K.id = meat_withdrawal_units AND K.table_name = 'units_table')
    , off_label_vet =         (SELECT uuid
                               FROM   key_map K
                               WHERE  K.id = off_label_vet AND K.table_name = 'contacts_table')
    , milk_withdrawal_units = (SELECT uuid
                               FROM   key_map K
                               WHERE  K.id = milk_withdrawal_units AND K.table_name = 'units_table')
    ;

DROP TABLE drug_table;
ALTER TABLE new_drug_t RENAME TO drug_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_drug_location_t (
      id_druglocationid           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , drug_location_name          TEXT NOT NULL
    , drug_location_abbrev        TEXT
    , drug_location_display_order INTEGER
);

INSERT INTO new_drug_location_t
    SELECT *
    FROM   drug_location_table;

UPDATE new_drug_location_t SET
    id_druglocationid = (SELECT uuid
                         FROM   key_map K
                         WHERE  K.id = id_druglocationid AND K.table_name = 'drug_location_table')
    ;

DROP TABLE drug_location_table;
ALTER TABLE new_drug_location_t RENAME TO drug_location_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_sheep_drug_t (
      id_sheepdrugid UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , sheep_id       UUID NOT NULL REFERENCES sheep_table
    , drug_id        UUID NOT NULL REFERENCES drug_table
    , drug_date_on   TEXT
    , drug_time_on   TEXT
    , drug_date_off  TEXT
    , drug_time_off  TEXT
    , drug_dosage    TEXT
    , drug_location  UUID REFERENCES drug_location_table
);

INSERT INTO new_sheep_drug_t
    SELECT *
    FROM   sheep_drug_table;

UPDATE new_sheep_drug_t SET
      id_sheepdrugid = (SELECT uuid
                        FROM   key_map K
                        WHERE  K.id = id_sheepdrugid AND K.table_name = 'sheep_drug_table')
    , sheep_id =       (SELECT uuid
                        FROM   key_map K
                        WHERE  K.id = sheep_id AND K.table_name = 'sheep_table')
    , drug_id =        (SELECT uuid
                        FROM   key_map K
                        WHERE  K.id = drug_id AND K.table_name = 'drug_table')
    , drug_location =  (SELECT uuid
                        FROM   key_map K
                        WHERE  K.id = drug_location AND K.table_name = 'drug_location_table')
    ;

DROP TABLE sheep_drug_table;
ALTER TABLE new_sheep_drug_t RENAME TO sheep_drug_table;
COMMIT TRANSACTION;

--
-- Traits and evaluation

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_trait_type_t (
      id_traittypeid           UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , trait_type               TEXT NOT NULL
    , trait_type_display_order INTEGER
);

INSERT INTO new_trait_type_t
    SELECT *
    FROM   trait_type_table;

UPDATE new_trait_type_t SET
    id_traittypeid = (SELECT uuid
                      FROM   key_map K
                      WHERE  K.id = id_traittypeid AND K.table_name = 'trait_type_table')
    ;

DROP TABLE trait_type_table;
ALTER TABLE new_trait_type_t RENAME TO trait_type_table;
COMMIT TRANSACTION;


BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_evaluation_trait_t (
      id_traitid                     UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , trait_name                     TEXT NOT NULL
    , trait_type                     UUID NOT NULL REFERENCES trait_type_table
    , evaluation_trait_display_order INTEGER
);

INSERT INTO new_evaluation_trait_t
    SELECT *
    FROM   evaluation_trait_table;

UPDATE new_evaluation_trait_t SET
      id_traitid = (SELECT uuid
                    FROM   key_map K
                    WHERE  K.id = id_traitid AND K.table_name = 'evaluation_trait_table')
    , trait_type = (SELECT uuid
                    FROM   key_map K
                    WHERE  K.id = trait_type AND K.table_name = 'trait_type_table')
    ;

DROP TABLE evaluation_trait_table;
ALTER TABLE new_evaluation_trait_t RENAME TO evaluation_trait_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_last_eval_t (
      id_lastevalid UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , id_traitid    UUID REFERENCES evaluation_trait_table
    , id_unitsid    UUID REFERENCES units_table
);

INSERT INTO new_last_eval_t
    SELECT *
    FROM   last_eval_table;

UPDATE new_last_eval_t SET
      id_lastevalid = (SELECT uuid
                       FROM   key_map K
                       WHERE  K.id = id_lastevalid AND K.table_name = 'last_eval_table')
    , id_traitid = (SELECT uuid
                    FROM   key_map K
                    WHERE  K.id = id_traitid AND K.table_name = 'evaluation_trait_table')
    , id_unitsid = (SELECT uuid
                    FROM   key_map K
                    WHERE  K.id = id_unitsid AND K.table_name = 'units_table')
    ;

DROP TABLE last_eval_table;
ALTER TABLE new_last_eval_t RENAME TO last_eval_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_custom_evaluation_name_t (
      id_custom_evalid   UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , id_traitid         UUID NOT NULL REFERENCES evaluation_trait_table
    , custom_eval_number INTEGER
);

INSERT INTO new_custom_evaluation_name_t
    SELECT *
    FROM   custom_evaluation_name_table;

UPDATE new_custom_evaluation_name_t SET
      id_custom_evalid = (SELECT uuid
                          FROM   key_map K
                          WHERE  K.id = id_custom_evalid AND K.table_name = 'custom_evaluation_name_table')
    , id_traitid =       (SELECT uuid
                          FROM   key_map K
                          WHERE  K.id = id_traitid AND K.table_name = 'evaluation_trait_table')
    ;

DROP TABLE custom_evaluation_name_table;
ALTER TABLE new_custom_evaluation_name_t RENAME TO custom_evaluation_name_table;
COMMIT TRANSACTION;

BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS new_custom_evaluation_traits_t (
      id_custom_traitid       UUID PRIMARY KEY NOT NULL DEFAULT (uuid4())
    , id_traitid              UUID NOT NULL REFERENCES evaluation_trait_table
    , custom_evaluation_item  TEXT
    , custom_evaluation_order INTEGER
);

INSERT INTO new_custom_evaluation_traits_t
    SELECT *
    FROM   custom_evaluation_traits_table;

UPDATE new_custom_evaluation_traits_t SET
      id_custom_traitid = (SELECT uuid
                           FROM   key_map K
                           WHERE  K.id = id_custom_traitid AND K.table_name = 'custom_evaluation_traits_table')
    , id_traitid =        (SELECT uuid
                           FROM   key_map K
                           WHERE  K.id = id_traitid AND K.table_name = 'evaluation_trait_table')
    ;

DROP TABLE custom_evaluation_traits_table;
ALTER TABLE new_custom_evaluation_traits_t RENAME TO custom_evaluation_traits_table;
COMMIT TRANSACTION;

-- No longer need the key_map table so it can be dropped.
--
DROP TABLE key_map;

-- Recover the space used by all dropped tables and deleted row. This will reduce the file size.
--
VACUUM;

-- Turn of referential integrity checks on and then check that all is well.
--
PRAGMA foreign_keys = on;
PRAGMA foreign_key_check;
```