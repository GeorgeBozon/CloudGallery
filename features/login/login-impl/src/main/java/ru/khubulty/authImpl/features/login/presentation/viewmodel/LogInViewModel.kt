package ru.khubulty.authImpl.features.login.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import ru.khubulty.authImpl.features.login.domain.usecase.LogInUseCase
import ru.khubulty.authImpl.utils.InputValidator
import ru.khubulty.loginImpl.R
import ru.khubulty.mvi.BaseViewModel
import javax.inject.Inject

private const val MAX_INPUT_SIZE = 40
private val EMAIL_ERROR: Int = R.string.errors__invalid_mail
private val PASSWORD_ERROR = R.string.errors__invalid_password

@HiltViewModel
internal class LogInViewModel @Inject constructor(
    private val validator: InputValidator,
    private val loginUseCase: LogInUseCase
) :
    BaseViewModel<LoginContract.State, LoginContract.Effect, LoginContract.Intent, LoginContract.Route>(
        LoginContract.State()
    ) {
    private val exceptionHandler: CoroutineExceptionHandler =
        CoroutineExceptionHandler { _, error ->
            postEffect(LoginContract.Effect.ShowSnackBar("${error.message}"))
            updateState { it.copy(isLoading = false) }
        }

    override fun handleIntent(intent: LoginContract.Intent) {
        when (intent) {
            LoginContract.Intent.OnBackClick -> onRoute(LoginContract.Route.OnBack)
            LoginContract.Intent.OnSignUpClick -> onRoute(LoginContract.Route.SignUp)
            is LoginContract.Intent.OnPassInputChange -> handleOnPassInputChange(intent.input)
            is LoginContract.Intent.OnEmailInputChange -> handleOnEmailInputChange(intent.input)
            is LoginContract.Intent.LogIn -> handleLogIn()
        }
    }

    private fun handleLogIn() {
        val uiState = state.value

        val isPasswordValid = validator.isValidPassword(uiState.password)
        val isEmailValid = validator.isValidEmail(uiState.email)

        if (isEmailValid && isPasswordValid) {
            viewModelScope.launch(Dispatchers.IO + exceptionHandler) {
                updateState { it.copy(isLoading = true) }
                loginUseCase(uiState.email, uiState.password)
                updateState { it.copy(isLoading = false) }
            }
        } else {
            updateState { state ->
                state.copy(
                    emailError = if (isEmailValid) null else EMAIL_ERROR,
                    passwordError = if (isPasswordValid) null else PASSWORD_ERROR,
                )
            }
        }
    }

    private fun handleOnEmailInputChange(input: String) {
        updateState { state ->
            state.copy(email = input.take(MAX_INPUT_SIZE), emailError = null)
        }
    }

    private fun handleOnPassInputChange(input: String) {
        updateState { state ->
            state.copy(password = input.take(MAX_INPUT_SIZE), passwordError = null)
        }
    }
}
