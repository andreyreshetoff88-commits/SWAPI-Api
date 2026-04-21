package com.example.people_domain.repository

import androidx.paging.PagingData
import com.example.people_domain.model.Person
import com.example.people_domain.model.PersonForPager
import com.example.people_domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PeopleRepository {
    fun getPagingPeople(): Flow<PagingData<PersonForPager>>
    fun getPersonDetails(personId: String): Flow<Resource<Person>>
}