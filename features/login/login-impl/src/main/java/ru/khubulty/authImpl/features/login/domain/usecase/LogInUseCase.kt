package ru.khubulty.authImpl.features.login.domain.usecase

import ru.khubulty.authImpl.features.login.domain.repository.LoginRepository
import javax.inject.Inject

internal class LogInUseCase @Inject constructor(private val repo: LoginRepository) {

    suspend operator fun invoke(email: String, password: String) {
        repo.logIn(email, password)
    }
}
