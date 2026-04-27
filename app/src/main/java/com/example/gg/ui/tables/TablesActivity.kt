package com.example.gg.ui.tables

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.example.gg.R
import com.example.gg.databinding.ActivityTablesBinding
import com.example.gg.ui.dashboard.DashboardActivity
import com.example.gg.ui.inventory.InventoryActivity
import com.example.gg.ui.order.OrderActivity
import com.example.gg.ui.schedule.ScheduleActivity

class TablesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTablesBinding
    private lateinit var viewModel: TablesViewModel
    private lateinit var adapter: TableAdapter

    private var waiterId: String = ""
    private var waiterName: String = ""
    private var waiterPenalty: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTablesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        waiterId = intent.getStringExtra(EXTRA_WAITER_ID) ?: ""
        waiterName = intent.getStringExtra(EXTRA_WAITER_NAME) ?: ""
        waiterPenalty = intent.getDoubleExtra(EXTRA_WAITER_PENALTY, 0.0)

        supportActionBar?.title = "Столы — $waiterName"
        supportActionBar?.setDisplayHomeAsUpEnabled(false)

        viewModel = ViewModelProvider(this)[TablesViewModel::class.java]

        setupRecyclerView()
        observeViewModel()

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshTables()
        }

        viewModel.loadTables()
    }

    private fun setupRecyclerView() {
        adapter = TableAdapter { table ->
            val intent = Intent(this, OrderActivity::class.java).apply {
                putExtra(OrderActivity.EXTRA_TABLE_ID, table.id)
                putExtra(OrderActivity.EXTRA_TABLE_NAME, table.name)
                putExtra(OrderActivity.EXTRA_WAITER_ID, waiterId)
            }
            startActivity(intent)
        }
        binding.rvTables.layoutManager = GridLayoutManager(this, 3)
        binding.rvTables.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.tables.observe(this) { tables ->
            adapter.submitList(tables)
        }
        viewModel.isLoading.observe(this) { loading ->
            binding.swipeRefresh.isRefreshing = loading
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshTables()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_tables, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_dashboard -> {
                val intent = Intent(this, DashboardActivity::class.java).apply {
                    putExtra(DashboardActivity.EXTRA_WAITER_ID, waiterId)
                    putExtra(DashboardActivity.EXTRA_WAITER_PENALTY, waiterPenalty)
                }
                startActivity(intent)
                true
            }
            R.id.action_inventory -> {
                startActivity(Intent(this, InventoryActivity::class.java))
                true
            }
            R.id.action_schedule -> {
                startActivity(Intent(this, ScheduleActivity::class.java))
                true
            }
            R.id.action_logout -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    companion object {
        const val EXTRA_WAITER_ID = "extra_waiter_id"
        const val EXTRA_WAITER_NAME = "extra_waiter_name"
        const val EXTRA_WAITER_PENALTY = "extra_waiter_penalty"
    }
}
