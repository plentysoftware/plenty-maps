# Household check: org.plentysoftware.maps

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

- first install, after the Plenty Connect app: {"devices": [["s1:NDBVRPDlXm4A2BBMyCdCBtZuRy-Iimipwcfh2Pf05aWF9QozxA", "dev_eVY5XFg5.", "removed", null], ["s1:9X7pAyhbuCoVROp_1DshJimQTr73xHg2Acm8H9f-o1M3EFbTquk", "dev_BQ5QU36Y.", "on", null], ["s1:W2aUQIP2lWTT4n5Q9P3au3pxI0lxLYd9FfCz86sdtRRGBMeChpiFNwZK7ee1JsoAPTkdNKkF", "dev_nYOQ5fXR.", "on", null]], "records": {"places": {"dev_BQ5QU36Y.": 1, "dev_nYOQ5fXR.": 2}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home, Tap to set Home Tap to set Work, Tap to set Work Tap to set Lists Hide all ✓ My Places 2 saved places Create a new list
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- uninstalled and installed again: {"devices": [["s1:NDBVRPDlXm4A2BBMyCdCBtZuRy-Iimipwcfh2Pf05aWF9QozxA", "dev_eVY5XFg5.", "removed", null], ["s1:9X7pAyhbuCoVROp_1DshJimQTr73xHg2Acm8H9f-o1M3EFbTquk", "dev_BQ5QU36Y.", "on", null], ["s1:W2aUQIP2lWTT4n5Q9P3au3pxI0lxLYd9FfCz86sdtRRGBMeChpiFNwZK7ee1JsoAPTkdNKkF", "dev_nYOQ5fXR.", "removed", "dev_iHyYRiRHEVgy"], ["s1:W2aUQIP2lWTT4n5Q9P3au3pxI0lxLYd9FfCz86sdtRRGBMeChpiFNwZK7ee1JsoAPTkdNKkF", "dev_iHyYRiRH.", "on", null]], "records": {"places": {"dev_BQ5QU36Y.": 1, "dev_iHyYRiRH.": 2}, "tracks": {}}}
- left and joined again: {"devices": [["s1:NDBVRPDlXm4A2BBMyCdCBtZuRy-Iimipwcfh2Pf05aWF9QozxA", "dev_eVY5XFg5.", "removed", null], ["s1:9X7pAyhbuCoVROp_1DshJimQTr73xHg2Acm8H9f-o1M3EFbTquk", "dev_BQ5QU36Y.", "on", null], ["s1:W2aUQIP2lWTT4n5Q9P3au3pxI0lxLYd9FfCz86sdtRRGBMeChpiFNwZK7ee1JsoAPTkdNKkF", "dev_nYOQ5fXR.", "removed", "dev_iHyYRiRHEVgy"], ["s1:W2aUQIP2lWTT4n5Q9P3au3pxI0lxLYd9FfCz86sdtRRGBMeChpiFNwZK7ee1JsoAPTkdNKkF", "dev_iHyYRiRH.", "on", null]], "records": {"places": {"dev_BQ5QU36Y.": 1, "dev_iHyYRiRH.": 2}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```
--------- beginning of main
12-07 08:38:53.083  6743  7502 I PlentyMapsSync: Your own places back: 1, couldn't: 0
12-07 08:43:10.506  8946  9654 I PlentyMapsSync: Your own places back: 2, couldn't: 0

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
Plenty Connect 0.20.2 on port 8787, data in /tmp/household-XodoJ5
```
