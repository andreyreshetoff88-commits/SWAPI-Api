package com.example.people_presentation.fragments.peoplefragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.core.State
import com.example.people_domain.model.Person
import com.example.people_domain.model.PersonForPager
import com.example.people_domain.usecase.GetPeopleUseCase
import com.example.people_domain.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PeopleViewModel @Inject constructor(private val getPeopleUseCase: GetPeopleUseCase) :
    ViewModel() {
    val peoplePagingFlow: Flow<PagingData<PersonForPager>> = getPeopleUseCase.execute()
        .cachedIn(viewModelScope)
}