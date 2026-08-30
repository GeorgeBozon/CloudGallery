package ru.khubulty.authImpl.features.signup.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import ru.khubulty.authImpl.features.signup.presentation.viewmodel.SignUpContract
import ru.khubulty.authImpl.features.signup.presentation.viewmodel.SignUpViewModel
import ru.khubulty.loginImpl.R
import ru.khubulty.ui.R.drawable.ic_cloud
import ru.khubulty.ui.colors.OceanColor
import ru.khubulty.ui.textFields.CloudTextField

@Composable
internal fun SignUpScreen(onRoute: (SignUpContract.Route) -> Unit) {
    val viewModel = hiltViewModel<SignUpViewModel>()
    val snackBarHostState = remember { SnackbarHostState() }
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.route.collectLatest {
            onRoute(it)
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.effects.collectLatest { effect ->
            when (effect) {
                is SignUpContract.Effect.ShowSnackBar -> snackBarHostState.showSnackbar(
                    message = effect.message,
                    duration = SnackbarDuration.Short
                )
            }
        }
    }

    SignUpContentLayout(snackBarHostState, uiState, viewModel::handleIntent)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SignUpContentLayout(
    snackBarHostState: SnackbarHostState,
    uiState: SignUpContract.State,
    postIntent: (SignUpContract.Intent) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier.systemBarsPadding()
            )
        },
        topBar = {
            TopAppBar(title = {}, navigationIcon = {
                Image(
                    modifier = Modifier.clickable { postIntent(SignUpContract.Intent.OnBackClick) },
                    contentDescription = null,
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack
                )
            })
        }) { paddingValues ->
        Content(
            uiState = uiState,
            modifier = Modifier.padding(paddingValues),
            postIntent = postIntent
        )
    }
}

@Composable
private fun Content(
    uiState: SignUpContract.State,
    modifier: Modifier = Modifier,
    postIntent: (SignUpContract.Intent) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Image(
            painter = painterResource(ic_cloud),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(100.dp)
        )
        Text(
            text = stringResource(R.string.sign_up__title_create),
            modifier = Modifier
                .padding(top = 20.dp)
                .align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = stringResource(R.string.sign_up__desc_create),
            modifier = Modifier
                .padding(top = 12.dp)
                .align(Alignment.CenterHorizontally),
            style = MaterialTheme.typography.bodySmall
        )
        CloudTextField(
            isEnabled = !uiState.isLoading,
            isError = uiState.emailError != null,
            supportingText = uiState.emailError?.let { stringResource(it) },
            value = uiState.email,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, top = 30.dp, end = 24.dp),
            onValueChange = { email -> postIntent(SignUpContract.Intent.OnEmailInputChange(email)) },
            placeholder = stringResource(R.string.email)
        )
        CloudTextField(
            isEnabled = !uiState.isLoading,
            isError = uiState.passwordError != null,
            supportingText = uiState.passwordError?.let { stringResource(it) },
            value = uiState.password,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, top = 12.dp, end = 24.dp),
            isForPassword = true,
            onValueChange = { password ->
                postIntent(
                    SignUpContract.Intent.OnPassInputChange(
                        password
                    )
                )
            },
            placeholder = stringResource(R.string.password)
        )

        CloudTextField(
            isEnabled = !uiState.isLoading,
            isError = uiState.confirmPasswordError != null,
            supportingText = uiState.confirmPasswordError?.let { stringResource(it) },
            value = uiState.confirmPassword,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, top = 12.dp, end = 24.dp),
            isForPassword = true,
            onValueChange = { confPass ->
                postIntent(
                    SignUpContract.Intent.OnConfPassInputChange(
                        confPass
                    )
                )
            },
            placeholder = stringResource(R.string.sign_up__confirm)
        )


        ElevatedButton(
            elevation = ButtonDefaults.elevatedButtonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 12.dp
            ),
            border = BorderStroke(2.dp, color = Color.Black),
            onClick = { postIntent(SignUpContract.Intent.SignUp) },
            shape = MaterialTheme.shapes.small,
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(start = 24.dp, end = 24.dp, top = 30.dp),
            colors = ButtonDefaults.buttonColors().copy(containerColor = OceanColor)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, trackColor = Color.Black)
            } else {
                Text(
                    stringResource(id = R.string.sign_up__create),
                    style = MaterialTheme.typography.titleSmall,

                    color = Color.Black
                )
            }
        }
        Row(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 12.dp)
        ) {
            Text(
                text = stringResource(R.string.sign_up__already_have),
                style = MaterialTheme.typography.titleSmall,
            )
            Box(
                modifier = Modifier
                    .padding(start = 8.dp, end = 8.dp)
                    .clickable { postIntent(SignUpContract.Intent.OnLogInClick) }) {
                Text(
                    text = stringResource(R.string.log_in),
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview
@Composable
private fun ContentPreview() {
    Content(uiState = SignUpContract.State(), modifier = Modifier.background(color = Color.White))
}