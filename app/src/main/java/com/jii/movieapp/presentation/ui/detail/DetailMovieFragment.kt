package com.jii.movieapp.presentation.ui.detail

import android.R
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.jii.movieapp.data.remote.response.MovieVideoItem
import com.jii.movieapp.databinding.FragmentDetailMovieBinding
import com.jii.movieapp.domain.model.MovieDetail
import com.jii.movieapp.presentation.viewmodel.MovieDetailViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import androidx.core.net.toUri

@AndroidEntryPoint
class DetailMovieFragment : Fragment() {
    private var _binding: FragmentDetailMovieBinding? = null
    private val binding get() = _binding

    private val adapter: ReviewAdapter by lazy { ReviewAdapter() }

    private val viewModel: MovieDetailViewModel by viewModels()
    private val args by navArgs<DetailMovieFragmentArgs>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDetailMovieBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.i("TAG", "onViewCreated: ${args.movieId}")
        viewModel.loadDetailMovie(args.movieId)
        viewModel.loadMovieVideo(args.movieId)
        observeUiState()
        initScrollPaginate()
        setupAdapter()

    }

    private fun initScrollPaginate() {
        binding?.nestedScrollView?.setOnScrollChangeListener { _, _, scrollY, _, oldScrollY ->
            if (scrollY <= oldScrollY) return@setOnScrollChangeListener
            val nestedScrollView = binding?.nestedScrollView ?: return@setOnScrollChangeListener
            val threshold = 300
            if (scrollY >= (nestedScrollView.getChildAt(0).measuredHeight - nestedScrollView.measuredHeight - threshold)) {
                viewModel.loadMovieReviews(args.movieId)
            }
        }
    }

    private fun setupAdapter() {
        binding?.apply {
            rvReviews.layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            rvReviews.adapter = adapter
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                viewModel.detailUiState.collect { state ->
                    initView(state.detailData)
                    initTrailerView(state.videoData)
                    adapter.submitList(state.reviewData?.results)

                    if (state.reviewData?.results?.isEmpty() == true) {
                        binding?.tvEmptyReviewTitle?.visibility = View.VISIBLE
                    }

                    state.error?.let {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun initTrailerView(videoData: MovieVideoItem?) {
        val videoKey = videoData?.key ?: return
        binding?.apply {
            val thumbnailUrl = "https://img.youtube.com/vi/$videoKey/0.jpg"

            Glide.with(requireContext())
                .load(thumbnailUrl)
                .into(imgTrailerThumbnail)

            layoutTrailer.setOnClickListener {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    "https://www.youtube.com/watch?v=$videoKey".toUri()
                )

                startActivity(intent)
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initView(detailData: MovieDetail?) {
        binding?.apply {
            Glide.with(requireContext()).load(detailData?.backdropPath).placeholder(R.drawable.stat_notify_error).into(imgBackdrop)
            Glide.with(requireContext()).load(detailData?.posterPath).placeholder(R.drawable.stat_notify_error).into(imgPoster)

            tvTitle.text = detailData?.originalTitle
            tvTagline.text = detailData?.tagline
            tvRating.text = "⭐ ${detailData?.voteAverage}"
            tvReleaseDate.text = detailData?.releaseDate
            tvRuntime.text = detailData?.runtime
            tvOverview.text = detailData?.overview
            tvGenres.text = detailData?.genres

        }
    }
}