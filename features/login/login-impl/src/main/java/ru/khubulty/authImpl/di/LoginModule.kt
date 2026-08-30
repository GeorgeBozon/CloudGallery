package ru.khubulty.authImpl.di

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet
import ru.khubulty.navigationApi.LoginEntries
import ru.khubulty.navigationApi.Navigator

@Module
@InstallIn(ActivityRetainedComponent::class)
internal object LoginModule {

    @IntoSet
    @LoginEntries
    @Provides
    fun provideLoginDestinationBuilder(): EntryProviderScope<NavKey>.(Navigator) -> Unit =
        { navigator ->  loginDestinationsBuilder(navigator) }

}