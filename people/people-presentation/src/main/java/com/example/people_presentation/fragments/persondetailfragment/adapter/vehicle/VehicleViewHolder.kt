package com.example.people_presentation.fragments.persondetailfragment.adapter.vehicle

import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Vehicles
import com.example.people_presentation.databinding.ItemVehicleBinding

class VehicleViewHolder(private val binding: ItemVehicleBinding) :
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
                binding.layoutVehicleDetails.isVisible = progress != 0f
                binding.layoutVehicleDetails.alpha = progress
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

    fun bind(vehicle: Vehicles) {
        binding.tvVehicleName.text = vehicle.name
        binding.tvModel.text = "Model: ${vehicle.model}"
        binding.tvManufacturer.text = "Manufacturer: ${vehicle.manufacturer}"
        binding.tvCost.text = "Cost: ${vehicle.costInCredits} credits"
        binding.tvVehicleClass.text = "Class: ${vehicle.vehicleClass}"
        binding.tvCrew.text = "Crew: ${vehicle.crew}"
        binding.tvPassengers.text = "Passengers: ${vehicle.passengers}"
    }
}