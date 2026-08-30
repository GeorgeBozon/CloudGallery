package ru.khubulty.mainImpl.di

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet
import ru.khubulty.navigationApi.MainEntries
import ru.khubulty.navigationApi.Navigator

@Module
@InstallIn(ActivityRetainedComponent::class)
internal object MainModule {

    @IntoSet
    @MainEntries
    @Provides
    fun provideMainDestinationBuilder(): EntryProviderScope<NavKey>.(Navigator) -> Unit =
        { navigator ->
            mainDestinationBuilder(navigator = navigator)
        }
}