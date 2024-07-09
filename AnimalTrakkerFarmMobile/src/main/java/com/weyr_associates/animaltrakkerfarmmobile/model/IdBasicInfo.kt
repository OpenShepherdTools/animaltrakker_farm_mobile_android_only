package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import androidx.recyclerview.widget.DiffUtil.ItemCallback
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Parcelize
data class IdBasicInfo(
    override val id: Int,
    val number: String,
    val typeId: Int,
    val typeName: String,
    val typeAbbreviation: String,
    val colorId: Int,
    val colorName: String,
    val colorAbbreviation: String,
    val locationId: Int,
    val locationName: String,
    val locationAbbreviation: String,
    val dateOn: LocalDate,
    val timeOn: LocalTime
) : Parcelable, HasIdentity<Int> {

    object Differ : ItemCallback<IdBasicInfo>() {
        override fun areItemsTheSame(oldItem: IdBasicInfo, newItem: IdBasicInfo): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: IdBasicInfo, newItem: IdBasicInfo): Boolean {
            return oldItem == newItem
        }
    }

    @IgnoredOnParcel
    val dateTimeOn: LocalDateTime by lazy {
        LocalDateTime.of(dateOn, timeOn)
    }
}

fun List<IdBasicInfo>.mostRecentDateOnOfType(idTypeId: Int): IdBasicInfo? {
    return this.filter { it.typeId == idTypeId }.maxByOrNull { it.dateTimeOn }
}
