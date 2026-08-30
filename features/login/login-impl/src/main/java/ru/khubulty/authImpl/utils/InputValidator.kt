package ru.khubulty.authImpl.utils

import javax.inject.Inject

private val MAIL_REGEX = """^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$""".toRegex()
private val PASSWORD_REGEX = """[A-Za-z0-9_]{6,}""".toRegex()

internal class InputValidator @Inject constructor() {

    fun isValidPassword(password: String): Boolean =
        PASSWORD_REGEX.matches(password)


    fun isValidEmail(email: String): Boolean =
        MAIL_REGEX.matches(email)
}