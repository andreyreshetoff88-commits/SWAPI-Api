package com.example.people_presentation.fragments.peoplefragment.adapter

import android.annotation.SuppressLint
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.PersonForPager
import com.example.people_presentation.databinding.PersonItemBinding

class PeopleViewHolder(
    private val binding: PersonItemBinding,
    private val onItemClick: (String) -> Unit
) :
    RecyclerView.ViewHolder(binding.root) {
    @SuppressLint("SetTextI18n")
    fun bind(person: PersonForPager) = with(binding) {
        tvCharacterName.text = person.name
        tvCharacterInfo.text = "Height: ${person.height} cm," +
                " Mass: ${person.mass} kg," +
                " Hair: ${person.hairColor}," +
                " Eyes: ${person.eyeColor}"
        itemView.setOnClickListener {
            onItemClick(person.id)
        }
    }
}