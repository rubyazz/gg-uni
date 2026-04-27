package com.example.gg.ui.dashboard

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.gg.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var viewModel: DashboardViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Заработок"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val waiterId = intent.getStringExtra(EXTRA_WAITER_ID) ?: ""
        val penalty = intent.getDoubleExtra(EXTRA_WAITER_PENALTY, 0.0)

        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]

        viewModel.salaryResult.observe(this) { result ->
            binding.tvTotalEarnings.text = String.format("%,.0f ₸", result.totalEarnings)
            binding.tvBaseCommission.text = String.format("%,.0f ₸", result.baseCommission)
            binding.tvBonuses.text = String.format("%,.0f ₸", result.bonusTotal)
            binding.tvPenalties.text = String.format("-%,.0f ₸", result.penalties)
            binding.tvOrdersCount.text = result.ordersProcessed.toString()
            binding.tvBonusOrdersCount.text = result.bonusOrdersCount.toString()
        }

        viewModel.isLoading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.loadDashboard(waiterId, penalty)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_WAITER_ID = "extra_waiter_id"
        const val EXTRA_WAITER_PENALTY = "extra_waiter_penalty"
    }
}
