---
publish: false
aliases: 
tags:
- AOF/LambTracker_AnimalTrakker 
---
# Code to update the sire and dam
This is the python code to do an update in the sheep_table of the sire and dam in in a LambTracker database structure from the temp_registration_cross_reference table.

To run it put the latest LambTracker database in the same folder. 
In a terminal window
run the command
python3 ./trakker_db_script/main.py "path/to/data/file"

```Python
import sqlite3
import os

# PATH = "C:/Users/allenm/Desktop/OogieWork/animaltrakkersystem-Oogie_develop/animaltrakkersystem-Oogie_develop/" \
#        "WorkingDatabases/lambtracker_db_TESTME.sqlite"

PATH = input("Copy and paste the path of the database file:\n")

CONN = sqlite3.connect(PATH)  # connect to the database
CUR = CONN.cursor()  # get a cursor to execute queries
CUR2 = CONN.cursor()
CUR3 = CONN.cursor()
CUR4 = CONN.cursor()

NUMBER_OF_ISSUES = 0
IDS_TO_CHECK = set()


def parent_verification(parent_dictionary: dict, is_sire=True):

    # check if we should look for 1 (sire) or 2 (dam) in the third for loop
    parent_integer_value = 1 if is_sire else 2

    if is_sire:
        parent_integer_value = 1
        print("Verifying Sire Values..")
    else:
        parent_integer_value = 2
        print("Verifying Dam Values..")

    all_query = "SELECT * FROM temp_registration_cross_ref_table"
    # 1)
    # For each row (record) in the temp_registration_cross_ref_table
    for row in CUR.execute(all_query):
        # 1 cont)
        # Read the record and get the sheep ID number of the animal we need to get the sire and dam for.
        _, sheep_id, _, sire_reg_num, dam_reg_num = row  # tuple unpacking

        # 2)
        # Using the sire_reg_num look up the record in the
        # sheep_registration_table and get the sire's sheep_id
        parent_reg_num = sire_reg_num if is_sire else dam_reg_num
        parent_sheep_id_query = f"SELECT sheep_id FROM sheep_registration_table WHERE registration_number = \"{parent_reg_num}\""

        for sheep_id_num_list in CUR2.execute(parent_sheep_id_query):

            parent_sheep_id_num = sheep_id_num_list[0]

            # 3)
            # Verify that the animal is a male, if not throw an error and move on.
            # You have to get the dad's record out of the sheep table first.
            sex_n_bday = f"SELECT sex, birth_date FROM sheep_table WHERE sheep_id = \"{parent_sheep_id_num}\""

            for sex_n_bday_list in CUR3.execute(sex_n_bday):
                # a Male is 1 in the sex field a female is 2  if you get a 3 then flag as error as that
                # means the dad was castrated. But he could have been a sire before then so
                # a human needs to see when he was castrated and see if he still could be dad.
                # This falls out to a group of "need to check these by hand" sheep.
                sex, parent_bday = sex_n_bday_list

                if sex != parent_integer_value:
                    global NUMBER_OF_ISSUES
                    global IDS_TO_CHECK
                    NUMBER_OF_ISSUES += 1
                    IDS_TO_CHECK.add(parent_sheep_id_num)

                # 4)
                # Verify that the animal was born before the offspring you are adding the sire to,
                # if not throw and error and move on.  So you have to get the birth date of the child by
                # SQL STATEMENT:
                # SELECT birth_date FROM sheep_table where sheep_id = ?
                # -- This is the field 1 in the query from number 1 above. This is the child's birthdate
                # -- Compare this to the birth date which is the second thing gotten in the query from 3 above
                # -- Compare the birthdates, if the dad is younger that the kid it's an error

                child_query = f"SELECT birth_date FROM sheep_table where sheep_id = \"{sheep_id}\""

                for child_bday_list in CUR4.execute(child_query):

                    # we now have the child's birthday (child_bday)
                    # and the parent's birthday (parent_bday) as strings
                    # the simplest way to check is that the years are different.
                    child_bday = child_bday_list[0]

                    child_bday_info = child_bday.split("-")
                    parent_bday_info = parent_bday.split("-")

                    if len(child_bday_info[0]) != 4:
                        errmsg = f"FATAL: could not compare year of birth, invalid birthday is: {child_bday_info[0]}"
                        raise Exception(errmsg)

                    elif len(parent_bday_info[0]) != 4:
                        errmsg = f"FATAL: could not compare year of birth, invalid birthday is: {parent_bday_info[0]}"
                        raise Exception(errmsg)

                    child_bday_year = int(child_bday_info[0])
                    parent_bday_year = int(parent_bday_info[0])

                    # issue occurred, manually should be checked
                    if child_bday_year < parent_bday_year:
                        NUMBER_OF_ISSUES += 1
                        IDS_TO_CHECK.add(parent_sheep_id_num)
                    else:

                        # TODO verify this is correct
                        # add to parent dictionary to save what we have done so far

                        if is_sire:

                            if sheep_id in parent_dictionary:  # check to make sure key is not already in the dict
                                # verify that the sheep has the same sire parent
                                if parent_dictionary[sheep_id][0] != parent_sheep_id_num:
                                    NUMBER_OF_ISSUES += 1
                                    IDS_TO_CHECK.add(parent_sheep_id_num)
                                    print(f"WHACK ISSUE FOUND, id={sheep_id}")
                            else:
                                parent_dictionary[sheep_id] = [parent_sheep_id_num, ""]
                        else:

                            # dam run
                            if sheep_id in parent_dict:  # check to make sure key is not already in the dict
                                # verify that the sheep has the same sire parent
                                temp = parent_dictionary[sheep_id]
                                temp[1] = parent_sheep_id_num
                                parent_dictionary[sheep_id] = temp
                            else:
                                parent_dictionary[sheep_id] = ["", parent_sheep_id_num]



        # should now be able to use cursor 2 - end

        # TODO: Verify this lower section is correct
        # 10)
        # Look at the original sheep record and see if a sire or dam has been entered.
        # If so verify that the ones we found are the same, if not throw an error.
        # pt10_query = f"SELECT sheep_id, sire_id, dam_id FROM sheep_table where sheep_id={sheep_id}"
        #
        # for pt10_results in CUR2.execute(pt10_query):
        #     print("DEBUG:\nQUERY RETURN:")
        #     new_sheep_id, new_sire_id, new_dam_id = pt10_results
        #     print(new_sheep_id)
        #     print(new_sire_id)
        #     print(new_dam_id)
        #
        #     print("HOPEFULLY THESE MATCH (FROM PREVIOUS PART)")
        #     print(sheep_id)
        #     print(parent_sheep_id_num)



                    # print("BDAY 1:", child_bday_info[0])
                    # print("BDAY 2:", parent_bday_year)


# def main():
#
#     # query = f"SELECT * FROM sheep_registration_table WHERE id_sheepregistrationid=1713"
#
#     # query = f"SELECT * FROM temp_registration_cross_ref_table"
#
#     sire_id_col = 10
#     dm_id_col = 11
#
#     query = f"SELECT * FROM sheep_table"
#
#     num_null = 0
#
#     for row in CUR.execute(query):
#         if is_tuple_empty(row):
#             num_null += 1
#         print(row)
#
#     print("Number of null rows:", num_null)
#
#
# def sire_verify(sire_reg_num: int):
#     # (&&contract 2)
#     # look up the record in the sheep_registration_table and get the sire's sheep id
#     query = f"SELECT * FROM sheep_registration_table WHERE sheep_id={sire_reg_num}"
#
#     for row in CUR.execute(query):
#         #print(row)
#         _, sheep_id, _, sire_reg_num, dam_reg_num = row
#         print(dam_reg_num)

def save_results():

    ans = input("Would you like to save the results to a text file? (y/n)\n").upper()

    if ans == "Y":
        print("Saving Results.")

        name_file = input("Would you like to name the file? (y/n)\n").upper()

        if name_file == "Y":
            filename = input("Enter Filename (.txt extension is automatically added):\n") + ".txt"
        else:
            filename = "default_filename.txt"
            print(f"Using default filename: {filename}")

        complete_file_path = os.getcwd() + "\\" + filename

        with open(complete_file_path, "w") as f:
            f.write(f"DATABASE SCRIPT RESULTS:\n\nNumber of Issues Encountered:\n{NUMBER_OF_ISSUES}\n\n"
                    f"IDs where errors occurred:\n")
            for id_val in IDS_TO_CHECK:
                f.write(str(id_val) + "\n")
        # f.close()

        print(f"Saving file to:\n{complete_file_path}\n")
    elif ans == "N":
        print("Not Saving Results.")

        print("RESULTS:")
        print(f"DATABASE SCRIPT RESULTS:\n\nNumber of Issues Encountered:\n{NUMBER_OF_ISSUES}\n\n"
              f"IDs where errors occurred:\n")
        for id_val in IDS_TO_CHECK:
            print(id_val)

    else:
        print(f"Unrecognized command: {ans}\nNot saving results.")


def add_to_update_dict(update_dictionary: dict, child_id: int, parent_id: int, is_sire: bool):

    # child already in the dictionary to update
    if child_id in update_dictionary.keys():

        if is_sire:  # if the parent is a sire
            temp_id = update_dictionary[child_id][1]  # get the dam_id that is currently in the dictionary pair
            update_dictionary[child_id] = [parent_id, temp_id]
        else:        # if the parent is a dam
            temp_id = update_dictionary[child_id][0]  # get the dam_id that is currently in the dictionary pair
            update_dictionary[child_id] = [temp_id, parent_id]

    else:  # child not in dictionary to update, must make new pair

        if is_sire:  # if parent is a sire
            update_dictionary[child_id] = [parent_id, None]
        else:        # if parent is a dam
            update_dictionary[child_id] = [None, parent_id]


def dictionary_verification(parent_dictionary: dict):

    global NUMBER_OF_ISSUES

    ids_to_update = dict()
    ids_with_no_sire_data = set()
    ids_with_no_dam_data = set()

    # go through every kid in parent_dict and verify in the sheep
    # table that the sire_id and dam_id match the value of the key/value pair (sire/dam)
    for sheep_id, v in parent_dictionary.items():
        sire_id, dam_id = v

        # I have this here to keep everything consistent
        if sire_id == "":
            sire_id = None
        if dam_id == "":
            dam_id = None

        q1 = f"SELECT sire_id, dam_id FROM sheep_table WHERE sheep_id={sheep_id}"

        for result_list in CUR.execute(q1):
            db_sire_id, db_dam_id = result_list
            # if we find row where there is data (not <null> or blank/empty field)
            # then verify that the sire/damn values match with what we have in the value of the dictionary (sire/dam)
            # IF it does not match, mark for error and move on!

            # IF the database contains a value that is not null
            if db_sire_id != "" and db_sire_id is not None and sire_id is not None:
                #
                # verify the DB value matches the dictionary value
                # if this is true, then there is a mismatch that needs to be marked
                if db_sire_id != sire_id:
                    NUMBER_OF_ISSUES += 1
                    IDS_TO_CHECK.add(sheep_id)
                    add_to_update_dict(ids_to_update, child_id=sheep_id, parent_id=sire_id, is_sire=True)
            else:
                # Database contains a null value

                # we have no data for this sire id
                if sire_id is None:
                    ids_with_no_sire_data.add(sheep_id)
                else:  # we have data but need to update the DB
                    NUMBER_OF_ISSUES += 1
                    IDS_TO_CHECK.add(sheep_id)
                    add_to_update_dict(ids_to_update, child_id=sheep_id, parent_id=sire_id, is_sire=True)

            #######################################################################################################
            # do the same thing for the dam

            # IF the database contains a value that is not null
            if db_dam_id != "" and db_dam_id is not None and dam_id is not None:
                #
                # verify the DB value matches the dictionary value
                # if this is true, then there is a mismatch that needs to be marked
                if db_dam_id != dam_id:
                    NUMBER_OF_ISSUES += 1
                    IDS_TO_CHECK.add(sheep_id)
                    add_to_update_dict(ids_to_update, child_id=sheep_id, parent_id=dam_id, is_sire=False)
            else:
                # Database contains a null value

                # we have no data for this sire id
                if dam_id is None:
                    ids_with_no_dam_data.add(sheep_id)
                else:  # we have data but need to update the DB
                    NUMBER_OF_ISSUES += 1
                    IDS_TO_CHECK.add(sheep_id)
                    add_to_update_dict(ids_to_update, child_id=sheep_id, parent_id=dam_id, is_sire=False)

    return ids_to_update, ids_with_no_sire_data, ids_with_no_dam_data


def update_database(update_these_things: dict):

    # iterate over items of update dictionary
    # KEY:   sheep_ID
    # VALUE: a list of length 2 that correspond to [sire, dam]
    for sheep_id, v in update_these_things.items():
        sire_id, dam_id = v

        if dam_id is None:  # CASE 1: we only have to update the sire ID
            update_query = f"UPDATE sheep_table SET sire_id = {sire_id} WHERE sheep_id = {sheep_id}"
        elif sire_id is None:  # CASE 2: we only have to update the dam ID
            update_query = f"UPDATE sheep_table SET dam_id = {dam_id} WHERE sheep_id = {sheep_id}"
        else:  # CASE 3: we must update BOTH sire and dam
            update_query = f"UPDATE sheep_table SET sire_id = {sire_id}, dam_id = {dam_id} WHERE sheep_id = {sheep_id}"

        # update row by executing query:
        CUR.execute(update_query)

    # commit updates
    CONN.commit()
    return True


if __name__ == '__main__':

    parent_dict = dict()

    parent_verification(parent_dict, is_sire=True)
    parent_verification(parent_dict, is_sire=False)

    update_these, no_sire_data, no_dam_data = dictionary_verification(parent_dict)

    # janky way of counting how many rows to update, but it works!
    total_to_update = 0
    for _ in update_these.keys():
        total_to_update += 1
    print(f"There are {total_to_update} entries in the update dictionary.")
    ans = input("Would you like tp push the changes found to the database? This cannot be undone. (Y/N)\n").upper()

    if ans == "Y":
        update_database(update_these)
    else:
        print("Not pushing to database")

    # print("DEBUG!")
    # print("="*50)
    # for k, v in update_these.items():
    #     print(k, v)
    # print("LENGTH:", len(update_these.items()))
    #
    # print("=" * 50)
    # num_no_sire = 0
    # for k in no_sire_data:
    #     print(k)
    #     num_no_sire += 1
    # print("LENGTH:", num_no_sire)
    #
    # print("=" * 50)
    # num_no_dam = 0
    # for k in no_dam_data:
    #     print(k)
    #     num_no_dam += 1
    # print("LENGTH:", num_no_dam)

    save_results()
    print("Done!")

    # NOTES:
    # 481 [3625, None]
    # 658 [2147, 3403]
    # 671 [2250, 2273]



```