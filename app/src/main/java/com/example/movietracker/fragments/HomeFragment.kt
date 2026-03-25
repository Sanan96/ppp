package com.example.movietracker.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movietracker.R
import com.example.movietracker.adapters.PopularMoviesAdapter
import com.example.movietracker.databinding.FragmentHomeBinding
import com.example.movietracker.databinding.ItemLayoutBinding
import com.example.movietracker.presentation.MyViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private lateinit var adapter: PopularMoviesAdapter
    private val viewModel: MyViewModel by viewModels()
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PopularMoviesAdapter { moveId ->
            val info = HomeFragmentDirections.actionToDetailsFragment(moveId)
            findNavController().navigate(info)
        }
        binding.rv.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.rv.adapter = adapter


        viewModel.model.observe(viewLifecycleOwner) { movies ->
            adapter.submitList(movies)
        }

        viewModel.getPopularMovies()

        binding.editTextText.addTextChangedListener { text ->
            val query = text.toString()
            if (query.isNotEmpty()) {
                viewModel.searchMovie(query)
            } else {
                viewModel.getPopularMovies()
            }

        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}