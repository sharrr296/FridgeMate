package salsabila.talitha.fridgemate

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import salsabila.talitha.fridgemate.databinding.ActivityHomeBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        BottomNavigation.setup(this, "home")

        binding.tvKnownList.text = KNOWN_INGREDIENTS.joinToString(", ")

        binding.btnScanIngredients.setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java))
        }

        binding.btnUploadGallery.setOnClickListener {
            Toast.makeText(this, "Fitur galeri akan dihubungkan pada tahap berikutnya.", Toast.LENGTH_SHORT).show()
        }
    }
}
