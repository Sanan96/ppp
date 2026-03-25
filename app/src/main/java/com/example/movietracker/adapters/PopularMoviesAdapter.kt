package com.example.movietracker.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.movietracker.databinding.ItemLayoutBinding
import com.example.movietracker.domain.Movie
import javax.inject.Inject

class PopularMoviesAdapter @Inject constructor(private val onItemClick: (Int) -> Unit) :
    ListAdapter<Movie, PopularMoviesAdapter.ViewHolder>(MyDiffUtil) {

    class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root) {

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PopularMoviesAdapter.ViewHolder {
        val binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularMoviesAdapter.ViewHolder, position: Int) {
        val item = getItem(position)
        holder.binding.movieName.text = item.title
        val imageUrl = "https://image.tmdb.org/t/p/w780${item.posterPath}"



        holder.binding.imageView.load(imageUrl) {
            crossfade(true)
        }

        holder.binding.layout.setOnClickListener{
            onItemClick(item.id)
        }

    }

    object MyDiffUtil : DiffUtil.ItemCallback<Movie>() {


        override fun areItemsTheSame(
            oldItem: Movie,
            newItem: Movie
        ): Boolean {
            return oldItem.id == newItem.id
        }

        @SuppressLint("DiffUtilEquals")
        override fun areContentsTheSame(
            oldItem: Movie,
            newItem: Movie
        ): Boolean {
            return oldItem == newItem
        }

    }

}