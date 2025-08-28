package com.ruhlan.graphqlimpl.di

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.okHttpClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Singleton

/**
 * Created on 25 Aug 2025,15:36
 * @author Ruhlan Usubov
 */

@[Module InstallIn(SingletonComponent::class)]
object NetworkModule {
    @[Singleton Provides]
    fun createApolloInstance(okHttpClient: OkHttpClient) = ApolloClient.Builder()
            .serverUrl("https://countries.trevorblades.com/graphql")
            .okHttpClient(okHttpClient)
            .build()

    @[Singleton Provides]
    fun createOkHttpInstance(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }
}
