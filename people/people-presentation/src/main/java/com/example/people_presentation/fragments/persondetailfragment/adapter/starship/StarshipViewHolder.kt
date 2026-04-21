package com.example.people_presentation.fragments.persondetailfragment.adapter.starship

import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Starship
import com.example.people_presentation.databinding.ItemStarshipBinding

class StarshipViewHolder(private val binding: ItemStarshipBinding) :
    RecyclerView.ViewHolder(binding.root) {
    init {
        binding.motionLayout.addTransitionListener(object : MotionLayout.TransitionListener {
            override fun onTransitionStarted(
                motionLayout: MotionLayout?,
                startId: Int,
                endId: Int
            ) {
            }

            override fun onTransitionChange(
                motionLayout: MotionLayout?,
                startId: Int,
                endId: Int,
                progress: Float
            ) {
                binding.layoutStarshipDetails.isVisible = progress != 0f
                binding.layoutStarshipDetails.alpha = progress
            }

            override fun onTransitionCompleted(
                motionLayout: MotionLayout?,
                currentId: Int
            ) {
            }

            override fun onTransitionTrigger(
                motionLayout: MotionLayout?,
                triggerId: Int,
                positive: Boolean,
                progress: Float
            ) {
            }
        })
    }

    fun bind(starship: Starship) {
        binding.tvStarshipName.text = starship.name
        binding.tvModel.text = "Model: ${starship.model}"
        binding.tvManufacturer.text = "Manufacturer: ${starship.manufacturer}"
        binding.tvCost.text = "Cost: ${starship.costInCredits} credits"
        binding.tvStarshipClass.text = "Class: ${starship.starshipClass}"
        binding.tvHyperdrive.text = "Hyperdrive: ${starship.hyperdriveRating}"
        binding.tvCrew.text = "Crew: ${starship.crew}"
    }
}