package com.weyr_associates.animaltrakkerfarmmobile.model

object PremiseType {

    const val ID_PHYSICAL_RAW = "7f58eb72-40bc-4dde-a929-611944eb291d" //LEGACY ID = 1
    const val ID_MAILING_RAW = "25ddcb3e-10a5-4afc-b4a0-4d1fafe8a7f2" //LEGACY ID = 2
    const val ID_BOTH_RAW = "28e2b327-5ced-4f39-bc60-90450bc719c6" //LEGACY ID = 3
    const val ID_UNKNOWN_RAW = "c16e3020-f394-42f3-9b5d-4b36833551f6" //NO LEGACY ID

    val ID_PHYSICAL = EntityId(ID_PHYSICAL_RAW)
    val ID_MAILING = EntityId(ID_MAILING_RAW)
    val ID_BOTH = EntityId(ID_BOTH_RAW)
    val ID_UNKNOWN = EntityId(ID_UNKNOWN_RAW)
}
