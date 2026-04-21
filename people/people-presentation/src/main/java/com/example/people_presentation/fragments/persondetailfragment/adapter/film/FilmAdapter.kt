package com.example.people_presentation.fragments.persondetailfragment.adapter.film

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Film
import com.example.people_presentation.databinding.ItemFilmBinding

class FilmAdapter : RecyclerView.Adapter<FilmViewHolder>() {
    private var films: List<Film> = emptyList()

    fun submitList(list: List<Film>) {
        films = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ) = FilmViewHolder(
        binding = ItemFilmBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
    )

    override fun onBindViewHolder(
        holder: FilmViewHolder,
        position: Int
    ) {
        holder.bind(films[position])
    }

    override fun getItemCount() = films.size
}