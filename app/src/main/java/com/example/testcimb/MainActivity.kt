package com.example.testcimb

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.testcimb.data.models.UserModel
import com.example.testcimb.databinding.ActivityMainBinding
import com.example.testcimb.presentation.adapter.UserAdapter
import com.example.testcimb.presentation.viewmodel.UserViewModel
import com.example.testcimb.util.UiState
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels()
    private lateinit var userAdapter: UserAdapter

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeUsers()
        setupRetryButton()
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter()
        binding.rvMain.apply {
            adapter = userAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun observeUsers() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is UiState.Loading -> showLoading()
                    is UiState.Success -> showUsers(state.data)
                    is UiState.Error -> showError(state.message)
                }
            }
        }
    }

    private fun setupRetryButton() {
        binding.btnRetry.setOnClickListener {
            viewModel.retryLoadUsers()
        }
    }

    private fun showLoading() = with(binding) {
        pbMain.visibility = View.VISIBLE
        rvMain.visibility = View.GONE
        lnError.visibility = View.GONE
    }

    private fun showUsers(users: List<UserModel>) = with(binding) {
        pbMain.visibility = View.GONE
        rvMain.visibility = View.VISIBLE
        lnError.visibility = View.GONE

        userAdapter.submitList(users)
    }

    private fun showError(message: String) = with(binding) {
        pbMain.visibility = View.GONE
        rvMain.visibility = View.GONE
        lnError.visibility = View.VISIBLE

        tvError.text = message
    }
}
