package com.weyr_associates.animaltrakkerfarmmobile.app.select

import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.model.HasAbbreviation
import com.weyr_associates.animaltrakkerfarmmobile.model.HasName

object NameDisplayTextProvider : ItemDisplayTextProvider<HasName> {
    override fun displayTextForItem(item: HasName): String {
        return item.name
    }
}

object AbbreviationDisplayTextProvider : ItemDisplayTextProvider<HasAbbreviation> {
    override fun displayTextForItem(item: HasAbbreviation): String {
        return item.abbreviation
    }
}
