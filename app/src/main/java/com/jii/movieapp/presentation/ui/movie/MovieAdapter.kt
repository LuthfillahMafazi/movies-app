package com.jii.movieapp.presentation.ui.movie

import android.R
import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.jii.movieapp.databinding.ItemMovieBinding
import com.jii.movieapp.domain.model.Movie

class MovieAdapter(val onSelected: (Movie) -> Unit): ListAdapter<Movie, MovieAdapter. ViewHolder>(COMPARATOR) {
    companion object {
        val COMPARATOR = object : DiffUtil.ItemCallback<Movie>() {
            override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: Movie,
                newItem: Movie
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    inner class ViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root) {
        @SuppressLint("SetTextI18n")
        fun bindView(data: Movie) {
            binding.apply {
                Glide.with(itemView.context).load(data.posterPath).placeholder(R.drawable.stat_notify_error).into(imgPoster)
                tvTitle.text = data.originalTitle
                tvRating.text = "⭐ ${data.voteAverage}"
                tvOverview.text = data.overview
                tvReleaseDate.text = data.releaseDate

                itemView.setOnClickListener {
                    onSelected.invoke(data)
                }
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }
}