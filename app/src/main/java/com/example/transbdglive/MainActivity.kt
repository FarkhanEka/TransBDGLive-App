package com.example.transbdglive

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.transbdglive.fragment.HomeFragment
import com.example.transbdglive.fragment.MapsFragment
import com.example.transbdglive.fragment.ProfileFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val menuBottom: BottomNavigationView = findViewById(R.id.navigation)
        menuBottom.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    openFragment(HomeFragment())
                    true
                }
                R.id.map -> {
                    openFragment(MapsFragment())
                    true
                }
//                R.id.mapHeat -> {
//                    openFragment(HalteHeatmapFragment())
//                    true
//                }
                R.id.profile -> {
                    openFragment(ProfileFragment())
                    true
                }
                else -> false
            }
            }

    }

    fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.fragment, fragment).commit()
    }
}