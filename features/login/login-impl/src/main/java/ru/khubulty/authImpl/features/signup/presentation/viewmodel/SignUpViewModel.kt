package ru.khubulty.authImpl.features.signup.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.khubulty.authImpl.features.signup.domain.usecase.SignUpUseCase
import ru.khubulty.authImpl.utils.InputValidator
import ru.khubulty.loginImpl.R
import ru.khubulty.mvi.BaseViewModel
import javax.inject.Inject

private const val MAX_INPUT_SIZE = 40
private val EMAIL_ERROR: Int = R.string.errors__invalid_mail
private val PASSWORD_ERROR = R.string.errors__invalid_password
private val CONF_PASS_ERROR = R.string.errors__invalid_password_do_not_match

private const val ERROR_TAG = "SignUpError"

@HiltViewModel
internal class SignUpViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase,
    private val validator: InputValidator
) :
    BaseViewModel<SignUpContract.State, SignUpContract.Effect, SignUpContract.Intent, SignUpContract.Route>(
        SignUpContract.State()
    ) {

    private val exceptionHandler: CoroutineExceptionHandler =
        CoroutineExceptionHandler { _, error ->
            Log.e(ERROR_TAG, error.stackTraceToString())
            postEffect(SignUpContract.Effect.ShowSnackBar("${error.message}"))
            updateState { it.copy(isLoading = false) }
        }

    override fun handleIntent(intent: SignUpContract.Intent) {
        when (intent) {
            is SignUpContract.Intent.SignUp -> handleSignUp()
            is SignUpContract.Intent.OnEmailInputChange -> handleOnEmailInputChange(intent.input)
            is SignUpContract.Intent.OnPassInputChange -> handleOnPassInputChange(intent.input)
            is SignUpContract.Intent.OnConfPassInputChange -> handleOnConfPassInputChange(intent.input)
            SignUpContract.Intent.OnLogInClick -> onRoute(SignUpContract.Route.LogIn)
            SignUpContract.Intent.OnBackClick -> onRoute(SignUpContract.Route.OnBack)
        }
    }

    private fun handleSignUp() {
            val uiState = state.value

            val isPasswordValid = validator.isValidPassword(uiState.password)
            val isEmailValid = validator.isValidEmail(uiState.email)
            val isConfirmPasswordValid = uiState.password == uiState.confirmPassword

            if (isEmailValid && isPasswordValid && isConfirmPasswordValid) {
                viewModelScope.launch(Dispatchers.IO + exceptionHandler) {
                    updateState { it.copy(isLoading = true) }
                    signUpUseCase(uiState.email, uiState.password)
                    withContext(Dispatchers.Main){
                        updateState { it.copy(isLoading = false) }
                    }
                }
            } else {
                updateState {
                    it.copy(
                        emailError = if (isEmailValid) null else EMAIL_ERROR,
                        passwordError = if (isPasswordValid) null else PASSWORD_ERROR,
                        confirmPasswordError = if (isConfirmPasswordValid) null else CONF_PASS_ERROR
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

    private fun handleOnConfPassInputChange(input: String) {
        updateState { state ->
            state.copy(confirmPassword = input.take(MAX_INPUT_SIZE), confirmPasswordError = null)
        }
    }
}