package com.example.cse489assignment2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import com.example.cse489assignment2.databinding.ActivityMainBinding
import com.example.cse489assignment2.fragments.AudioFragment
import com.example.cse489assignment2.fragments.BroadcastReceiverFragment
import com.example.cse489assignment2.fragments.ImageScaleFragment
import com.example.cse489assignment2.fragments.VideoFragment


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Hamburger icon <-> Drawer open/close, and syncs the icon state
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.drawer_open, R.string.drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Load default fragment on first launch
        if (savedInstanceState == null) {
            openFragment(BroadcastReceiverFragment(), "Broadcast Receiver")
        }

        binding.navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_broadcast_receiver -> openFragment(BroadcastReceiverFragment(), "Broadcast Receiver")
                R.id.nav_image_scale -> openFragment(ImageScaleFragment(), "Image Scale")
                R.id.nav_video -> openFragment(VideoFragment(), "Video")
                R.id.nav_audio -> openFragment(AudioFragment(), "Audio")
            }
            binding.drawerLayout.closeDrawer(binding.navView)
            true
        }
    }

    private fun openFragment(fragment: androidx.fragment.app.Fragment, title: String) {
        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    override fun onBackPressed() {
        // Close the drawer first if it's open, otherwise default back behaviour
        if (binding.drawerLayout.isDrawerOpen(binding.navView)) {
            binding.drawerLayout.closeDrawer(binding.navView)
        } else {
            super.onBackPressed()
        }
    }
}
