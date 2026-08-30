package ru.khubulty.mainImpl.di

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import ru.khubulty.mainApi.MainDestination
import ru.khubulty.mainImpl.features.gallery.presentation.GalleryScreen
import ru.khubulty.navigationApi.Navigator

internal fun EntryProviderScope<NavKey>.mainDestinationBuilder(navigator: Navigator) {
    entry<MainDestination.Gallery> {
        GalleryScreen(onRoute = { })
    }

    entry<MainDestination.Profile> {
        GalleryScreen(onRoute = { })
    }

    entry<MainDestination.Settings> {
        GalleryScreen(onRoute = { })
    }
}