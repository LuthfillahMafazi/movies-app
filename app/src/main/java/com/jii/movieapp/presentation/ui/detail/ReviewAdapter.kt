package com.jii.movieapp.presentation.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.jii.movieapp.data.remote.response.MovieReviewItem
import com.jii.movieapp.databinding.ItemReviewBinding

class ReviewAdapter() : ListAdapter<MovieReviewItem, ReviewAdapter.ViewHolder>(COMPARATOR) {

    companion object {
        val COMPARATOR = object : DiffUtil.ItemCallback<MovieReviewItem>() {
            override fun areItemsTheSame(
                oldItem: MovieReviewItem,
                newItem: MovieReviewItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: MovieReviewItem,
                newItem: MovieReviewItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    inner class ViewHolder(val binding: ItemReviewBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bindView(data: MovieReviewItem) {
            binding.apply {
                tvAuthor.text = data.author
                tvReviewContent.text = data.content
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemReviewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bindView(getItem(position))
    }
}