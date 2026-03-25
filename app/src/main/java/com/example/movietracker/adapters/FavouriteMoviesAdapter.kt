package com.example.movietracker.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.movietracker.databinding.FragmentFavouritesBinding
import com.example.movietracker.databinding.WatchListItemBinding
import com.example.movietracker.domain.MovieDetailsData

class FavouriteMoviesAdapter :
    ListAdapter<MovieDetailsData, FavouriteMoviesAdapter.ViewHolder>(MyDiffutil()) {

    class ViewHolder(val binding: WatchListItemBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavouriteMoviesAdapter.ViewHolder {
        val binding =
            WatchListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FavouriteMoviesAdapter.ViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.binding.movieName.text = item.title
        holder.binding.genre.text = item.genres.joinToString(", ") { it.name }
        holder.binding.releaseDate.text = item.releaseDate
        holder.binding.duration.text = item.runtime + " min"
        val ImageUrl = "https://image.tmdb.org/t/p/w780${item.posterPath}"

        holder.binding.ProfilePict.load(ImageUrl){
            crossfade(true)
        }

    }

    class MyDiffutil: DiffUtil.ItemCallback<MovieDetailsData>() {
        override fun areItemsTheSame(
            oldItem: MovieDetailsData,
            newItem: MovieDetailsData
        ): Boolean {
            return  oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: MovieDetailsData,
            newItem: MovieDetailsData
        ): Boolean {
            return  oldItem == newItem
        }
    }
}