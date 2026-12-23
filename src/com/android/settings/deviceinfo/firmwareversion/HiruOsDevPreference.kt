/*
 * Copyright (C) 2026 Hirumisu — HiruOS
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.deviceinfo.firmwareversion

import android.content.Context
import androidx.preference.Preference
import com.android.settings.R
import com.android.settingslib.metadata.PreferenceMetadata
import com.android.settingslib.metadata.PreferenceSummaryProvider
import com.android.settingslib.preference.PreferenceBinding

/** Desenvolvedores da HiruOS na aba Sobre: sem link externo. */
class HiruOsDevPreference :
    PreferenceMetadata, PreferenceSummaryProvider, PreferenceBinding {

    override val key: String
        get() = "hiruos_dev"

    override val purpose: Int
        get() = R.string.os_firmware_version_purpose

    override val title: Int
        get() = R.string.hiruos_dev_title

    override fun getSummary(context: Context): CharSequence =
        context.getString(R.string.hiruos_dev_summary)

    override fun bind(preference: Preference, metadata: PreferenceMetadata) {
        super.bind(preference, metadata)
        preference.isCopyingEnabled = true
        preference.isSelectable = false
    }
}
