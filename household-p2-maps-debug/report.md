# Household check: org.plentysoftware.maps.debug

## Problems

- first install: first start never asked “Use Plenty Connect?” (the Plenty Connect app is joined)
- Fresh install after Plenty Connect was joined: Maps didn't join through Use Plenty Connect?

## Plenty Connect app first

- the Plenty Connect app joined the test household

## Maps' first start, with the Plenty Connect app joined

- first install: tapped “Let's start”
- first install: tapped “I agree, carry on”
- first install: tapped “Start fresh”
- first install: tapped “Not now”
- first install: tapped “Download”

## Scenarios (checked on the server)

- first install, after the Plenty Connect app: {"devices": [["s1:Nl6iS-cIpBvWH6jJtbw_eVR0WqiqIxxPKlPPsOQfgLWIhwhF-g", "dev_hAszxaOz.", "removed", null], ["s1:G8ydX0f94HEfRtz83EBJQ-7icyigUJDzAvtStEHdIDt2hLbX3kM", "dev_YeGZ0IXL.", "on", null]], "records": {"places": {"dev_YeGZ0IXL.": 1, "dev_hAszxaOz.": 1}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```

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
Plenty Connect 0.20.0 on port 8787, data in /tmp/household-cFJX3c
```
