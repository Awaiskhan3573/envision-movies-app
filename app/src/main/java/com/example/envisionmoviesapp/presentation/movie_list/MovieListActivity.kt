package com.example.envisionmoviesapp.presentation.movie_list

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.envisionmoviesapp.R
import com.example.envisionmoviesapp.databinding.ActivityMovieListBinding
import com.example.envisionmoviesapp.presentation.common.UiState
import com.example.envisionmoviesapp.presentation.movie_detail.MovieDetailScreen
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MovieListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieListBinding
    private val viewModel: MovieListViewModel by viewModels()
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMovieListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adapter = MovieAdapter(
            onItemClick = {
                startActivity(
                    Intent(this, MovieDetailScreen::class.java)
                        .putExtra("movie", it)
                )
            },
            onFavoriteClick = { viewModel.toggleFavorite(it) }
        )
        //binding.recyclerView.layoutManager = LinearLayoutManager(this@MovieListActivity)
        binding.recyclerView.layoutManager = GridLayoutManager(this@MovieListActivity, 3)
        binding.recyclerView.adapter = adapter

        binding.spinnerFilter.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>, view: View, pos: Int, id: Long
                ) {
                    viewModel.setFilter(pos == 1)
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    // Set default visibility
                    binding.progressBar.visibility = View.GONE
                    binding.btnRetry.visibility = View.GONE
                    binding.recyclerView.visibility = View.GONE

                    when (state) {
                        UiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                        }

                        is UiState.Success -> {
                            binding.recyclerView.visibility = View.VISIBLE
                            adapter.submitList(state.data)
                        }

                        is UiState.Error -> {
                            binding.btnRetry.visibility = View.VISIBLE
                            Toast.makeText(this@MovieListActivity, state.message, Toast.LENGTH_LONG)
                                .show()
                        }
                    }
                }
            }
        }
        binding.btnRetry.setOnClickListener {
            // Re-trigger the data load by resetting the filter state
            viewModel.setFilter(binding.spinnerFilter.selectedItemPosition == 1)
        }

        /* lifecycleScope.launchWhenStarted {
             viewModel.state.collect { state ->
                 when (state) {
                     UiState.Loading -> {
                         binding.progressBar.visibility = View.VISIBLE
                         binding.btnRetry.visibility = View.GONE
                     }
                     is UiState.Success -> {
                         binding.progressBar.visibility = View.GONE
                         adapter.submitList(state.data)
                     }
                     is UiState.Error -> {
                         binding.progressBar.visibility = View.GONE
                         binding.btnRetry.visibility = View.VISIBLE
                     }
                 }
             }
         }

         binding.btnRetry.setOnClickListener { viewModel.loadMovies() }
         viewModel.loadMovies()
     }*/
    }

}