package com.example.people_presentation.fragments.persondetailfragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.State
import com.example.people_domain.model.Person
import com.example.people_domain.usecase.GetPersonDetailUseCase
import com.example.people_domain.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class PersonDetailViewModel @Inject constructor(
    private val getPersonDetailUseCase: GetPersonDetailUseCase
) : ViewModel() {
    private val _personDetailState = MutableStateFlow<State<Person>>(State.Empty())
    val personDetailState: StateFlow<State<Person>> get() = _personDetailState

    fun getPersonDetails(personId: String) {
        getPersonDetailUseCase.execute(personId = personId).onEach { resource ->
            when (resource) {
                is Resource.Loading -> _personDetailState.value = State.Loading()
                is Resource.Success -> {
                    if (resource.data != null)
                        if (resource.data!!.name.isNotEmpty())
                            _personDetailState.value = State.Success(data = resource.data)
                        else
                            _personDetailState.value = State.Empty()
                    else
                        _personDetailState.value = State.Empty()
                }

                is Resource.Error -> _personDetailState.value =
                    State.Error(message = resource.message)
            }
        }.launchIn(viewModelScope)
    }
}