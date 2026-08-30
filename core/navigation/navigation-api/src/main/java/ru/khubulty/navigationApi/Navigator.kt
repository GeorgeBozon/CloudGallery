package ru.khubulty.navigationApi

import androidx.navigation3.runtime.NavKey

interface Navigator {
    fun navigate(destination: NavKey)

    fun replace(destination: NavKey)

    fun goBack()
}