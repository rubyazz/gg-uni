package com.example.gg.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.gg.databinding.ActivityLoginBinding
import com.example.gg.ui.tables.TablesActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    val intent = Intent(this, TablesActivity::class.java).apply {
                        putExtra(TablesActivity.EXTRA_WAITER_ID, state.waiter.id)
                        putExtra(TablesActivity.EXTRA_WAITER_NAME, state.waiter.name)
                        putExtra(TablesActivity.EXTRA_WAITER_PENALTY, state.waiter.penalty)
                    }
                    startActivity(intent)
                    finish()
                }
                is LoginState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnLogin.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            val waiterId = binding.etWaiterId.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            viewModel.login(waiterId, password)
        }
    }
}
