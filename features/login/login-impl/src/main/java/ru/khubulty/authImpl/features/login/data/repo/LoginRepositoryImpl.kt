package ru.khubulty.authImpl.features.login.data.repo

import ru.khubulty.authImpl.features.login.domain.repository.LoginRepository
import ru.khubulty.networkApi.data.AuthApi
import javax.inject.Inject

internal class LoginRepositoryImpl @Inject constructor(private val api: AuthApi) : LoginRepository {
    override suspend fun logIn(email: String, password: String) {
        api.logIn(email, password)
    }

}