package com.example.people_presentation.fragments.peoplefragment

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import com.example.core.State
import com.example.core.base.BaseFragment
import com.example.people_domain.model.Person
import com.example.people_presentation.R
import com.example.people_presentation.databinding.FragmentPeopleBinding
import com.example.people_presentation.fragments.peoplefragment.adapter.PeopleAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PeopleFragment : BaseFragment<FragmentPeopleBinding>() {
    private val viewModel by viewModels<PeopleViewModel>()
    private val adapter by lazy(LazyThreadSafetyMode.NONE) {
        PeopleAdapter(this::onItemClick)
    }

    override fun inflaterViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentPeopleBinding.inflate(inflater, container, false)

    override fun initFields() {
        requireActivity().title = "Star Wars Characters"
        initRecycler()
    }

    override fun initFlow() {
        lifecycleScope.launch {
            viewModel.peoplePagingFlow.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }

        adapter.addLoadStateListener { loadState ->
            val isLoading = loadState.refresh is LoadState.Loading
            val isError = loadState.refresh is LoadState.Error

            binding.progressBar.isVisible = isLoading || adapter.itemCount == 0
            binding.tvDataNotFound.isVisible = !isLoading && isError

            if (isError) {
                val error = loadState.refresh as LoadState.Error
                Toast.makeText(requireContext(), error.error.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initRecycler() {
        binding.rvPeople.adapter = adapter
    }

    private fun onItemClick(personId: String) {
        findNavController().navigate(
            PeopleFragmentDirections.actionPeopleFragmentToPersonDetailFragment(
                personId = personId
            )
        )
    }
}