package com.weyr_associates.animaltrakkerfarmmobile.app.animal

import android.content.Context
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.AnimalIdsPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo

class AnimalBasicInfoPresenter(binding: ViewAnimalBasicInfoBinding? = null) {

    private val animalIdsPresenter = AnimalIdsPresenter(binding?.animalIds)

    var binding: ViewAnimalBasicInfoBinding? = binding
        set(value) {
            field = value
            animalIdsPresenter.binding = value?.animalIds
            bindViews()
        }

    var animalBasicInfo: AnimalBasicInfo? = null
        set(value) {
            field = value
            bindViews()
        }

    private fun bindViews() {
        val binding = binding ?: return
        val context = binding.root.context
        binding.textAnimalName.text = animalBasicInfo?.name ?: ""
        binding.textOwnerName.text = animalBasicInfo?.let {
            it.ownerName ?: getNotApplicableString(context)
        } ?: ""
        binding.textFlockName.text = animalBasicInfo?.let {
            it.flockPrefix ?: getNotApplicableString(context)
        } ?: ""
        animalIdsPresenter.idBasicInfoItems = animalBasicInfo?.ids
    }

    private fun getNotApplicableString(context: Context): String {
        return context.getString(R.string.text_not_applicable)
    }
}
