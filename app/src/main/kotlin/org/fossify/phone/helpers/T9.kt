package org.fossify.phone.helpers

import org.fossify.commons.extensions.normalizeString

private val T9_KEYS = mapOf(
    'a' to '2', 'b' to '2', 'c' to '2',
    'd' to '3', 'e' to '3', 'f' to '3',
    'g' to '4', 'h' to '4', 'i' to '4',
    'j' to '5', 'k' to '5', 'l' to '5',
    'm' to '6', 'n' to '6', 'o' to '6',
    'p' to '7', 'q' to '7', 'r' to '7', 's' to '7',
    't' to '8', 'u' to '8', 'v' to '8',
    'w' to '9', 'x' to '9', 'y' to '9', 'z' to '9',
    ' ' to '0'
)

/** "Ján Novák" -> "526066825" so digit queries can match names like on old phones (same as in DumberKit Contacts). */
fun String.toT9(): String = normalizeString().lowercase().map { T9_KEYS[it] ?: it }.joinToString("")

/** True if the full name or any of its words starts with the T9 digit sequence, like smart dial on old phones. */
fun String.matchesT9(digits: String): Boolean {
    if (digits.isEmpty() || !digits.all { it in '0'..'9' }) {
        return false
    }

    val t9 = toT9()
    return t9.startsWith(digits) || t9.split('0').any { it.startsWith(digits) }
}
