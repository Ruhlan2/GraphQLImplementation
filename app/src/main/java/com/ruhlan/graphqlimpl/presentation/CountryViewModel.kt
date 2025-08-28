package com.ruhlan.graphqlimpl.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ruhlan.graphqlimpl.GetCountriesQuery
import com.ruhlan.graphqlimpl.data.repository.CountryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class CountryViewModel @Inject constructor(
    private val countryRepository: CountryRepository
) : ViewModel() {
    private val mCountryResult = MutableStateFlow<List<GetCountriesQuery.Country>>(emptyList())
    val countryResult: StateFlow<List<GetCountriesQuery.Country>> = mCountryResult.onStart {
        mCountryResult.emit(countryRepository.getCountries() ?: emptyList())
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
}
