package salsabila.talitha.fridgemate

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import salsabila.talitha.fridgemate.databinding.ActivityScanBinding

class ScanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityScanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityScanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        BottomNavigation.setup(this, "scan")

        binding.btnBackScan.setOnClickListener { finish() }

        binding.btnRetake.setOnClickListener {
            Toast.makeText(this, "Kamera akan diaktifkan pada tahap integrasi CameraX.", Toast.LENGTH_SHORT).show()
        }

        binding.btnFindRecipes.setOnClickListener {
            // TODO: pass the ingredients the YOLO model really detected.
            startActivity(Intent(this, ChatActivity::class.java)
                .putStringArrayListExtra(ChatActivity.EXTRA_INGREDIENTS, arrayListOf("Tomato", "Egg")))
        }
    }
}
