package com.ruhlan.graphqlimpl.data.repository

import com.apollographql.apollo.ApolloClient
import com.ruhlan.graphqlimpl.GetCountriesQuery
import jakarta.inject.Inject

/**
 * Created on 26 Aug 2025,10:18
 * @author Ruhlan Usubov
 */
class CountryRepositoryImpl @Inject constructor(
    private val apolloClient: ApolloClient
): CountryRepository {
    override suspend fun getCountries(): List<GetCountriesQuery.Country>?
        = apolloClient.query(GetCountriesQuery()).execute().data?.countries
}