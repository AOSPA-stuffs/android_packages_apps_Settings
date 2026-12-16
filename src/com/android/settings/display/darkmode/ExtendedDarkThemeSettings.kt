/*
 * SPDX-FileCopyrightText: 2026 Paranoid Android
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.display.darkmode

import android.provider.Settings
import com.android.settings.R
import com.android.settings.core.BaseAppListSettingsFragment

/** App list for the extended dark theme (force dark on selected apps). */
class ExtendedDarkThemeSettings : BaseAppListSettingsFragment() {

    override fun getTitleResId() = R.string.extended_dark_theme_title

    // Changes are applied live by ViewRootImpl, no need to kill the app.
    override fun restartPackageOnChange() = false

    override fun getInitialCheckedList() = getApps().toList()

    override fun onListUpdate(packageName: String, isChecked: Boolean) {
        val apps = getApps()
        if (isChecked) {
            apps.add(packageName)
        } else {
            apps.remove(packageName)
        }
        Settings.Secure.putString(
            requireContext().contentResolver,
            Settings.Secure.EXTENDED_DARK_THEME_APPS,
            apps.joinToString(",")
        )
    }

    private fun getApps(): MutableSet<String> =
        Settings.Secure.getString(
                requireContext().contentResolver,
                Settings.Secure.EXTENDED_DARK_THEME_APPS
            )
            ?.split(",")
            ?.map { it.trim() }
            ?.filter { it.isNotEmpty() }
            ?.toMutableSet()
            ?: mutableSetOf()
}
