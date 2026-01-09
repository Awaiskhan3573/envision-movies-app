package com.example.envisionmoviesapp.presentation.movie_list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.envisionmoviesapp.R
import com.example.envisionmoviesapp.databinding.ItemMovieBinding
import com.example.envisionmoviesapp.domain.model.Movie

class MovieAdapter(
    private val onItemClick: (Movie) -> Unit,
    private val onFavoriteClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieVH>(Diff()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieVH {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieVH(binding)
    }

    override fun onBindViewHolder(holder: MovieVH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MovieVH(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.txtTitle.text = movie.title
            binding.txtYear.text = movie.releaseYear


            binding.imgPoster.load(movie.image) {
                // You can add optional transformations here
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background) // Optional: show a placeholder while loading
                error(R.drawable.ic_launcher_background) // Optional: show an error image if loading fails
            }

            binding.imgFavorite.setImageResource(
                if (movie.isFavorite)
                    R.drawable.ic_fav_fill
                else
                    R.drawable.baseline_favorite_border_24
            )

            binding.root.setOnClickListener { onItemClick(movie) }
            binding.imgFavorite.setOnClickListener {
                onFavoriteClick(movie)
            }
        }
    }

    class Diff : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(o: Movie, n: Movie) = o.id == n.id
        override fun areContentsTheSame(o: Movie, n: Movie) = o == n
    }
}