package app.organicmaps.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.preference.PreferenceManager;
import app.organicmaps.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public final class CustomMapServerDialog
{
  public interface OnUrlAppliedListener
  {
    void onUrlApplied(@NonNull String url);
  }

  private CustomMapServerDialog() {}

  public static void show(@NonNull Context context, @Nullable OnUrlAppliedListener listener)
  {
    View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_custom_map_server, null);
    TextInputLayout til = dialogView.findViewById(R.id.til_custom_map_server);
    TextInputEditText edit = dialogView.findViewById(R.id.edit_custom_map_server);

    SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
    String current = prefs.getString(context.getString(R.string.pref_custom_map_download_url), "");
    edit.setText(current);

    // Plenty: the shared Plenty look (an activity: the dialog takes the app's colours from it)
    final android.app.Activity activity = org.plentysoftware.maps.PlentyLook.activity(context);
    MaterialAlertDialogBuilder builder = (activity != null ? new org.plentysoftware.ui.PlentyAlertBuilder(activity)
                                                           : new MaterialAlertDialogBuilder(context))
                                             .setTitle(R.string.download_resources_custom_url_title)
                                             .setMessage(R.string.download_resources_custom_url_message)
                                             .setView(dialogView)
                                             .setNegativeButton(R.string.cancel, null)
                                             .setPositiveButton(R.string.save, null);

    AlertDialog dialog = builder.create();
    dialog.setOnShowListener(dlg -> {
      // this listener replaces the shared builder's own: the Plenty look here too
      if (activity != null)
        org.plentysoftware.ui.PlentyDialogs.INSTANCE.style(activity, dialog);
      Button ok = dialog.getButton(DialogInterface.BUTTON_POSITIVE);
      ok.setOnClickListener(v -> {
        String url = edit.getText() != null ? edit.getText().toString().trim() : "";

        // Plenty: https anywhere, plain http only to an address on your own network (checked off the main thread)
        String wrong = org.plentysoftware.maps.PlentyMapServer.problem(context, url);
        if (wrong != null)
        {
          til.setError(wrong);
          return;
        }
        ok.setEnabled(false);
        org.plentysoftware.maps.PlentyMapServer.check(context, url, problem -> {
          ok.setEnabled(true);
          if (problem != null)
          {
            til.setError(problem);
            return kotlin.Unit.INSTANCE;
          }
          til.setError(null);
          String normalizedUrl = org.plentysoftware.maps.PlentyMapServer.save(context, url);
          if (listener != null)
            listener.onUrlApplied(normalizedUrl);
          if (dialog.isShowing())
            dialog.dismiss();
          return kotlin.Unit.INSTANCE;
        });
      });
    });

    dialog.show();
  }
}
