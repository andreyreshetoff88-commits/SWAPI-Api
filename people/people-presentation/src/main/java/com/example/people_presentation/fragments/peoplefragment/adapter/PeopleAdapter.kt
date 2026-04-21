package com.example.people_presentation.fragments.peoplefragment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import com.example.people_domain.model.PersonForPager
import com.example.people_presentation.databinding.PersonItemBinding

class PeopleAdapter(
    private val onItemClick: (String) -> Unit
) : PagingDataAdapter<PersonForPager, PeopleViewHolder>(DIFF_CALLBACK) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeopleViewHolder {
        val binding = PersonItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PeopleViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: PeopleViewHolder, position: Int) {
        val person = getItem(position)
        if (person != null) {
            holder.bind(person)
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<PersonForPager>() {
            override fun areItemsTheSame(
                oldItem: PersonForPager,
                newItem: PersonForPager
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: PersonForPager,
                newItem: PersonForPager
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}