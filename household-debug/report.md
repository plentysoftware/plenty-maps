# Household check: org.plentysoftware.maps.debug

## Problems

None found.

## Plenty Connect app first

- the Plenty Connect app joined the test household

## Maps' first start, with the Plenty Connect app joined

- first install: tapped “Let's start”
- first install: tapped “I agree, carry on”
- first install: tapped “Yes, use Plenty Connect”
- first install: tapped “Download”

## Scenarios (checked on the server)

- first install, after the Plenty Connect app: {"devices": [["s1:MnwHBNr8j4-QycaycwIgf6i6J8E-3PXSAuXTyMOFZEQAmzUDoA", "dev_iqRDJQQP.", "removed", null], ["s1:xA8iWjx2Ug_Z0i_mJp3864kA4K6eUIqLR57K9v-Ubk_02jmWGhk", "dev_ZV0Dd0CZ.", "on", null], ["s1:j_i3lGbRdz-dCp-C4GLTf4GHezZNPrO2IP008gIj9c9eugdCpeQtG5W1kaNm1mrrKGALfDKt", "dev_Zc_B2MgS.", "on", null]], "records": {"places": {"dev_ZV0Dd0CZ.": 1, "dev_Zc_B2MgS.": 2}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home, Tap to set Home Tap to set Work, Tap to set Work Tap to set Lists Hide all ✓ My Places 2 saved places Create a new list
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- uninstalled and installed again: {"devices": [["s1:MnwHBNr8j4-QycaycwIgf6i6J8E-3PXSAuXTyMOFZEQAmzUDoA", "dev_iqRDJQQP.", "removed", null], ["s1:xA8iWjx2Ug_Z0i_mJp3864kA4K6eUIqLR57K9v-Ubk_02jmWGhk", "dev_ZV0Dd0CZ.", "on", null], ["s1:j_i3lGbRdz-dCp-C4GLTf4GHezZNPrO2IP008gIj9c9eugdCpeQtG5W1kaNm1mrrKGALfDKt", "dev_Zc_B2MgS.", "removed", "dev_9-yaCTUaIIAV"], ["s1:j_i3lGbRdz-dCp-C4GLTf4GHezZNPrO2IP008gIj9c9eugdCpeQtG5W1kaNm1mrrKGALfDKt", "dev_9-yaCTUa.", "on", null]], "records": {"places": {"dev_9-yaCTUa.": 2, "dev_ZV0Dd0CZ.": 1}, "tracks": {}}}
- left and joined again: {"devices": [["s1:MnwHBNr8j4-QycaycwIgf6i6J8E-3PXSAuXTyMOFZEQAmzUDoA", "dev_iqRDJQQP.", "removed", null], ["s1:xA8iWjx2Ug_Z0i_mJp3864kA4K6eUIqLR57K9v-Ubk_02jmWGhk", "dev_ZV0Dd0CZ.", "on", null], ["s1:j_i3lGbRdz-dCp-C4GLTf4GHezZNPrO2IP008gIj9c9eugdCpeQtG5W1kaNm1mrrKGALfDKt", "dev_Zc_B2MgS.", "removed", "dev_9-yaCTUaIIAV"], ["s1:j_i3lGbRdz-dCp-C4GLTf4GHezZNPrO2IP008gIj9c9eugdCpeQtG5W1kaNm1mrrKGALfDKt", "dev_9-yaCTUa.", "on", null]], "records": {"places": {"dev_9-yaCTUa.": 2, "dev_ZV0Dd0CZ.": 1}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```
--------- beginning of main
12-13 23:42:13.255  6894  7681 I PlentyMapsSync: Your own places back: 1, couldn't: 0
12-13 23:46:23.615  9078  9784 I PlentyMapsSync: Your own places back: 2, couldn't: 0

```
# The test household

- Declan (admin): the app on the emulator joins as him.
- Sam: shares a calendar (Sam's footy), a note (Holiday ideas) and a list (Camping gear) with Declan, can edit;
  keeps a diary note and a text to himself (Declan must not see them).
- The household: Family calendar (with Dinner at Nan's), School terms (a calendar link, from the server),
  Groceries shopping list, a Wi-Fi note (view only), Aunty May (a family contact), a library card in Wallet.
- Declan's old phone (removed from the server): one of each thing for every app, "From your old phone (…)". They must come back.
- Declan's work phone (still on the server): one of each, "From your other phone (…)". They stay that phone's.
- Recordings (with their audio): from the old phone, a plain one, a WAV meeting with a description, transcript and markers, a FLAC
  song idea and a 41 MB WAV lecture (sent in pieces); one from the work phone; and "Sam's voice memo" shared with Declan, view only.
- Recipes: a meal on the plan with each recipe. Warranty: a warranty. Plants: a home with a plant in it. Files: Declan's settings with two clouds, from the old phone.
- Talk: a contact, a call and a text from each phone (and the same for Contacts, Phone and Messages on their own).

## Server log
```
plenty-connect: not set up yet. Open the web page and use this setup code: TEST-HOUS-EHLD
Plenty Connect 0.30.2 on port 8787, data in /tmp/household-dE0jeN
```
