package com.jii.movieapp.presentation.ui.genre

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jii.movieapp.data.remote.response.GenreMovieItem
import com.jii.movieapp.databinding.ItemGenreBinding

class GenreAdapter(val onSelected: (GenreMovieItem) -> Unit) :
    ListAdapter<GenreMovieItem, GenreAdapter.ViewHolder>(COMPARATOR) {

    companion object {
        val COMPARATOR = object : DiffUtil.ItemCallback<GenreMovieItem>() {
            override fun areItemsTheSame(oldItem: GenreMovieItem, newItem: GenreMovieItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: GenreMovieItem,
                newItem: GenreMovieItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    inner class ViewHolder(val binding: ItemGenreBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bindView(data: GenreMovieItem) {
            binding.apply {
                tvGenre.text = data.name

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
        val binding = ItemGenreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindView(getItem(position))
    }
}