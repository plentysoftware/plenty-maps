package org.plentysoftware.maps

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import app.organicmaps.R
import app.organicmaps.sdk.settings.UnitLocale
import org.plentysoftware.theme.PlentyRegion
import org.plentysoftware.settings.ConnectPage
import org.plentysoftware.settings.PlentySettingsScreen
import org.plentysoftware.settings.SettingsPage
import org.plentysoftware.settings.SettingsRow
import org.plentysoftware.settings.SettingsSection
import org.plentysoftware.settings.SharedPages
import org.fossify.commons.activities.BaseSimpleActivity

/**
 * Plenty Maps' settings, the same shape and pages as every Plenty app (SharedPages.main): Plenty Connect (with
 * Sharing lists and Other ways to sync), Your data, Maps' own sections (Maps and navigation, Your places), then
 * Notifications, Permissions, the look, Privacy and security, Advanced (the map engine's technical settings) and
 * Help. The map's own detailed settings are pages of their own here ([MapsPages]); a few open CoMaps' screens.
 */
class MapsSettingsActivity : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf(R.mipmap.ic_launcher)
    override fun getAppLauncherName() = getString(R.string.app_name)
    override fun getRepositoryName() = null

    private lateinit var screen: PlentySettingsScreen
    private val pages by lazy { MapsPages(this) { screen.draw() } }

    /** Import and Export all saved places (its file pickers are set up as the screen is made). */
    private val placesFiles = PlentyPlacesFiles(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        // Plenty: Android can bring Settings back on its own after closing the app in the background, without the
        // map. Its pages read the map's settings and your lists, so the map engine starts first.
        PlentyEngine.start(this)
        super.onCreate(savedInstanceState)
        screen = PlentySettingsScreen(this, ::page) { row ->
            // Units in Format is the map's units too (distances, speeds, heights)
            if (row.title == s(org.fossify.commons.R.string.plenty_units)) unitsToMap()
            if (SharedPages.changesLook(row, this)) recreate()
        }
        screen.onCreate()
    }

    override fun onResume() {
        super.onResume()
        unitsFromMap()
        screen.onResume()
    }

    private fun unitsToMap() {
        try {
            UnitLocale.setUnits(if (PlentyRegion.metric(this)) UnitLocale.UNITS_METRIC else UnitLocale.UNITS_FOOT)
        } catch (_: Throwable) {
        }
    }

    /** If the units were changed by the map itself (an old setting), show that in Format too. */
    private fun unitsFromMap() {
        try {
            val map = UnitLocale.getUnits()
            if (map != UnitLocale.UNITS_UNDEFINED && (map == UnitLocale.UNITS_METRIC) != PlentyRegion.metric(this)) {
                PlentyRegion.setUnitsChoice(this, if (map == UnitLocale.UNITS_METRIC) PlentyRegion.METRIC else PlentyRegion.IMPERIAL)
            }
        } catch (_: Throwable) {
        }
    }

    private fun s(id: Int) = getString(id)

    private fun page(id: String): SettingsPage? = when (id) {
        PlentySettingsScreen.MAIN -> main()
        // Maps' own About page (before 0.20.0): the shared one now
        OLD_ABOUT -> SharedPages.shared(this, SharedPages.ABOUT) { screen.draw() }
        ABOUT_COMAPS -> aboutCoMaps()
        HOUSEHOLD -> household()
        DATA -> data()
        ConnectPage.ID -> ConnectPage.page(
            activity = this,
            kinds = listOf(PlentyMapsSync.PLACES to s(R.string.pm_sync_places)),
            // Sync now runs the sync registered with ConnectSync (PlentyMaps.setUp) and shows how it went on the page
            syncNow = { PlentyMapsSync.maybeSync(this, force = true) },
            redraw = { screen.draw() },
        )
        else -> pages.page(id) ?: SharedPages.shared(this, id) { screen.draw() }
    }

    private fun main(): SettingsPage {
        SharedPages.issuesUrl = "$REPO/issues"
        SharedPages.usesUnits = true
        return SharedPages.main(
            context = this,
            icon = org.fossify.commons.R.drawable.plenty_ic_globe,
            description = s(R.string.pm_settings_desc),
            appSections = listOf(
                SettingsSection(
                    s(R.string.pm_settings_maps), listOf(
                        SettingsRow.Page(s(R.string.pm_settings_navigation), org.fossify.commons.R.drawable.plenty_ic_send, MapsPages.NAVIGATION),
                        SettingsRow.Page(s(R.string.pref_tts_enable_title), R.drawable.plenty_ic_voice, MapsPages.VOICE),
                        SettingsRow.Page(s(R.string.pm_settings_map_look), org.fossify.commons.R.drawable.plenty_ic_palette, MapsPages.MAP_LOOK),
                        SettingsRow.Page(s(R.string.pm_settings_screen), org.fossify.commons.R.drawable.plenty_ic_accessibility, MapsPages.BUTTONS),
                        SettingsRow.Page(s(R.string.pm_settings_offline), org.fossify.commons.R.drawable.plenty_ic_backup, MapsPages.OFFLINE),
                        SettingsRow.Page(s(R.string.pm_settings_battery), R.drawable.plenty_ic_battery, MapsPages.BATTERY),
                    )
                ),
                SettingsSection(
                    s(R.string.pm_settings_places), listOf(
                        SettingsRow.Action(s(R.string.plenty_home), value = { placeValue(PlentyPlaces.HOME) }, icon = org.fossify.commons.R.drawable.plenty_ic_home) { a ->
                            PlentyPlaces.choose(a, PlentyPlaces.HOME) { screen.draw() }
                        },
                        SettingsRow.Action(s(R.string.plenty_work), value = { placeValue(PlentyPlaces.WORK) }, icon = R.drawable.plenty_ic_work) { a ->
                            PlentyPlaces.choose(a, PlentyPlaces.WORK) { screen.draw() }
                        },
                        SettingsRow.Action(s(R.string.pm_settings_osm), icon = org.fossify.commons.R.drawable.plenty_ic_person) { a ->
                            a.startActivity(Intent(a, app.organicmaps.editor.ProfileActivity::class.java))
                        },
                    )
                ),
            ),
            // Navigation, track recording and map downloads show Android notifications (its own channels): the
            // shared Notifications page opens Android's settings for them.
            connectRows = listOf(
                SettingsRow.Page(s(R.string.pm_household), org.fossify.commons.R.drawable.plenty_ic_home, HOUSEHOLD),
            ),
            privacyRows = listOf(
                SettingsRow.Page(s(R.string.pm_settings_more), org.fossify.commons.R.drawable.plenty_ic_lock, MapsPages.MORE),
            ),
            // the map engine's technical settings: logs, your own map download server, how map links open
            advanced = pages.advanced(),
            dataPage = DATA,
            helpUrl = "$REPO#help",
            about = SharedPages.AboutInfo(
                sourceUrl = REPO,
                credits = listOf(
                    s(R.string.pm_credits_comaps) to "https://www.comaps.app/",
                    s(R.string.pm_comaps_organic) to "https://organicmaps.app/",
                    s(R.string.pm_osm_copyright) to "https://www.openstreetmap.org/copyright",
                ),
                extra = listOf(
                    SettingsRow.Action(s(R.string.pm_privacy_policy)) { open(it, PlentyMaps.PRIVACY_URL) },
                    SettingsRow.Page(s(R.string.pm_about_comaps), org.fossify.commons.R.drawable.plenty_ic_info, ABOUT_COMAPS),
                ),
            ),
        )
    }

    /**
     * Your data (the same in every app), with Maps' own "Saved places" in it: import and export them as files, restore
     * from a backup, and your lists and tracks.
     */
    private fun data() = SharedPages.yourData(this, listOf(
        SettingsSection(s(R.string.pm_data_places), listOf(
            SettingsRow.Action(s(R.string.pm_data_import), s(R.string.pm_data_import_info), icon = org.fossify.commons.R.drawable.plenty_ic_import) {
                placesFiles.askImport()
            },
            SettingsRow.Action(s(R.string.pm_data_export), s(R.string.pm_data_export_info), icon = org.fossify.commons.R.drawable.plenty_ic_send) {
                placesFiles.exportAll()
            },
            SettingsRow.Action(s(R.string.plenty_restore_title), s(R.string.pm_data_restore_info), icon = org.fossify.commons.R.drawable.plenty_ic_backup) { a ->
                a.startActivity(Intent(a, PlentyRestoreActivity::class.java))
            },
            SettingsRow.Action(s(R.string.pm_data_open_saved), s(R.string.pm_data_open_saved_info), icon = org.fossify.commons.R.drawable.plenty_ic_archive) { a ->
                a.startActivity(Intent(a, app.organicmaps.bookmarks.BookmarkCategoriesActivity::class.java))
            },
        )),
    ), id = DATA)

    /** Where each of your lists is kept, who it's shared with, and the lists shared with you. */
    private fun household(): SettingsPage {
        val lists = if (!PlentyEngine.ready()) emptyList()
        else app.organicmaps.sdk.bookmarks.data.BookmarkManager.INSTANCE.categories.map { it.name }.filterNot { PlentyMapsSync.isMirror(this, it) }
        val joined = org.plentysoftware.connect.Connect.client(this).isJoined
        fun where(name: String) = when (PlentyMapsSync.placeOf(this, name)) {
            org.plentysoftware.share.ShareSheet.Place.DEVICE -> s(R.string.pm_phone_only)
            org.plentysoftware.share.ShareSheet.Place.FAMILY -> org.plentysoftware.share.Sharing.label(this, PlentyMapsSync.shareOf(this, name))
            org.plentysoftware.share.ShareSheet.Place.ACCOUNT -> s(R.string.pm_on_account)
        }
        val rows: List<SettingsRow> = lists.map { name ->
            SettingsRow.Action(name, value = { where(name) }, icon = org.fossify.commons.R.drawable.plenty_ic_archive) { a ->
                org.plentysoftware.share.ShareSheet.show(a, name, PlentyMapsSync.shareOf(this, name), PlentyMapsSync.placeOf(this, name)) { share, place ->
                    PlentyMapsSync.set(this, name, share, place)
                    screen.draw()
                    PlentyMapsSync.maybeSync(this, force = true)
                }
            }
        }
        val theirs: List<SettingsRow> = PlentyMapsSync.sharedWithYou(this).map { (name, edit) ->
            SettingsRow.Action(name, value = { s(if (edit) R.string.pm_can_edit else R.string.pm_view_only) }, icon = org.fossify.commons.R.drawable.plenty_ic_person) { a ->
                a.startActivity(Intent(a, app.organicmaps.bookmarks.BookmarkCategoriesActivity::class.java))
            }
        }
        return SettingsPage(
            HOUSEHOLD, s(R.string.pm_household), org.fossify.commons.R.drawable.plenty_ic_home, s(R.string.pm_household_desc), listOfNotNull(
                SettingsSection(s(R.string.pm_household_label), rows.ifEmpty { listOf(SettingsRow.Note(s(R.string.pm_household_none))) }),
                theirs.takeIf { it.isNotEmpty() }?.let { SettingsSection(s(R.string.pm_shared_with_you), it) },
                SettingsSection(null, listOf(SettingsRow.Note(s(if (joined) R.string.pm_household_note else R.string.pm_household_join)))),
            )
        )
    }

    private fun placeValue(which: String) = s(if (PlentyPlaces.get(this, which) == null) R.string.pm_not_set else R.string.pm_set)

    /** CoMaps, whose map engine and maps Plenty Maps uses: what it is, how to support it, its code and licence. */
    private fun aboutCoMaps() = SettingsPage(
        ABOUT_COMAPS, s(R.string.pm_about_comaps), org.fossify.commons.R.drawable.plenty_ic_info, s(R.string.pm_comaps_desc), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Note(s(R.string.pm_comaps_body)),
                SettingsRow.Action(s(R.string.pm_support_comaps), s(R.string.pm_support_comaps_info), icon = org.fossify.commons.R.drawable.plenty_ic_feedback) {
                    open(it, "https://www.comaps.app/donate/")
                },
                SettingsRow.Action(s(R.string.pm_comaps_site), value = { "comaps.app" }) { open(it, "https://www.comaps.app/") },
                SettingsRow.Action(s(R.string.pm_comaps_code), value = { "codeberg.org/comaps" }) { open(it, "https://codeberg.org/comaps/comaps") },
                SettingsRow.Action(s(R.string.pm_licence), value = { "Apache-2.0" }) { open(it, "https://codeberg.org/comaps/comaps/src/branch/main/LICENSE") },
            )),
            SettingsSection(s(R.string.pm_comaps_also), listOf(
                SettingsRow.Action(s(R.string.pm_comaps_organic)) { open(it, "https://organicmaps.app/") },
                SettingsRow.Action(s(R.string.pm_osm_copyright)) { open(it, "https://www.openstreetmap.org/copyright") },
            )),
        )
    )

    private fun open(activity: Activity, url: String) = SharedPages.openLink(activity, url)

    companion object {
        /** Before 0.20.0 Maps had its own About page: an old link to it opens the shared one. */
        private const val OLD_ABOUT = "about"
        const val ABOUT_COMAPS = "about_comaps"
        const val HOUSEHOLD = "household"
        const val DATA = "maps_data"
        private const val REPO = "https://github.com/plentysoftware/plenty-maps"
    }
}
