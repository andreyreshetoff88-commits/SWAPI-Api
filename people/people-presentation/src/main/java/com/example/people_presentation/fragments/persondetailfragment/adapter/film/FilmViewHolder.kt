package com.example.people_presentation.fragments.persondetailfragment.adapter.film

import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.example.people_domain.model.Film
import com.example.people_presentation.databinding.ItemFilmBinding

class FilmViewHolder(private val binding: ItemFilmBinding) : RecyclerView.ViewHolder(binding.root) {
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
                binding.layoutFilmDetails.isVisible = progress != 0f
                binding.layoutFilmDetails.alpha = progress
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

    fun bind(film: Film) {
        binding.tvFilmTitle.text = film.title
        binding.tvEpisodeId.text = "Episode: ${film.episodeId}"
        binding.tvDirector.text = "Director: ${film.director}"
        binding.tvProducer.text = "Producer: ${film.producer}"
        binding.tvReleaseDate.text = "Release date: ${film.releaseDate}"
        binding.tvOpeningCrawl.text = film.openingCrawl
    }
}