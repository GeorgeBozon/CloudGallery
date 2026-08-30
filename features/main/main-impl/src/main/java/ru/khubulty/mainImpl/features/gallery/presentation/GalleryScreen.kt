package ru.khubulty.mainImpl.features.gallery.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import ru.khubulty.mainImpl.features.gallery.presentation.viewmodel.GalleryContract
import ru.khubulty.mainImpl.features.gallery.presentation.viewmodel.GalleryViewModel

@Composable
fun GalleryScreen(onRoute: () -> Unit) {
    val viewModel = hiltViewModel<GalleryViewModel>()

    val uiState by viewModel.state.collectAsState()
    LaunchedEffect(viewModel) {
        when (viewModel.effects) {

        }
    }

    GalleryContent(uiState = uiState, modifier = Modifier)

}

@Composable
private fun GalleryContent(uiState: GalleryContract.State, modifier: Modifier) {
    Scaffold(modifier = Modifier.fillMaxWidth()) { paddingValues ->
        Box(modifier.padding(paddingValues)) {
            Text("Hello blya")
        }
    }
}

@Composable
private fun EmptyContent() {

}