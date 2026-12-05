package org.fossify.phone.helpers

import org.fossify.commons.helpers.TAB_CALL_HISTORY
import org.fossify.commons.helpers.TAB_CONTACTS
import org.fossify.commons.helpers.TAB_FAVORITES

// shared prefs
const val SPEED_DIAL = "speed_dial"
const val REMEMBER_SIM_PREFIX = "remember_sim_"
const val GROUP_SUBSEQUENT_CALLS = "group_subsequent_calls"
const val OPEN_DIAL_PAD_AT_LAUNCH = "open_dial_pad_at_launch"
const val DISABLE_PROXIMITY_SENSOR = "disable_proximity_sensor"
const val DISABLE_SWIPE_TO_ANSWER = "disable_swipe_to_answer"
const val SHOW_TABS = "show_tabs"
const val FAVORITES_CONTACTS_ORDER = "favorites_contacts_order"
const val FAVORITES_CUSTOM_ORDER_SELECTED = "favorites_custom_order_selected"
const val WAS_OVERLAY_SNACKBAR_CONFIRMED = "was_overlay_snackbar_confirmed"
const val DIALPAD_VIBRATION = "dialpad_vibration"
const val DIALPAD_BEEPS = "dialpad_beeps"
const val HIDE_DIALPAD_NUMBERS = "hide_dialpad_numbers"
const val ALWAYS_SHOW_FULLSCREEN = "always_show_fullscreen"

const val ALL_TABS_MASK = TAB_CONTACTS or TAB_FAVORITES or TAB_CALL_HISTORY

// DumberKit: the call history comes first, the app starts on it
val tabsList = arrayListOf(TAB_CALL_HISTORY, TAB_CONTACTS, TAB_FAVORITES)

/** The tabs shown, in their order, from the "Manage shown tabs" setting. */
fun visibleTabs(showTabs: Int) = tabsList.filter { showTabs and it != 0 }

private const val PATH = "org.fossify.phone.action."
const val ACCEPT_CALL = PATH + "ACCEPT_CALL"
const val DECLINE_CALL = PATH + "DECLINE_CALL"

const val DIALPAD_TONE_LENGTH_MS = 150L // The length of DTMF tones in milliseconds

// DumberKit
const val DPAD_TOUCH_ENABLED = "dpad_touch_enabled"
const val DPAD_DIGIT_SEARCH = "dpad_digit_search_mode"

// how the search field types: letters (Traditional T9 ABC) or digits (123), also after a digit key in the contacts tab
const val DIGIT_SEARCH_TEXT = 0
const val DIGIT_SEARCH_NUMBERS = 1
const val DPAD_SCREEN_OFF_ASKED = "dpad_screen_off_asked"
