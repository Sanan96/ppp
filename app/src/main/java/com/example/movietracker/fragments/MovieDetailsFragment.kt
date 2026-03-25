package com.example.movietracker.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import com.example.movietracker.databinding.MovieDetailsBinding
import com.example.movietracker.presentation.MyViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MovieDetailsFragment : Fragment() {
    private val args: MovieDetailsFragmentArgs by navArgs()
    private val viewModel: MyViewModel by viewModels()
    private var _binding: MovieDetailsBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = MovieDetailsBinding.inflate(inflater, container, false)

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val info = args.taskId
        viewModel.getMoviewDetails(info)
        binding.backArrow.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.details.observe(viewLifecycleOwner) { movies ->
            binding.movieName.text = movies.title
            binding.genre.text = movies.genres.joinToString(", ") { it.name }
            binding.describtion.text = movies.overview
            binding.release.text = movies.releaseDate
            binding.duration.text = movies.runtime + " min"


            val imageUrl = "https://image.tmdb.org/t/p/w780${movies.posterPath}"
            val imageUrl2 = "https://image.tmdb.org/t/p/w780${movies.backdropPath}"

            binding.backgrMage.load(imageUrl2) {
                crossfade(true)
            }

            binding.mainMage.load(imageUrl) {
                crossfade(true)
            }
        }

        viewModel.details.observe(viewLifecycleOwner) { movieDetailsData ->
            binding.wishlist.setOnClickListener {
                viewModel.addToWatchList(movieDetailsData)
            }
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}