package com.example.people_domain.usecase

import com.example.people_domain.repository.PeopleRepository
import javax.inject.Inject

class GetPeopleUseCase @Inject constructor(private val peopleRepository: PeopleRepository){
    fun execute() = peopleRepository.getPagingPeople()
}