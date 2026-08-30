package ru.khubulty.mainImpl.features.gallery.presentation.viewmodel

import dagger.hilt.android.lifecycle.HiltViewModel
import ru.khubulty.mvi.BaseViewModel
import javax.inject.Inject

@HiltViewModel
internal class GalleryViewModel @Inject constructor() :
    BaseViewModel<GalleryContract.State, GalleryContract.Effect, GalleryContract.Intent, GalleryContract.Route>(
        GalleryContract.State()
    ) {
    override fun handleIntent(intent: GalleryContract.Intent) {

    }
}