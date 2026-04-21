package com.example.people_presentation.fragments.persondetailfragment.adapter.vehicle

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Vehicles
import com.example.people_presentation.databinding.ItemVehicleBinding

class VehicleAdapter : RecyclerView.Adapter<VehicleViewHolder>() {
    private var vehicles: List<Vehicles> = emptyList()

    fun submitList(list: List<Vehicles>) {
        vehicles = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ) = VehicleViewHolder(
        binding = ItemVehicleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
    )

    override fun onBindViewHolder(
        holder: VehicleViewHolder,
        position: Int
    ) {
        holder.bind(vehicles[position])
    }

    override fun getItemCount() = vehicles.size
}