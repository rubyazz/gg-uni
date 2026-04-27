package com.example.gg.ui.order

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gg.databinding.ActivityOrderBinding
import com.example.gg.domain.model.MenuCategory
import com.example.gg.domain.model.MenuItem
import com.example.gg.domain.model.OrderItem
import com.google.android.material.tabs.TabLayout

class OrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderBinding
    private lateinit var viewModel: OrderViewModel
    private lateinit var menuAdapter: MenuItemAdapter
    private lateinit var orderItemAdapter: OrderItemAdapter

    private var tableId: Int = 0
    private var tableName: String = ""
    private var waiterId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tableId = intent.getIntExtra(EXTRA_TABLE_ID, 0)
        tableName = intent.getStringExtra(EXTRA_TABLE_NAME) ?: ""
        waiterId = intent.getStringExtra(EXTRA_WAITER_ID) ?: ""

        supportActionBar?.title = tableName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        viewModel = ViewModelProvider(this)[OrderViewModel::class.java]

        setupAdapters()
        setupTabs()
        observeViewModel()

        viewModel.loadOrder(tableId, waiterId)
    }

    private fun setupAdapters() {
        menuAdapter = MenuItemAdapter { item -> viewModel.addMenuItem(item) }
        binding.rvMenuItems.layoutManager = LinearLayoutManager(this)
        binding.rvMenuItems.adapter = menuAdapter

        orderItemAdapter = OrderItemAdapter(
            onQuantityChange = { itemId, qty -> viewModel.updateItemQuantity(itemId, qty) },
            onRemoveClick = { itemId -> viewModel.removeOrderItem(itemId) }
        )
        binding.rvOrderItems.layoutManager = LinearLayoutManager(this)
        binding.rvOrderItems.adapter = orderItemAdapter

        binding.btnCloseOrder.setOnClickListener { showCloseOrderDialog() }
    }

    private fun setupTabs() {
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Еда"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Напитки"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Десерты"))

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                val category = when (tab.position) {
                    0 -> MenuCategory.FOOD
                    1 -> MenuCategory.DRINKS
                    2 -> MenuCategory.DESSERTS
                    else -> MenuCategory.FOOD
                }
                viewModel.loadMenuItems(category)
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun observeViewModel() {
        viewModel.menuItems.observe(this) { items -> menuAdapter.submitList(items) }

        viewModel.orderItems.observe(this) { items ->
            orderItemAdapter.submitList(items)
            if (items.isEmpty()) {
                binding.tvNoOrderItems.visibility = View.VISIBLE
                binding.rvOrderItems.visibility = View.GONE
            } else {
                binding.tvNoOrderItems.visibility = View.GONE
                binding.rvOrderItems.visibility = View.VISIBLE
            }
        }

        viewModel.totalAmount.observe(this) { total ->
            binding.tvTotalAmount.text = String.format("Итого: %,.0f ₸", total)
            updateBonusProgress(total)
        }

        viewModel.orderClosed.observe(this) { closed ->
            if (closed) {
                Toast.makeText(this, "Заказ закрыт!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        viewModel.order.observe(this) { order ->
            if (order != null) {
                binding.tvOrderId.text = "Заказ #${order.id}"
            }
        }
    }

    private fun updateBonusProgress(total: Double) {
        val progress = (total / 50000.0 * 100).toInt().coerceAtMost(100)
        binding.bonusProgressBar.progress = progress
        binding.tvBonusText.text = when {
            total >= 50000.0 -> "Бонус ₸10,000 получен!"
            else -> String.format("%,.0f ₸ / 50,000 ₸ до бонуса", total)
        }
    }

    private fun showCloseOrderDialog() {
        val total = viewModel.totalAmount.value ?: 0.0
        AlertDialog.Builder(this)
            .setTitle("Закрыть заказ")
            .setMessage(String.format("Закрыть заказ на сумму %,.0f ₸?", total))
            .setPositiveButton("Закрыть") { _, _ -> viewModel.closeOrder() }
            .setNegativeButton("Отмена", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_TABLE_ID = "extra_table_id"
        const val EXTRA_TABLE_NAME = "extra_table_name"
        const val EXTRA_WAITER_ID = "extra_waiter_id"
    }
}
