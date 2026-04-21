package com.example.people_presentation.fragments.persondetailfragment.adapter.starship

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Starship
import com.example.people_presentation.databinding.ItemStarshipBinding

class StarshipAdapter : RecyclerView.Adapter<StarshipViewHolder>() {
    private var starships: List<Starship> = emptyList()

    fun submitList(list: List<Starship>) {
        starships = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ) = StarshipViewHolder(
        binding = ItemStarshipBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
    )

    override fun onBindViewHolder(
        holder: StarshipViewHolder,
        position: Int
    ) {
        holder.bind(starships[position])
    }

    override fun getItemCount() = starships.size
}