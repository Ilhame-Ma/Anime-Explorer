package com.extra.opexplorer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.extra.opexplorer.databinding.ActivitySnkmainBinding

class SnkMainActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySnkmainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySnkmainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHost =
            supportFragmentManager.findFragmentById(R.id.nav_host_snk_fragment) as NavHostFragment

        val navController = navHost.navController

        binding.bottomNav.setupWithNavController(navController)
    }
}