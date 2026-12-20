

package com.mralvin.techvpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val pink = Color.rgb(240, 0, 121)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(15, 25, 15, 15)
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "MR ALVIN TECH VPN"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(15, 20, 10, 20)
            setBackgroundColor(pink)
        }

        val status = TextView(this).apply {
            text = "🔴 Status\nDisconnected\nYour privacy is not protected!"
            textSize = 20f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
            setPadding(10, 35, 10, 35)
        }

        val countries = listOf(
            "Zimbabwe", "United States", "United Kingdom",
            "South Africa", "Germany", "France", "Canada",
            "Netherlands", "Japan", "India", "Australia",
            "Singapore", "Brazil", "Kenya", "Nigeria"
        )

        val server = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                countries
            )
        }

        val start = Button(this).apply {
            text = "START"
            textSize = 25f
            setTextColor(Color.WHITE)
            setBackgroundColor(pink)
            setPadding(20, 25, 20, 25)
        }

        start.setOnClickListener {
            Toast.makeText(
                this,
                "VPN engine is not configured yet",
                Toast.LENGTH_LONG
            ).show()
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(server)
        layout.addView(start)

        setContentView(layout)
    }
}
