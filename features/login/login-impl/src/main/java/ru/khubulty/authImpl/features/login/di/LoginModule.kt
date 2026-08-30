package ru.khubulty.authImpl.features.login.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import ru.khubulty.authImpl.features.login.data.repo.LoginRepositoryImpl
import ru.khubulty.authImpl.features.login.domain.repository.LoginRepository
import ru.khubulty.authImpl.features.login.domain.usecase.LogInUseCase

@Module
@InstallIn(ViewModelComponent::class)
internal interface LoginModule {

    @Binds
    @ViewModelScoped
    fun bindLoginRepository(loginRepository: LoginRepositoryImpl): LoginRepository

    companion object {

        @Provides
        @ViewModelScoped
        fun provideLoginUseCase(loginRepository: LoginRepository): LogInUseCase {
            return LogInUseCase(loginRepository)
        }
    }
}