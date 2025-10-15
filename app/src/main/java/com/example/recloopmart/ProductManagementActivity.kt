package com.example.recloopmart

import android.os.Bundle
import android.widget.Toast
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.recloopmart.databinding.ActivityProductManagementBinding
import com.example.recloopmart.ui.ProductManageAdapter
import com.example.recloopmart.viewmodel.ProductManageViewModel

class ProductManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductManagementBinding
    private val viewModel: ProductManageViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        observeData()
        setupActions()
        viewModel.load()

        // highlight current tab when landing on this screen
        binding.bottomNav.selectedItemId = R.id.nav_products
        binding.ivBell.setOnClickListener {
            val intent = android.content.Intent(this, NotificationsActivity::class.java)
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        // attach AI bubble
        com.example.recloopmart.ui.AiAssistantHelper.attach(this)
    }

    private fun setupRecycler() {
        val adapter = ProductManageAdapter(
            onEdit = { Toast.makeText(this, "Edit ${'$'}{it.name}", Toast.LENGTH_SHORT).show() },
            onDelete = { viewModel.delete(it) },
            onOpen = { openDetail(it.id) }
        )
        binding.rvProductManage.adapter = adapter
    }

    private fun observeData() {
        val adapter = binding.rvProductManage.adapter as ProductManageAdapter
        viewModel.products.observe(this) { list ->
            adapter.submitList(list)
        }
    }

    private fun setupActions() {
        binding.btnAddProduct.setOnClickListener { showAddProductDialog() }
        // top-left back -> Home
        // (ProductManagementActivity currently doesn't have a back button in layout)

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = android.content.Intent(this, HomeActivity::class.java)
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_products -> true // already here
                R.id.nav_messages -> {
                    val intent = android.content.Intent(this, MessagesActivity::class.java)
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    true
                }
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

        // bell icon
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
    }

    private fun openDetail(productId: String) {
        val i = android.content.Intent(this, ProductDetailActivity::class.java)
        i.putExtra("product_id", productId)
        i.addFlags(android.content.Intent.FLAG_ACTIVITY_NO_ANIMATION)
        startActivity(i)
        overridePendingTransition(0,0)
    }

    private fun showAddProductDialog() {
        val view = layoutInflater.inflate(R.layout.bottomsheet_add_product, null)
        val dialog = MaterialAlertDialogBuilder(this)
            .setView(view)
            .create()

        val etName = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etName)
        val etPrice = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPrice)
        val etQuantity = view.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etQuantity)
        val btnCreate = view.findViewById<com.google.android.material.button.MaterialButton>(R.id.btnCreate)

        btnCreate.setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            val price = etPrice.text?.toString()?.trim().orEmpty().ifEmpty { "VND" }.toString()
            val qty = etQuantity.text?.toString()?.trim().orEmpty().ifEmpty { "0" }.toString()
            if (name.isEmpty()) {
                etName.error = "Nhập tên sản phẩm"
                return@setOnClickListener
            }
            viewModel.add(
                com.example.recloopmart.data.Product(
                    id = System.currentTimeMillis().toString(),
                    name = name,
                    priceDisplay = price,
                    quantityDisplay = "$qty sản phẩm",
                    status = com.example.recloopmart.data.ProductStatus.DRAFT,
                    imageResId = android.R.drawable.ic_menu_gallery
                )
            )
            dialog.dismiss()
        }

        dialog.show()
    }
}


