package org.plentysoftware.maps

import android.app.Activity
import android.text.InputType
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import org.plentysoftware.ui.PlentyAlertBuilder
import org.plentysoftware.ui.PlentyChoice
import org.plentysoftware.ui.PlentyDialogs
import org.plentysoftware.ui.PlentyUi
import org.plentysoftware.ui.choose
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.commons.extensions.getProperTextColor

/**
 * Plenty Maps' own dialogs, all in the shared Plenty look: pickers are the shared settings-style list
 * ([PlentyDialogs.choose]), everything else is made with the shared [PlentyAlertBuilder] (a rounded card in the
 * page's colours, the main button filled with the accent colour, the other one outlined).
 */
object MapsDialogs {
    /** What [text] asks for. */
    const val TEXT = 0
    const val URL = 1

    fun builder(activity: Activity): AlertDialog.Builder = PlentyAlertBuilder(activity)

    /** A list to pick one from (the shared picker, with Cancel at the bottom). [picked]: the current one, if any. */
    fun list(activity: Activity, title: String, items: List<String>, picked: Int = -1, pick: (Int) -> Unit): AlertDialog? =
        PlentyDialogs.choose(activity, title, null, items.mapIndexed { i, name -> PlentyChoice(name) { pick(i) } }, picked)

    /** A message with a main button and an optional second one. */
    fun message(
        activity: Activity, title: String, message: String, yes: String, onYes: () -> Unit,
        no: String? = null, onNo: () -> Unit = {}, cancelable: Boolean = true,
    ): AlertDialog? {
        if (activity.isFinishing || activity.isDestroyed) return null
        val b = builder(activity).setTitle(title).setMessage(message).setCancelable(cancelable)
            .setPositiveButton(yes) { _, _ -> onYes() }
        if (no != null) b.setNegativeButton(no) { _, _ -> onNo() }
        if (cancelable) b.setOnCancelListener { onNo() }
        return b.show()
    }

    /** A spinner and a line while something long runs. Can't be closed: dismiss it when the work is done. */
    fun progress(activity: Activity, message: String): AlertDialog {
        val dp = { v: Int -> PlentyUi.dp(activity, v) }
        val row = android.widget.LinearLayout(activity).apply {
            orientation = android.widget.LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            setPadding(dp(24), dp(20), dp(24), dp(8))
            addView(android.widget.ProgressBar(activity).apply {
                isIndeterminate = true
                indeterminateTintList = android.content.res.ColorStateList.valueOf(activity.getProperPrimaryColor())
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            }, android.widget.LinearLayout.LayoutParams(dp(36), dp(36)))
            addView(TextView(activity).apply {
                text = message
                textSize = 16f
                setTextColor(activity.getProperTextColor())
                setPadding(dp(16), 0, 0, 0)
                // read out as it appears
                accessibilityLiveRegion = View.ACCESSIBILITY_LIVE_REGION_POLITE
            })
        }
        return builder(activity).setView(row).setCancelable(false).show()
    }

    /**
     * A line of text to type, which may be left empty. [check] gets what was typed, a way to close the dialog, and a
     * way to show a problem under the field (the dialog stays open): it can answer straight away or once it knows.
     */
    fun text(
        activity: Activity, title: String, message: String?, initial: String, hint: String, kind: Int = TEXT,
        check: (typed: String, close: () -> Unit, wrong: (String) -> Unit) -> Unit,
    ): AlertDialog? {
        if (activity.isFinishing || activity.isDestroyed) return null
        val dp = { v: Int -> PlentyUi.dp(activity, v) }
        val colour = activity.getProperTextColor()
        val field = android.widget.EditText(activity).apply {
            this.hint = hint
            contentDescription = title
            setText(initial)
            setSelection(initial.length)
            setTextColor(colour)
            minHeight = dp(52)
            isSingleLine = true
            inputType = if (kind == URL) InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI
            else InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            imeOptions = EditorInfo.IME_ACTION_DONE
        }
        PlentyUi.readableHint(field)
        val problem = TextView(activity).apply {
            textSize = 14f
            setTextColor(0xFFC62828.toInt())
            visibility = View.GONE
            accessibilityLiveRegion = View.ACCESSIBILITY_LIVE_REGION_POLITE
        }
        val box = android.widget.LinearLayout(activity).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(dp(24), dp(4), dp(24), 0)
            if (!message.isNullOrEmpty()) addView(TextView(activity).apply {
                text = message
                textSize = 15f
                setTextColor(colour)
                setPadding(0, 0, 0, dp(8))
            })
            addView(field)
            addView(problem)
        }
        val dialog = builder(activity).setTitle(title).setView(android.widget.ScrollView(activity).apply { addView(box) })
            .setPositiveButton(org.fossify.commons.R.string.ok, null)
            .setNegativeButton(android.R.string.cancel, null)
            .create()
        // the keyboard pushes the dialog up instead of covering the field
        dialog.window?.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE or android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
        dialog.show()
        val ok = dialog.getButton(android.content.DialogInterface.BUTTON_POSITIVE)
        val go = {
            ok?.isEnabled = false
            problem.visibility = View.GONE
            check(field.text.toString(), {
                if (dialog.isShowing) dialog.dismiss()
            }, { wrong ->
                ok?.isEnabled = true
                problem.text = wrong
                problem.visibility = View.VISIBLE
                field.requestFocus()
            })
        }
        ok?.setOnClickListener { go() }
        field.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_DONE) {
                go()
                true
            } else false
        }
        return dialog
    }
}
