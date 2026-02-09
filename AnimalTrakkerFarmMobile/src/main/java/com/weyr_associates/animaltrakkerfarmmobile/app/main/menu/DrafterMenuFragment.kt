package com.weyr_associates.animaltrakkerfarmmobile.app.main.menu

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.CaptureWeightsActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui.DrafterPokeActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ui.ReaderPokeActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui.ScalePokeActivity
import com.weyr_associates.animaltrakkerfarmmobile.databinding.FragmentMenuDrafterBinding

class DrafterMenuFragment : Fragment(R.layout.fragment_menu_drafter){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(FragmentMenuDrafterBinding.bind(view)) {
            btnDrafterPoke.setOnClickListener {
                startActivity(Intent(requireActivity(), DrafterPokeActivity::class.java))
            }
            btnReaderPoke.setOnClickListener {
                startActivity(Intent(requireActivity(), ReaderPokeActivity::class.java))
            }
            btnScalePoke.setOnClickListener {
                startActivity(Intent(requireActivity(), ScalePokeActivity::class.java))
            }
            btnCaptureWeights.setOnClickListener {
                startActivity(Intent(requireActivity(), CaptureWeightsActivity::class.java))
            }
        }
    }
}
