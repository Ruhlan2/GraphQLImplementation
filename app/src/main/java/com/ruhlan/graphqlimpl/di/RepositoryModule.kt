package com.ruhlan.graphqlimpl.di

import com.ruhlan.graphqlimpl.data.repository.CountryRepository
import com.ruhlan.graphqlimpl.data.repository.CountryRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created on 25 Aug 2025,15:55
 * @author Ruhlan Usubov
 */
@[Module InstallIn(SingletonComponent::class)]
abstract class RepositoryModule {
    @[Binds Singleton]
    abstract fun createCountryRepository(impl: CountryRepositoryImpl): CountryRepository
}