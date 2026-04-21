package com.example.people_presentation.fragments.persondetailfragment

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core.State
import com.example.core.base.BaseFragment
import com.example.people_domain.model.Starship
import com.example.people_domain.model.Vehicles
import com.example.people_presentation.R
import com.example.people_presentation.databinding.FragmentPersonDetailBinding
import com.example.people_presentation.fragments.persondetailfragment.adapter.film.FilmAdapter
import com.example.people_presentation.fragments.persondetailfragment.adapter.starship.StarshipAdapter
import com.example.people_presentation.fragments.persondetailfragment.adapter.vehicle.VehicleAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@AndroidEntryPoint
class PersonDetailFragment : BaseFragment<FragmentPersonDetailBinding>() {
    private val viewModel by viewModels<PersonDetailViewModel>()
    private val args: PersonDetailFragmentArgs by navArgs()
    private val filmAdapter by lazy(LazyThreadSafetyMode.NONE) {
        FilmAdapter()
    }
    private val vehicleAdapter by lazy(LazyThreadSafetyMode.NONE) {
        VehicleAdapter()
    }
    private val starshipAdapter by lazy(LazyThreadSafetyMode.NONE) {
        StarshipAdapter()
    }

    override fun inflaterViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentPersonDetailBinding.inflate(inflater, container, false)

    override fun initFields() {
        binding.layoutHomeworldDetails.visibility = View.GONE
        binding.ivExpandIcon.setImageResource(R.drawable.ic_expand_more)
        binding.rvFilms.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = filmAdapter
        }
        binding.rvVehicles.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = vehicleAdapter
        }
        binding.rvStarships.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = starshipAdapter
        }

        viewModel.getPersonDetails(personId = args.personId)
    }

    override fun initFlow() {
        viewModel.personDetailState.onEach { state ->
            when (state) {
                is State.Empty -> {
                    binding.progressBar.isVisible = false
                    binding.cardName.isVisible = false
                    binding.cardInfo.isVisible = false
                    binding.cardHomeworld.isVisible = false
                    binding.cardFilms.isVisible = false
                    binding.tvError.isVisible = true
                    binding.tvError.text = "Данные не найдены"
                }

                is State.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.cardName.isVisible = false
                    binding.cardInfo.isVisible = false
                    binding.cardHomeworld.isVisible = false
                    binding.tvError.isVisible = false
                    binding.cardFilms.isVisible = false
                }

                is State.Success -> {
                    binding.progressBar.isVisible = false
                    binding.cardName.isVisible = true
                    binding.cardInfo.isVisible = true
                    binding.cardHomeworld.isVisible = true
                    binding.tvError.isVisible = false
                    binding.cardFilms.isVisible = true

                    val person = state.data
                    if (person != null) {
                        filmAdapter.submitList(person.films)
                        showVehicles(person.vehicles)
                        showStarships(person.starships)
                        requireActivity().title = person.name
                        binding.tvName.text = person.name
                        binding.tvHeight.text = "${person.height} cm"
                        binding.tvMass.text = "${person.mass} kg"
                        binding.tvHairColor.text = person.hairColor
                        binding.tvSkinColor.text = person.skinColor
                        binding.tvEyeColor.text = person.eyeColor
                        binding.tvBirthYear.text = person.birthYear
                        binding.tvGender.text = person.gender
                        binding.tvHomeworldName.text = person.homeworld.name

                        person.homeworld.let { planet ->
                            binding.tvPlanetClimate.text = planet.climate
                            binding.tvPlanetTerrain.text = planet.terrain
                            binding.tvPlanetPopulation.text = planet.population
                            binding.tvPlanetDiameter.text = "${planet.diameter} km"
                        }
                        setupHomeworldExpandable()
                    }
                }

                is State.Error -> {
                    binding.progressBar.isVisible = false
                    binding.cardName.isVisible = false
                    binding.cardInfo.isVisible = false
                    binding.cardHomeworld.isVisible = false
                    binding.cardFilms.isVisible = false
                    binding.tvError.isVisible = true
                    binding.tvError.text = state.message ?: "Ошибка загрузки"
                }
            }
        }.launchIn(lifecycleScope)
    }

    private fun setupHomeworldExpandable() {
        var isExpanded = false

        binding.layoutHomeworldHeader.setOnClickListener {
            isExpanded = !isExpanded

            // Анимация иконки
            val expandIcon = if (isExpanded) {
                R.drawable.ic_expand_less
            } else {
                R.drawable.ic_expand_more
            }
            binding.ivExpandIcon.setImageResource(expandIcon)

            // Анимация раскрытия/скрытия
            if (isExpanded) {
                expandView(binding.layoutHomeworldDetails)
            } else {
                collapseView(binding.layoutHomeworldDetails)
            }
        }
    }

    private fun expandView(view: View) {
        view.apply {
            visibility = View.VISIBLE
            measure(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            val targetHeight = measuredHeight

            val animator = ValueAnimator.ofInt(0, targetHeight)
            animator.addUpdateListener {
                val value = it.animatedValue as Int
                layoutParams.height = value
                requestLayout()
            }
            animator.duration = 300
            animator.start()
        }
    }

    private fun collapseView(view: View) {
        val initialHeight = view.height

        val animator = ValueAnimator.ofInt(initialHeight, 0)
        animator.addUpdateListener {
            val value = it.animatedValue as Int
            view.layoutParams.height = value
            view.requestLayout()
        }
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                view.visibility = View.GONE
            }
        })
        animator.duration = 300
        animator.start()
    }

    private fun showVehicles(vehicles: List<Vehicles>) {
        if (vehicles.isNotEmpty()) {
            binding.cardVehicles.visibility = View.VISIBLE
            vehicleAdapter.submitList(vehicles)
        } else {
            binding.cardVehicles.visibility = View.GONE
        }
    }

    private fun showStarships(starships: List<Starship>) {
        if (starships.isNotEmpty()) {
            binding.cardStarships.visibility = View.VISIBLE
            starshipAdapter.submitList(starships)
        } else {
            binding.cardStarships.visibility = View.GONE
        }
    }
}