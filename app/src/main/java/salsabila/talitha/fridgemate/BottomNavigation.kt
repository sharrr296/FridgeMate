package salsabila.talitha.fridgemate

import android.app.Activity
import android.content.Intent
import android.view.View

/**
 * Three-item bottom bar: Home, Scan, Saved.
 * Call from onCreate after setContentView, with "home", "scan" or "saved".
 * The active item is shown through the selected state (see nav_content.xml and bg_nav_indicator.xml).
 */
object BottomNavigation {

    private class Item(val viewId: Int, val key: String, val target: Class<*>)

    private val items = listOf(
        Item(R.id.navHome, "home", MainActivity::class.java),
        Item(R.id.navScan, "scan", ScanActivity::class.java),
        Item(R.id.navSaved, "saved", SavedActivity::class.java)
    )

    fun setup(activity: Activity, selected: String) {
        items.forEach { item ->
            val view = activity.findViewById<View>(item.viewId) ?: return@forEach
            view.isSelected = item.key == selected
            view.setOnClickListener {
                if (item.key != selected) navigate(activity, item.target)
            }
        }
    }

    private fun navigate(activity: Activity, destination: Class<*>) {
        val intent = Intent(activity, destination).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        }
        activity.startActivity(intent)
    }
}
