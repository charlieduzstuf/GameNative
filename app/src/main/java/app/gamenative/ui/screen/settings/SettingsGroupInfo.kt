package app.gamenative.ui.screen.settings

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalUriHandler
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/screen/settings/SettingsGroupInfo.kt
import app.gamenative.Constants
import app.gamenative.PrefManager
import app.gamenative.ui.component.dialog.LibrariesDialog
import app.gamenative.ui.theme.settingsTileColors
import app.gamenative.ui.theme.settingsTileColorsAlt
=======
import androidx.compose.ui.res.stringResource
import com.OxGames.Pluvia.Constants
import com.OxGames.Pluvia.PrefManager
import com.OxGames.Pluvia.R
import com.OxGames.Pluvia.ui.component.dialog.MessageDialog
import com.OxGames.Pluvia.ui.theme.settingsTileColors
import com.OxGames.Pluvia.ui.theme.settingsTileColorsAlt
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/screen/settings/SettingsGroupInfo.kt
import com.alorma.compose.settings.ui.SettingsGroup
import com.alorma.compose.settings.ui.SettingsMenuLink
import com.alorma.compose.settings.ui.SettingsSwitch

@Composable
fun SettingsGroupInfo() {
    SettingsGroup(title = { Text(text = stringResource(R.string.settings_group_info)) }) {
        val uriHandler = LocalUriHandler.current
        var askForTip by rememberSaveable { mutableStateOf(!PrefManager.tipped) }
        var showLibrariesDialog by rememberSaveable { mutableStateOf(false) }

        MessageDialog(
            visible = showLibrariesDialog,
            onDismissRequest = { showLibrariesDialog = false },
            onConfirmClick = { showLibrariesDialog = false },
            confirmBtnText = R.string.close,
            icon = Icons.Default.Info,
            title = R.string.dialog_title_libraries,
            message = stringResource(R.string.dialog_message_libraries),
        )

        SettingsMenuLink(
            colors = settingsTileColors(),
            title = { Text(text = stringResource(R.string.settings_tip_title)) },
            subtitle = { Text(text = stringResource(R.string.settings_tip_subtitle)) },
            icon = { Icon(imageVector = Icons.Filled.MonetizationOn, contentDescription = stringResource(R.string.settings_tip_title)) },
            onClick = {
                uriHandler.openUri(Constants.Misc.KO_FI_LINK)
                askForTip = false
                PrefManager.tipped = !askForTip
            },
        )

        SettingsSwitch(
            colors = settingsTileColorsAlt(),
            state = askForTip,
            title = { Text(text = stringResource(R.string.settings_show_tip_title)) },
            subtitle = { Text(text = stringResource(R.string.settings_show_tip_subtitle)) },
            onCheckedChange = {
                askForTip = it
                PrefManager.tipped = !askForTip
            },
        )

        SettingsMenuLink(
            colors = settingsTileColors(),
            title = { Text(text = stringResource(R.string.settings_show_source_title)) },
            subtitle = { Text(text = stringResource(R.string.settings_show_source_subtitle)) },
            onClick = { uriHandler.openUri(Constants.Misc.GITHUB_LINK) },
        )

        SettingsMenuLink(
            colors = settingsTileColors(),
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/screen/settings/SettingsGroupInfo.kt
            title = { Text(text = "Libraries Used") },
            subtitle = { Text(text = "See what technologies make GameNative possible") },
=======
            title = { Text(text = stringResource(R.string.settings_show_libraries_title)) },
            subtitle = { Text(text = stringResource(R.string.settings_show_libraries_subtitle)) },
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/screen/settings/SettingsGroupInfo.kt
            onClick = { showLibrariesDialog = true },
        )

        SettingsMenuLink(
            colors = settingsTileColors(),
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/screen/settings/SettingsGroupInfo.kt
            title = { Text(text = "Privacy Policy") },
            subtitle = { Text(text = "Opens a link to GameNative's privacy policy") },
            onClick = {
                uriHandler.openUri(Constants.Misc.PRIVACY_LINK)
            },
=======
            title = { Text(text = stringResource(R.string.settings_show_privacy_title)) },
            subtitle = { Text(text = stringResource(R.string.settings_show_privacy_subtitle)) },
            onClick = { uriHandler.openUri(Constants.Misc.PRIVACY_LINK) },
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/screen/settings/SettingsGroupInfo.kt
        )
    }
}
