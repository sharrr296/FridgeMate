package salsabila.talitha.fridgemate

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import salsabila.talitha.fridgemate.databinding.ActivitySavedBinding

/** Recipes the user saved from the Gemini results. Empty until saving is implemented. */
class SavedActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivitySavedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        BottomNavigation.setup(this, "saved")
    }
}
