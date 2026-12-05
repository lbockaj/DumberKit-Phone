# Changelog

## [1.1.0] - 2026-12-05
### Added
- Contacts and favorites tabs: a number key opens the search, Settings → "Search when a number key is pressed" picks
  Text (the keyboard types the key's letter) or Numbers (the search field types digits, 5646 finds John); in the call
  history a number key still starts dialing
- The search finds names by their keypad digits too
- The contact list is split by first letters
- Settings → "Show phone numbers" under the names in the contact lists (off by default)
- The first starts after installing or updating are as fast as the later ones (baseline profile)
### Changed
- New app icon: a plain handset
- Compact rows without photos in the call history and the contact lists
- No app icon over the whole screen while the app starts
- Search results: names starting with the text first
- About: 0–9 dial in the call history and search in the contacts
### Fixed
- The call history crashed at every start in time zones east of UTC (e.g. UTC+8) when a day's newest call was made
  early in the morning
- A dialog opened right at the start (the full-screen notification permission) shows the focused button right away;
  the frame of the focused dialog button has the app's color
- The own country no longer shows for a few seconds after the start next to calls of contacts
- Closing the search no longer flashes the focus on the top bar

## [1.0.1] - 2026-10-16
### Fixed
- The app crashed right after its first start on systems without Android's page for full-screen notifications
  (DumberOS): the app's own settings page opens instead
- An empty tab (cleared call history, no favorites) no longer traps the focus in the top bar, ← / → still switch the tabs
- Clearing the call history could leave the cleared calls on screen until the app was reopened
- The selected dialog button is much easier to see, also in the dark theme
- The warning "You are using a fake version of the app", which Commons showed now and then, no longer shows up
- On phones with an on-screen navigation bar the tabs and the last rows of the settings stay above it

## [1.0.0] - 2026-10-11
First public release, based on Fossify Phone 1.11.1.

### Added
- Call history, contacts and favorites as tabs switched with ← / →, the app starts on the call history with the
  newest call selected; the last calls show up right away at start
- Contact lists like DumberKit: Contacts: top bar with jump to letter (Ab, `*`), search, dialpad and menu, OK opens the contact
  in DumberKit Contacts, holding OK shows the contact's actions
- A digit anywhere starts dialing; the green key calls the selected call or contact, `#` sends an SMS
- Dialing for keys: the number in a big field with a handset and a blinking cursor, contacts matching it (number or T9 name) below, Back deletes, hold 0
  for +, hold 2–9 for speed dial
- Incoming call screen: the caller's photo (only a real contact photo), Call / OK / ← answer, → declines, Back silences the ringing and a second
  Back hides the screen
- Call screen with a row of round buttons for ← / → (the arrows ↑ / ↓ set the volume during calls on keypad phones):
  speaker, mute, hold, add call, hang up; the digits send tones
- The screen turns off 2 s after a call starts (an incoming one once answered) and with the green key (device admin, asked once), so the ear
  can't touch anything – only on phones without a proximity sensor, a real sensor does it by itself; otherwise it dims after 10 s
- Settings made for keys, with *Allow touch input* and *Turn the screen off during calls*, and an About screen with
  all the keys
- Dialpad sounds off by default; a dialpad button in the top bar
- Fast start: the last calls are shown at once, the app opens straight on the call history
- Smaller app: Commons screens the app never opens are left out, only the 50+ languages with a real translation
  are offered
- App icon with an old push-button phone, green by default; other colors from the settings switch the launcher icon
