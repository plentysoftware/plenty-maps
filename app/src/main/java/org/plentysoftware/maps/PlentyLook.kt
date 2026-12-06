package org.plentysoftware.maps

import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.ContextWrapper
import org.plentysoftware.ui.PlentyDialogs

/**
 * CoMaps' own popups in the Plenty look. Its confirmations and errors (about 70) are made with the shared
 * [org.plentysoftware.ui.PlentyAlertBuilder] instead of MaterialAlertDialogBuilder (tools/plenty/upstream.sh keeps it
 * that way when CoMaps' code is brought in again). Its "please wait" spinners (ProgressDialog, which the shared code
 * has no builder for) are [PlentyProgressDialog], styled the same way ([PlentyDialogs.style]).
 */
@Suppress("DEPRECATION")
class PlentyProgressDialog(context: Context, theme: Int) : ProgressDialog(context, theme) {
    override fun onStart() {
        super.onStart()
        PlentyLook.style(context, this)
    }
}

object PlentyLook {
    /** The activity behind [context], if there is one (dialogs need it for the app's colours). */
    @JvmStatic
    fun activity(context: Context?): Activity? {
        var c = context
        while (c != null) {
            if (c is Activity) return c
            c = (c as? ContextWrapper)?.baseContext
        }
        return null
    }

    /** The shared Plenty look on [dialog], if there's an activity to take the colours from. */
    @JvmStatic
    fun style(context: Context?, dialog: Dialog) {
        val a = activity(context) ?: return
        if (a.isFinishing || a.isDestroyed) return
        try {
            PlentyDialogs.style(a, dialog)
        } catch (_: Throwable) {
        }
    }
}
