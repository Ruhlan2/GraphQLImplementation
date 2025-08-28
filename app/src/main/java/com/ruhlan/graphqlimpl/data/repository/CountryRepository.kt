package com.ruhlan.graphqlimpl.data.repository

import com.ruhlan.graphqlimpl.GetCountriesQuery

/**
 * Created on 25 Aug 2025,15:57
 * @author Ruhlan Usubov
 */
interface CountryRepository {
    suspend fun getCountries(): List<GetCountriesQuery.Country>?
}
