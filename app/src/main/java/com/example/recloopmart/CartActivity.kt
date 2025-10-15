package com.example.recloopmart

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityCartBinding
import com.example.recloopmart.ui.CartAdapter
import com.example.recloopmart.viewmodel.CartViewModel

class CartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCartBinding
    private val viewModel: CartViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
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
        findViewById<android.widget.ImageView>(R.id.ivHeart)?.setOnClickListener {
            val i = android.content.Intent(this, FavoritesActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        val adapter = CartAdapter()
        binding.rvCart.adapter = adapter

        viewModel.items.observe(this) { adapter.submit(it) }
        viewModel.load()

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


