package org.levimc.launcher.ui.activities;

import android.content.Intent;
import android.os.Bundle;

/**
 * The old landing screen is gone: everything it offered now lives on {@link ContentListActivity}.
 * This class only forwards callers that still start it (the home page "view all" button).
 */
public class ContentManagementActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = new Intent(this, ContentListActivity.class);
        intent.putExtra(ContentListActivity.EXTRA_CONTENT_TYPE, ContentListActivity.TYPE_WORLDS);
        startActivity(intent);
        finish();
    }

    /** Instance name without the " (version)" suffix that display names carry. */
    static String instanceName(org.levimc.launcher.core.versions.GameVersion version) {
        String name = version.displayName != null && !version.displayName.isEmpty()
                ? version.displayName : version.directoryName;
        if (name == null) return "";
        String suffix = version.versionCode != null ? " (" + version.versionCode + ")" : null;
        if (suffix != null && name.endsWith(suffix) && name.length() > suffix.length()) {
            name = name.substring(0, name.length() - suffix.length());
        }
        return name;
    }
            }
