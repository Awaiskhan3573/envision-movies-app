package com.example.envisionmoviesapp.presentation.movie_detail

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import com.example.envisionmoviesapp.R
import com.example.envisionmoviesapp.databinding.ActivityMovieDetailScreenBinding
import com.example.envisionmoviesapp.domain.model.Movie

class MovieDetailScreen : AppCompatActivity() {
    private lateinit var binding: ActivityMovieDetailScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMovieDetailScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val movie = intent.getParcelableExtra<Movie>("movie")!!

        binding.apply {
            txtTitle.text = movie.title
            txtYear.text = movie.releaseYear
            txtDescription.text = movie.description

            imgPoster.load(movie.image) {
                // You can add optional transformations here
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background) // Optional: show a placeholder while loading
                error(R.drawable.ic_launcher_background) // Optional: show an error image if loading fails
            }
        }

    }
}