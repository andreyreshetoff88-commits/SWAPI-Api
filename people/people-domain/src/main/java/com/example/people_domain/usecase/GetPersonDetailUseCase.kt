package com.example.people_domain.usecase

import com.example.people_domain.repository.PeopleRepository
import javax.inject.Inject

class GetPersonDetailUseCase @Inject constructor(private val peopleRepository: PeopleRepository) {
    fun execute(personId: String) = peopleRepository.getPersonDetails(personId = personId)
}