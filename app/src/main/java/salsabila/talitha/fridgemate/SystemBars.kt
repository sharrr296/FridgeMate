package salsabila.talitha.fridgemate

import android.graphics.Color
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/** Call before super.onCreate(). Transparent bars with dark icons; the UI is light-only. */
fun ComponentActivity.enableLightEdgeToEdge() {
    val bar = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
    enableEdgeToEdge(bar, bar)
}

/** Keeps content clear of the status bar, gesture bar and keyboard (targetSdk 36 draws edge to edge). */
fun View.applySystemBarInsets() {
    ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
        val i = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        insets
    }
}
