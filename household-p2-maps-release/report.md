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

- first install, after the Plenty Connect app: {"devices": [["s1:uuBYb2R4l3iyYCP5Mdv2llZI5cayx_49lVD46KcNv2gYBbjJSw", "dev_TMqRkhTn.", "removed", null], ["s1:U5loXLN9k4rTumxQLGTz3vhUQTGBrjOH_nWeHOq-bBJgXC2wWuw", "dev_kLPdGokz.", "on", null], ["s1:Mo4P9i-L9AXAEB6gRLdR1l9bSS_Lagivw5-0OubXQxLdz7CShnb-PgZ5wzmsVpc8xneHAuDu", "dev_K3v1yn63.", "on", null]], "records": {"places": {"dev_K3v1yn63.": 2, "dev_kLPdGokz.": 1}, "tracks": {}}}

## Joined: the screens

- Saved: Navigate up Saved places Search Sort… Home, Tap to set Home Tap to set Work, Tap to set Work Tap to set Lists Hide all ✓ My Places 2 saved places Create a new list
- Settings › Plenty Connect: opened
- Settings › Sharing lists: opened
- Settings › Your data: opened
- reinstalled: tapped “Let's start”
- reinstalled: tapped “I agree, carry on”
- reinstalled: tapped “Yes, use Plenty Connect”
- reinstalled: tapped “Download”
- uninstalled and installed again: {"devices": [["s1:uuBYb2R4l3iyYCP5Mdv2llZI5cayx_49lVD46KcNv2gYBbjJSw", "dev_TMqRkhTn.", "removed", null], ["s1:U5loXLN9k4rTumxQLGTz3vhUQTGBrjOH_nWeHOq-bBJgXC2wWuw", "dev_kLPdGokz.", "on", null], ["s1:Mo4P9i-L9AXAEB6gRLdR1l9bSS_Lagivw5-0OubXQxLdz7CShnb-PgZ5wzmsVpc8xneHAuDu", "dev_K3v1yn63.", "removed", "dev_s2ce1Vv6ncWz"], ["s1:Mo4P9i-L9AXAEB6gRLdR1l9bSS_Lagivw5-0OubXQxLdz7CShnb-PgZ5wzmsVpc8xneHAuDu", "dev_s2ce1Vv6.", "on", null]], "records": {"places": {"dev_kLPdGokz.": 1, "dev_s2ce1Vv6.": 2}, "tracks": {}}}
- left and joined again: {"devices": [["s1:uuBYb2R4l3iyYCP5Mdv2llZI5cayx_49lVD46KcNv2gYBbjJSw", "dev_TMqRkhTn.", "removed", null], ["s1:U5loXLN9k4rTumxQLGTz3vhUQTGBrjOH_nWeHOq-bBJgXC2wWuw", "dev_kLPdGokz.", "on", null], ["s1:Mo4P9i-L9AXAEB6gRLdR1l9bSS_Lagivw5-0OubXQxLdz7CShnb-PgZ5wzmsVpc8xneHAuDu", "dev_K3v1yn63.", "removed", "dev_s2ce1Vv6ncWz"], ["s1:Mo4P9i-L9AXAEB6gRLdR1l9bSS_Lagivw5-0OubXQxLdz7CShnb-PgZ5wzmsVpc8xneHAuDu", "dev_s2ce1Vv6.", "on", null]], "records": {"places": {"dev_kLPdGokz.": 1, "dev_s2ce1Vv6.": 2}, "tracks": {}}}

## Plenty's log (sync, restore, the engine)

```
--------- beginning of main
12-06 09:47:34.559  6676  7431 I PlentyMapsSync: Your own places back: 1, couldn't: 0
12-06 09:51:51.961  9163  9868 I PlentyMapsSync: Your own places back: 2, couldn't: 0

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
Plenty Connect 0.20.1 on port 8787, data in /tmp/household-nQGz8n
```
