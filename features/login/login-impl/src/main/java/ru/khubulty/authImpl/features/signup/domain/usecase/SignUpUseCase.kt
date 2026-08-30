package ru.khubulty.authImpl.features.signup.domain.usecase

import ru.khubulty.authImpl.features.signup.domain.repo.SignUpRepository
import ru.khubulty.networkApi.domain.UserInfoDomain

internal class SignUpUseCase(private val signUpRepository: SignUpRepository) {
    suspend operator fun invoke(email: String, password: String): UserInfoDomain? =
        signUpRepository.signUp(email, password)

}