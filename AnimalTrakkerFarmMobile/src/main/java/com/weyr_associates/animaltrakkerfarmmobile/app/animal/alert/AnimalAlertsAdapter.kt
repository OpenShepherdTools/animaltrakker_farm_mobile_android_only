package com.weyr_associates.animaltrakkerfarmmobile.app.animal.alert

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalAlertBinding

class AnimalAlertsAdapter(
    private val alertItems: List<AnimalAlertItem>
) : RecyclerView.Adapter<AnimalAlertViewHolder>() {

    override fun getItemCount(): Int {
        return alertItems.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalAlertViewHolder {
        return AnimalAlertViewHolder(
            ItemAnimalAlertBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: AnimalAlertViewHolder, position: Int) {
        holder.bind(alertItems[position])
    }
}
