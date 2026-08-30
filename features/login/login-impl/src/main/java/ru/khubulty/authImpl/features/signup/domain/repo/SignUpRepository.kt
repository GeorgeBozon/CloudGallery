package ru.khubulty.authImpl.features.signup.domain.repo

import ru.khubulty.networkApi.domain.UserInfoDomain

internal interface SignUpRepository {
    suspend fun signUp(email: String, password: String): UserInfoDomain?
}