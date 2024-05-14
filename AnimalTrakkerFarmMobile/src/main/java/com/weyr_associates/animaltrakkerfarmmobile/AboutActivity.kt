package com.weyr_associates.animaltrakkerfarmmobile

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.DisplayMetrics
import androidx.appcompat.app.AppCompatActivity
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Display version information
        val pi = packageManager.getPackageInfo(packageName, 0)
        binding.version.text = "Version: ${pi.versionName}"

        val displayMetrics = DisplayMetrics().also {
            windowManager.defaultDisplay.getMetrics(it)
        }
        //Display screen metrics information
        val screenDensity = displayMetrics.density
        val screenWidth = displayMetrics.widthPixels / screenDensity
        val screenHeight = displayMetrics.heightPixels / screenDensity
        binding.textScreenDimensions.text = "Screen Dimensions: $screenWidth dp x $screenHeight dp"
        binding.textScreenDensity.text = "Screen Density: $screenDensity"

        val screenDensityClass = getString(R.string.screen_density_class)
        binding.textScreenDensityClass.text = "Screen Density Class: $screenDensityClass"

        val fontScalingFactor = resources.configuration.fontScale
        binding.textScaledPixelDensity.text = "Font Scale Factor: $fontScalingFactor"
    }
}
