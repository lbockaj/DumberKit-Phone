package org.fossify.phone.models

sealed class CallLogItem {
    data class Date(
        val timestamp: Long,
        val dayCode: String,
    ) : CallLogItem()

    fun getItemId(): Int {
        return when (this) {
            // headers are grouped by local day, so the id must come from it too (a UTC day clashed in UTC+8)
            is Date -> -dayCode.filter { it.isDigit() }.toInt()
            is RecentCall -> id
        }
    }
}
