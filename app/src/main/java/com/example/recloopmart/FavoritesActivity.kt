package com.example.recloopmart

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityFavoritesBinding
import com.example.recloopmart.ui.FavoritesAdapter
import com.example.recloopmart.viewmodel.FavoritesViewModel

class FavoritesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFavoritesBinding
    private val viewModel: FavoritesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener {
            val i = android.content.Intent(this, HomeActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        findViewById<android.widget.ImageView>(R.id.ivBell)?.setOnClickListener {
            val i = android.content.Intent(this, NotificationsActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }
        findViewById<android.widget.ImageView>(R.id.ivCart)?.setOnClickListener {
            val i = android.content.Intent(this, CartActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        val adapter = FavoritesAdapter { }
        binding.rvFavorites.adapter = adapter

        viewModel.items.observe(this) { adapter.submit(it) }
        viewModel.load()

        // bottom nav highlight and nav
        val bottom = binding.bottomNav
        bottom.selectedItemId = R.id.nav_home
        bottom.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> { finish(); true }
                R.id.nav_products -> {
                    val i = android.content.Intent(this, ProductManagementActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i); overridePendingTransition(0,0); true }
                R.id.nav_messages -> {
                    val i = android.content.Intent(this, MessagesActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i); overridePendingTransition(0,0); true }
                R.id.nav_profile -> {
                    val i = android.content.Intent(this, ProfileActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i); overridePendingTransition(0,0); true }
                else -> false
            }
        }
    }
}


