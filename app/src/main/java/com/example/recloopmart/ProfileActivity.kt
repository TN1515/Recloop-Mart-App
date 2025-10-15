package com.example.recloopmart

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityProfileBinding
import com.example.recloopmart.viewmodel.ProfileViewModel

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.profile.observe(this) { p ->
            binding.tvName.text = p.fullName
            binding.etFullName.setText(p.fullName)
            binding.etEmail.setText(p.email)
            binding.etPhone.setText(p.phone)
            binding.etDay.setText(p.day.toString())
            binding.etMonth.setText(p.month.toString())
            binding.etYear.setText(p.year.toString())
            binding.etGender.setText(p.gender)
        }
        viewModel.load()

        binding.bottomNav.selectedItemId = R.id.nav_profile
        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    val i = android.content.Intent(this, HomeActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i)
                    overridePendingTransition(0,0)
                    true
                }
                R.id.nav_products -> {
                    val i = android.content.Intent(this, ProductManagementActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i)
                    overridePendingTransition(0,0)
                    true
                }
                R.id.nav_messages -> {
                    val i = android.content.Intent(this, MessagesActivity::class.java)
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(i)
                    overridePendingTransition(0,0)
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }

        // bell icon -> notifications
        val bell = findViewById<android.widget.ImageView>(R.id.ivBell)
        bell?.setOnClickListener {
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
        findViewById<android.widget.ImageView>(R.id.ivCart)?.setOnClickListener {
            val i = android.content.Intent(this, CartActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        val vipRoot = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnBuyVip)
        vipRoot?.setOnClickListener {
            val i = android.content.Intent(this, VipPurchaseActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        // change password -> OTP verify
        binding.btnChangePassword.setOnClickListener {
            val i = android.content.Intent(this, OtpVerifyActivity::class.java)
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(i)
            overridePendingTransition(0,0)
        }

        // attach AI bubble
        com.example.recloopmart.ui.AiAssistantHelper.attach(this)
    }
}



