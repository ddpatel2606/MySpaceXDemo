package com.mindera.rocketscience.di

import com.mindera.rocketscience.feature_spacex.data.repositoryImpl.SpaceXRepositoryImpl
import com.mindera.rocketscience.feature_spacex.domain.repository.SpaceXRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindSpaceXRepository(repository: SpaceXRepositoryImpl): SpaceXRepository
}