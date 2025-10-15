package com.example.recloopmart

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityMessagesBinding
import com.example.recloopmart.ui.MessagesAdapter
import com.example.recloopmart.viewmodel.MessagesViewModel

class MessagesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessagesBinding
    private val viewModel: MessagesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMessagesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = MessagesAdapter()
        binding.rvConversations.adapter = adapter

        viewModel.conversations.observe(this) { list ->
            adapter.submitList(list)
        }
        viewModel.load()

        binding.bottomNav.selectedItemId = R.id.nav_messages
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = android.content.Intent(this, HomeActivity::class.java)
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_products -> {
                    val intent = android.content.Intent(this, ProductManagementActivity::class.java)
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_messages -> true // already here
                R.id.nav_profile -> {
                    val intent = android.content.Intent(this, ProfileActivity::class.java)
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    true
                }
                else -> false
            }
        }

        // bell to notifications
        val bell = findViewById<android.widget.ImageView>(R.id.ivBell)
        bell?.setOnClickListener {
            val intent = android.content.Intent(this, NotificationsActivity::class.java)
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        findViewById<android.widget.ImageView>(R.id.ivHeart)?.setOnClickListener {
            val i = android.content.Intent(this, FavoritesActivity::class.java)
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
        // attach AI bubble
        com.example.recloopmart.ui.AiAssistantHelper.attach(this)
    }
}


