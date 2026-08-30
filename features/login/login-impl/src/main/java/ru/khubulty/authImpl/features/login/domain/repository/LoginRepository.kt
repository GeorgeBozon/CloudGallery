package ru.khubulty.authImpl.features.login.domain.repository

internal interface LoginRepository {
    suspend fun logIn(email: String, password: String)
}