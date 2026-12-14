package app.gamenative.ui.component.dialog

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ViewList
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/component/dialog/ContainerConfigDialog.kt
import app.gamenative.R
import app.gamenative.ui.component.dialog.state.MessageDialogState
import app.gamenative.ui.component.settings.SettingsCPUList
import app.gamenative.ui.component.settings.SettingsCenteredLabel
import app.gamenative.ui.component.settings.SettingsEnvVars
import app.gamenative.ui.component.settings.SettingsListDropdown
import app.gamenative.ui.component.settings.SettingsMultiListDropdown
import app.gamenative.ui.theme.settingsTileColors
import app.gamenative.ui.theme.settingsTileColorsAlt
import app.gamenative.utils.ContainerUtils
=======
import com.OxGames.Pluvia.R
import com.OxGames.Pluvia.enums.DialogType
import com.OxGames.Pluvia.ui.component.dialog.state.MessageDialogState
import com.OxGames.Pluvia.ui.component.settings.SettingsCPUList
import com.OxGames.Pluvia.ui.component.settings.SettingsCenteredLabel
import com.OxGames.Pluvia.ui.component.settings.SettingsEnvVars
import com.OxGames.Pluvia.ui.component.settings.SettingsListDropdown
import com.OxGames.Pluvia.ui.theme.settingsTileColors
import com.OxGames.Pluvia.ui.theme.settingsTileColorsAlt
import com.OxGames.Pluvia.utils.ContainerUtils
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/component/dialog/ContainerConfigDialog.kt
import com.alorma.compose.settings.ui.SettingsGroup
import com.alorma.compose.settings.ui.SettingsMenuLink
import com.alorma.compose.settings.ui.SettingsSwitch
import com.winlator.box86_64.Box86_64PresetManager
import com.winlator.container.Container
import com.winlator.container.ContainerData
import com.winlator.core.KeyValueSet
import com.winlator.core.StringUtils
import com.winlator.core.envvars.EnvVarInfo
import com.winlator.core.envvars.EnvVars
import com.winlator.core.envvars.EnvVarSelectionType
import com.winlator.core.DefaultVersion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContainerConfigDialog(
    visible: Boolean = true,
    default: Boolean = false,
    title: String,
    initialConfig: ContainerData = ContainerData(),
    onDismiss: () -> Unit,
    onSave: (ContainerData) -> Unit,
    onReset: (ContainerData) -> Unit,
) {
    if (visible) {
        val context = LocalContext.current

        var config by rememberSaveable(initialConfig, stateSaver = ContainerData.Saver) {
            mutableStateOf(initialConfig)
        }

        val screenSizes = stringArrayResource(R.array.screen_size_entries).toList()
        val graphicsDrivers = stringArrayResource(R.array.graphics_driver_entries).toList()
        val dxWrappers = stringArrayResource(R.array.dxwrapper_entries).toList()
        val dxvkVersions = stringArrayResource(R.array.dxvk_version_entries).toList()
        val audioDrivers = stringArrayResource(R.array.audio_driver_entries).toList()
        val gpuCards = ContainerUtils.getGPUCards(context)
        val renderingModes = stringArrayResource(R.array.offscreen_rendering_modes).toList()
        val videoMemSizes = stringArrayResource(R.array.video_memory_size_entries).toList()
        val mouseWarps = stringArrayResource(R.array.mouse_warp_override_entries).toList()
        val winCompOpts = stringArrayResource(R.array.win_component_entries).toList()
        val box64Versions = stringArrayResource(R.array.box64_version_entries).toList()
        val box64Presets = Box86_64PresetManager.getPresets("box64", context)
        val startupSelectionEntries = stringArrayResource(R.array.startup_selection_entries).toList()
        val turnipVersions = stringArrayResource(R.array.turnip_version_entries).toList()
        val virglVersions = stringArrayResource(R.array.virgl_version_entries).toList()
        val zinkVersions = stringArrayResource(R.array.zink_version_entries).toList()

        var screenSizeIndex by rememberSaveable {
            val searchIndex = screenSizes.indexOfFirst { it.contains(config.screenSize) }
            mutableIntStateOf(if (searchIndex > 0) searchIndex else 0)
        }
        var customScreenWidth by rememberSaveable {
            val searchIndex = screenSizes.indexOfFirst { it.contains(config.screenSize) }
            mutableStateOf(if (searchIndex <= 0) config.screenSize.split("x")[0] else "")
        }
        var customScreenHeight by rememberSaveable {
            val searchIndex = screenSizes.indexOfFirst { it.contains(config.screenSize) }
            mutableStateOf(if (searchIndex <= 0) config.screenSize.split("x")[1] else "")
        }
        var graphicsDriverIndex by rememberSaveable {
            val driverIndex = graphicsDrivers.indexOfFirst { StringUtils.parseIdentifier(it) == config.graphicsDriver }
            mutableIntStateOf(if (driverIndex >= 0) driverIndex else 0)
        }

        // Function to get the appropriate version list based on the selected graphics driver
        fun getVersionsForDriver(): List<String> {
            val driverType = StringUtils.parseIdentifier(graphicsDrivers[graphicsDriverIndex])
            return when (driverType) {
                "turnip" -> turnipVersions
                "virgl" -> virglVersions
                else -> zinkVersions
            }
        }

        var graphicsDriverVersionIndex by rememberSaveable {
            // Find the version in the list that matches the configured version
            val version = config.graphicsDriverVersion
            val driverIndex = if (version.isEmpty()) {
                0 // Default
            } else {
                // Try to find the version in the list
                val index = getVersionsForDriver().indexOfFirst { it == version }
                if (index >= 0) index else 0
            }
            mutableIntStateOf(driverIndex)
        }
        var dxWrapperIndex by rememberSaveable {
            val driverIndex = dxWrappers.indexOfFirst { StringUtils.parseIdentifier(it) == config.dxwrapper }
            mutableIntStateOf(if (driverIndex >= 0) driverIndex else 0)
        }
        var dxvkVersionIndex by rememberSaveable {
            val rawConfig = config.dxwrapperConfig
            val kvs = KeyValueSet(rawConfig)

            val configuredVersion = kvs.get("version") // Direct call to get()

            // Find index where the parsed display string matches the configured version
            val foundIndex = dxvkVersions.indexOfFirst {
                val parsedDisplay = StringUtils.parseIdentifier(it)
                val match = parsedDisplay == configuredVersion
                match
            }

            // Use found index, or fallback to the app's default DXVK version, or 0 if not found
            val defaultVersion = DefaultVersion.DXVK
            val defaultIndex = dxvkVersions.indexOfFirst {
                StringUtils.parseIdentifier(it) == defaultVersion
            }.coerceAtLeast(0)
            val finalIndex = if (foundIndex >= 0) foundIndex else defaultIndex
            mutableIntStateOf(finalIndex)
        }
        // When DXVK version defaults to an 'async' build, enable DXVK_ASYNC by default
        LaunchedEffect(dxvkVersionIndex) {
            val version = StringUtils.parseIdentifier(dxvkVersions[dxvkVersionIndex])
            val envSet = EnvVars(config.envVars)
            if (version.contains("async", ignoreCase = true)) {
                envSet.put("DXVK_ASYNC", "1")
            } else {
                envSet.remove("DXVK_ASYNC")
            }
            config = config.copy(envVars = envSet.toString())
        }
        var audioDriverIndex by rememberSaveable {
            val driverIndex = audioDrivers.indexOfFirst { StringUtils.parseIdentifier(it) == config.audioDriver }
            mutableIntStateOf(if (driverIndex >= 0) driverIndex else 0)
        }
        var gpuNameIndex by rememberSaveable {
            val gpuInfoIndex = gpuCards.values.indexOfFirst { it.deviceId == config.videoPciDeviceID }
            mutableIntStateOf(if (gpuInfoIndex >= 0) gpuInfoIndex else 0)
        }
        var renderingModeIndex by rememberSaveable {
            val index = renderingModes.indexOfFirst { it.lowercase() == config.offScreenRenderingMode }
            mutableIntStateOf(if (index >= 0) index else 0)
        }
        var videoMemIndex by rememberSaveable {
            val index = videoMemSizes.indexOfFirst { StringUtils.parseNumber(it) == config.videoMemorySize }
            mutableIntStateOf(if (index >= 0) index else 0)
        }
        var mouseWarpIndex by rememberSaveable {
            val index = mouseWarps.indexOfFirst { it.lowercase() == config.mouseWarpOverride }
            mutableIntStateOf(if (index >= 0) index else 0)
        }

        var msgDialogState by rememberSaveable(stateSaver = MessageDialogState.Saver) {
            mutableStateOf(MessageDialogState(false))
        }
        var showEnvVarCreateDialog by rememberSaveable { mutableStateOf(false) }

        var launchParams by rememberSaveable { mutableStateOf(config.launchParams) }

        val applyScreenSizeToConfig: () -> Unit = {
            val screenSize = if (screenSizeIndex == 0) {
                if (customScreenWidth.isNotEmpty() && customScreenHeight.isNotEmpty()) {
                    "${customScreenWidth}x$customScreenHeight"
                } else {
                    config.screenSize
                }
            } else {
                screenSizes[screenSizeIndex].split(" ")[0]
            }
            config = config.copy(screenSize = screenSize)
        }

        val onDismissCheck: () -> Unit = {
            if (initialConfig != config) {
                msgDialogState = MessageDialogState(
                    visible = true,
                    type = DialogType.CONTAINER_DISCARD,
                    title = R.string.dialog_title_unsaved_changes,
                    message = context.getString(R.string.dialog_message_unsaved_changes),
                    confirmBtnText = R.string.discard,
                    dismissBtnText = R.string.cancel,
                )
            } else {
                onDismiss()
            }
        }

        val onDismissRequest: (() -> Unit)?
        val onDismissClick: (() -> Unit)?
        val onConfirmClick: (() -> Unit)?
        when (msgDialogState.type) {
            DialogType.CONTAINER_DISCARD -> {
                onConfirmClick = {
                    onDismiss()
                    msgDialogState = MessageDialogState(visible = false)
                }
                onDismissRequest = { msgDialogState = MessageDialogState(visible = false) }
                onDismissClick = { msgDialogState = MessageDialogState(visible = false) }
            }

            DialogType.CONTAINER_RESET -> {
                onConfirmClick = {
                    onReset(config)
                    msgDialogState = MessageDialogState(visible = false)
                }
                onDismissRequest = { msgDialogState = MessageDialogState(visible = false) }
                onDismissClick = { msgDialogState = MessageDialogState(visible = false) }
            }

            else -> {
                onDismissRequest = null
                onDismissClick = null
                onConfirmClick = null
            }
        }

        MessageDialog(
            visible = msgDialogState.visible,
            onDismissRequest = onDismissRequest,
            onConfirmClick = onConfirmClick,
            confirmBtnText = msgDialogState.confirmBtnText,
            onDismissClick = onDismissClick,
            dismissBtnText = msgDialogState.dismissBtnText,
            icon = msgDialogState.type.icon,
            title = msgDialogState.title,
            message = msgDialogState.message,
        )

        if (showEnvVarCreateDialog) {
            var envVarName by rememberSaveable { mutableStateOf("") }
            var envVarValue by rememberSaveable { mutableStateOf("") }
            AlertDialog(
                onDismissRequest = { showEnvVarCreateDialog = false },
                title = { Text(text = stringResource(R.string.dialog_title_new_env_variable)) },
                text = {
                    var knownVarsMenuOpen by rememberSaveable { mutableStateOf(false) }
                    Column {
                        Row {
                            OutlinedTextField(
                                value = envVarName,
                                onValueChange = { envVarName = it },
                                label = { Text(text = stringResource(R.string.name)) },
                                trailingIcon = {
                                    IconButton(
                                        onClick = { knownVarsMenuOpen = true },
                                        content = {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Outlined.ViewList,
                                                contentDescription = stringResource(R.string.desc_container_known_variable_name),
                                            )
                                        },
                                    )
                                },
                            )
                            DropdownMenu(
                                expanded = knownVarsMenuOpen,
                                onDismissRequest = { knownVarsMenuOpen = false },
                            ) {
                                val knownEnvVars = EnvVarInfo.KNOWN_ENV_VARS.values.filter {
                                    !config.envVars.contains("${it.identifier}=")
                                }
                                if (knownEnvVars.isNotEmpty()) {
                                    for (knownVariable in knownEnvVars) {
                                        DropdownMenuItem(
                                            text = { Text(knownVariable.identifier) },
                                            onClick = {
                                                envVarName = knownVariable.identifier
                                                knownVarsMenuOpen = false
                                            },
                                        )
                                    }
                                } else {
                                    DropdownMenuItem(
                                        text = { Text(text = stringResource(R.string.container_no_more_variables)) },
                                        onClick = {},
                                    )
                                }
                            }
                        }
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/component/dialog/ContainerConfigDialog.kt
                        val selectedEnvVarInfo = EnvVarInfo.KNOWN_ENV_VARS[envVarName]
                        if (selectedEnvVarInfo?.selectionType == EnvVarSelectionType.MULTI_SELECT) {
                            var multiSelectedIndices by remember { mutableStateOf(listOf<Int>()) }
                            SettingsMultiListDropdown(
                                enabled = true,
                                values = multiSelectedIndices,
                                items = selectedEnvVarInfo.possibleValues,
                                fallbackDisplay = "",
                                onItemSelected = { index ->
                                    val newIndices = if (multiSelectedIndices.contains(index)) {
                                        multiSelectedIndices.filter { it != index }
                                    } else {
                                        multiSelectedIndices + index
                                    }
                                    multiSelectedIndices = newIndices
                                    envVarValue = newIndices.joinToString(",") { selectedEnvVarInfo.possibleValues[it] }
                                },
                                title = { Text(text = "Value") },
                                colors = settingsTileColors(),
                            )
                        } else {
                            OutlinedTextField(
                                value = envVarValue,
                                onValueChange = { envVarValue = it },
                                label = { Text(text = "Value") },
                            )
                        }
=======
                        OutlinedTextField(
                            value = envVarValue,
                            onValueChange = { envVarValue = it },
                            label = { Text(text = stringResource(R.string.value)) },
                        )
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/component/dialog/ContainerConfigDialog.kt
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showEnvVarCreateDialog = false },
                        content = { Text(text = stringResource(R.string.cancel)) },
                    )
                },
                confirmButton = {
                    TextButton(
                        enabled = envVarName.isNotEmpty(),
                        onClick = {
                            val envVars = EnvVars(config.envVars)
                            envVars.put(envVarName, envVarValue)
                            config = config.copy(envVars = envVars.toString())
                            showEnvVarCreateDialog = false
                        },
                        content = { Text(text = stringResource(R.string.ok)) },
                    )
                },
            )
        }

        Dialog(
            onDismissRequest = onDismissCheck,
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnClickOutside = false,
            ),
            content = {
                val scrollState = rememberScrollState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    text = "$title${if (initialConfig != config) "*" else ""}",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                            navigationIcon = {
                                IconButton(
                                    onClick = onDismissCheck,
                                    content = { Icon(Icons.Default.Close, null) },
                                )
                            },
                            actions = {
                                IconButton(
                                    onClick = {
                                        msgDialogState = MessageDialogState(
                                            visible = true,
                                            type = DialogType.CONTAINER_RESET,
                                            title = R.string.dialog_title_reset_container,
                                            message = context.getString(R.string.dialog_message_reset_container, title),
                                            confirmBtnText = R.string.reset,
                                            dismissBtnText = R.string.cancel,
                                        )
                                    },
                                    content = { Icon(Icons.Default.RestartAlt, null) },
                                )
                                IconButton(
                                    onClick = { onSave(config) },
                                    content = { Icon(Icons.Default.Save, null) },
                                )
                            },
                        )
                    },
                ) { paddingValues ->
                    Column(
                        modifier = Modifier
                            .verticalScroll(scrollState)
                            .padding(
                                top = WindowInsets.statusBars
                                    .asPaddingValues()
                                    .calculateTopPadding() + paddingValues.calculateTopPadding(),
                                bottom = 32.dp + paddingValues.calculateBottomPadding(),
                                start = paddingValues.calculateStartPadding(LayoutDirection.Ltr),
                                end = paddingValues.calculateEndPadding(LayoutDirection.Ltr),
                            )
                            .fillMaxSize(),
                    ) {
                        SettingsGroup(
                            title = { Text(text = stringResource(R.string.general)) },
                        ) {
                            OutlinedTextField(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                                value = config.executablePath,
                                onValueChange = { config = config.copy(executablePath = it) },
                                label = { Text(text = "Executable Path") },
                                placeholder = { Text(text = "e.g., path\\to\\exe") },
                            )
                            OutlinedTextField(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                                value = config.execArgs,
                                onValueChange = { config = config.copy(execArgs = it) },
                                label = { Text(text = "Exec Arguments") },
                                placeholder = { Text(text = "Example: -dx11") },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_screen_size)) },
                                value = screenSizeIndex,
                                items = screenSizes,
                                onItemSelected = {
                                    screenSizeIndex = it
                                    applyScreenSizeToConfig()
                                },
                                action = if (screenSizeIndex == 0) {
                                    {
                                        Row {
                                            OutlinedTextField(
                                                modifier = Modifier.width(128.dp),
                                                value = customScreenWidth,
                                                onValueChange = {
                                                    customScreenWidth = it
                                                    applyScreenSizeToConfig()
                                                },
                                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                                label = { Text(text = stringResource(R.string.width)) },
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                modifier = Modifier.align(Alignment.CenterVertically),
                                                text = "x",
                                                style = TextStyle(fontSize = 16.sp),
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            OutlinedTextField(
                                                modifier = Modifier.width(128.dp),
                                                value = customScreenHeight,
                                                onValueChange = {
                                                    customScreenHeight = it
                                                    applyScreenSizeToConfig()
                                                },
                                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                                label = { Text(text = stringResource(R.string.height)) },
                                            )
                                        }
                                    }
                                } else {
                                    null
                                },
                            )
                            // TODO: add way to pick driver version
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_gpu_driver)) },
                                value = graphicsDriverIndex,
                                items = graphicsDrivers,
                                onItemSelected = {
                                    graphicsDriverIndex = it
                                    config = config.copy(graphicsDriver = StringUtils.parseIdentifier(graphicsDrivers[it]))
                                    // Reset version index when driver changes
                                    graphicsDriverVersionIndex = 0
                                    config = config.copy(graphicsDriverVersion = "")
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = "Graphics Driver Version") },
                                value = graphicsDriverVersionIndex,
                                items = getVersionsForDriver(),
                                onItemSelected = {
                                    graphicsDriverVersionIndex = it
                                    // Get the version directly from the selected item
                                    val selectedVersion = if (it == 0) {
                                        "" // Default
                                    } else {
                                        getVersionsForDriver()[it]
                                    }
                                    config = config.copy(graphicsDriverVersion = selectedVersion)
                                },
                            )
                            // TODO: add way to pick DXVK version
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_dxvk_wrapper)) },
                                value = dxWrapperIndex,
                                items = dxWrappers,
                                onItemSelected = {
                                    dxWrapperIndex = it
                                    config = config.copy(dxwrapper = StringUtils.parseIdentifier(dxWrappers[it]))
                                },
                            )
                            // DXVK Version Dropdown (Corrected to use SettingsListDropdown properly)
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.dxvk_version)) },
                                value = dxvkVersionIndex,
                                items = dxvkVersions,
                                onItemSelected = {
                                    dxvkVersionIndex = it
                                    val version = StringUtils.parseIdentifier(dxvkVersions[it])
                                    // Update dxwrapperConfig
                                    val currentDxvkConfig = KeyValueSet(config.dxwrapperConfig)
                                    currentDxvkConfig.put("version", version)
                                    // Auto-manage DXVK_ASYNC env var
                                    val envVarsSet = EnvVars(config.envVars)
                                    if (version.contains("async", ignoreCase = true)) {
                                        envVarsSet.put("DXVK_ASYNC", "1")
                                    } else {
                                        envVarsSet.remove("DXVK_ASYNC")
                                    }
                                    // Save both config and envVars
                                    config = config.copy(
                                        dxwrapperConfig = currentDxvkConfig.toString(),
                                        envVars = envVarsSet.toString()
                                    )
                                },
                            )
                            // Audio Driver Dropdown
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_audio_driver)) },
                                value = audioDriverIndex,
                                items = audioDrivers,
                                onItemSelected = {
                                    audioDriverIndex = it
                                    config = config.copy(audioDriver = StringUtils.parseIdentifier(audioDrivers[it]))
                                },
                            )
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = stringResource(R.string.container_show_fps)) },
                                state = config.showFPS,
                                onCheckedChange = {
                                    config = config.copy(showFPS = it)
                                },
                            )
                        }
<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/component/dialog/ContainerConfigDialog.kt
                        SettingsGroup(title = { Text(text = "Controller") }) {
                            if (!default) {
                                SettingsSwitch(
                                    colors = settingsTileColorsAlt(),
                                    title = { Text(text = "Use SDL API") },
                                    state = config.sdlControllerAPI,
                                    onCheckedChange = {
                                        config = config.copy(sdlControllerAPI = it)
                                    },
                                )
                            }
                            // Enable XInput API
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = "Enable XInput API") },
                                state = config.enableXInput,
                                onCheckedChange = {
                                    config = config.copy(enableXInput = it)
                                }
                            )
                            // Enable DirectInput API
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = "Enable DirectInput API") },
                                state = config.enableDInput,
                                onCheckedChange = {
                                    config = config.copy(enableDInput = it)
                                }
                            )
                            // DirectInput Mapper Type
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = "DirectInput Mapper Type") },
                                value = if (config.dinputMapperType == 1.toByte()) 0 else 1,
                                items = listOf("Standard", "XInput Mapper"),
                                onItemSelected = { index ->
                                    config = config.copy(dinputMapperType = if (index == 0) 1 else 2)
                                }
                            )
                            // Disable external mouse input
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = "Disable Mouse Input") },
                                state = config.disableMouseInput,
                                onCheckedChange = { config = config.copy(disableMouseInput = it) }
                            )
                        }
                        SettingsGroup(title = { Text(text = "Wine Configuration") }) {
=======
                        SettingsGroup(title = { Text(text = stringResource(R.string.container_group_wine_config)) }) {
>>>>>>> pluvia/master:app/src/main/java/com/OxGames/Pluvia/ui/component/dialog/ContainerConfigDialog.kt
                            // TODO: add desktop settings
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_gpu_name)) },
                                subtitle = { Text(text = stringResource(R.string.container_wined3d)) },
                                value = gpuNameIndex,
                                items = gpuCards.values.map { it.name },
                                onItemSelected = {
                                    gpuNameIndex = it
                                    config = config.copy(videoPciDeviceID = gpuCards.values.toList()[it].deviceId)
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_offscreen_rendering_mode)) },
                                subtitle = { Text(text = stringResource(R.string.container_wined3d)) },
                                value = renderingModeIndex,
                                items = renderingModes,
                                onItemSelected = {
                                    renderingModeIndex = it
                                    config = config.copy(offScreenRenderingMode = renderingModes[it].lowercase())
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_video_memory_size)) },
                                subtitle = { Text(text = stringResource(R.string.container_wined3d)) },
                                value = videoMemIndex,
                                items = videoMemSizes,
                                onItemSelected = {
                                    videoMemIndex = it
                                    config = config.copy(videoMemorySize = StringUtils.parseNumber(videoMemSizes[it]))
                                },
                            )
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = stringResource(R.string.container_enable_csmt)) },
                                subtitle = { Text(text = stringResource(R.string.container_wined3d)) },
                                state = config.csmt,
                                onCheckedChange = {
                                    config = config.copy(csmt = it)
                                },
                            )
                            SettingsSwitch(
                                colors = settingsTileColorsAlt(),
                                title = { Text(text = stringResource(R.string.container_enable_strict_shader)) },
                                subtitle = { Text(text = stringResource(R.string.container_wined3d)) },
                                state = config.strictShaderMath,
                                onCheckedChange = {
                                    config = config.copy(strictShaderMath = it)
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_mouse_warp)) },
                                subtitle = { Text(text = stringResource(R.string.container_direct_input)) },
                                value = mouseWarpIndex,
                                items = mouseWarps,
                                onItemSelected = {
                                    mouseWarpIndex = it
                                    config = config.copy(mouseWarpOverride = mouseWarps[it].lowercase())
                                },
                            )
                        }
                        SettingsGroup(title = { Text(text = stringResource(R.string.container_group_win_components)) }) {
                            for (wincomponent in KeyValueSet(config.wincomponents)) {
                                val compId = wincomponent[0]
                                val compName = winComponentsItemTitle(compId)
                                val compValue = wincomponent[1].toInt()
                                SettingsListDropdown(
                                    colors = settingsTileColors(),
                                    title = { Text(compName) },
                                    subtitle = {
                                        val res = if (compId.startsWith("direct")) R.string.directx else R.string.general
                                        Text(text = stringResource(res))
                                    },
                                    value = compValue,
                                    items = winCompOpts,
                                    onItemSelected = {
                                        config = config.copy(
                                            wincomponents = config.wincomponents.replace("$compId=$compValue", "$compId=$it"),
                                        )
                                    },
                                )
                            }
                        }
                        SettingsGroup(title = { Text(text = stringResource(R.string.container_group_env_vars)) }) {
                            val envVars = EnvVars(config.envVars)
                            if (config.envVars.isNotEmpty()) {
                                SettingsEnvVars(
                                    colors = settingsTileColors(),
                                    envVars = envVars,
                                    onEnvVarsChange = {
                                        config = config.copy(envVars = it.toString())
                                    },
                                    knownEnvVars = EnvVarInfo.KNOWN_ENV_VARS,
                                    envVarAction = {
                                        IconButton(
                                            onClick = {
                                                envVars.remove(it)
                                                config = config.copy(
                                                    envVars = envVars.toString(),
                                                )
                                            },
                                            content = {
                                                Icon(
                                                    imageVector = Icons.Filled.Delete,
                                                    contentDescription = stringResource(R.string.desc_delete_variable),
                                                )
                                            },
                                        )
                                    },
                                )
                            } else {
                                SettingsCenteredLabel(
                                    colors = settingsTileColors(),
                                    title = { Text(text = stringResource(R.string.container_no_env_variables)) },
                                )
                            }
                            SettingsMenuLink(
                                title = {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.AddCircleOutline,
                                            contentDescription = stringResource(R.string.desc_add_env_variable),
                                        )
                                    }
                                },
                                onClick = {
                                    showEnvVarCreateDialog = true
                                },
                            )
                        }
                        SettingsGroup(title = { Text(text = stringResource(R.string.container_group_drives)) }) {
                            // TODO: make the game drive un-deletable
                            // val directoryLauncher = rememberLauncherForActivityResult(
                            //     ActivityResultContracts.OpenDocumentTree()
                            // ) { uri ->
                            //     uri?.let {
                            //         // Handle the selected directory URI
                            //         val driveLetter = Container.getNextAvailableDriveLetter(config.drives)
                            //         config = config.copy(drives = "${config.drives}$driveLetter:${uri.path}")
                            //     }
                            // }

                            if (config.drives.isNotEmpty()) {
                                for (drive in Container.drivesIterator(config.drives)) {
                                    val driveLetter = drive[0]
                                    val drivePath = drive[1]
                                    SettingsMenuLink(
                                        colors = settingsTileColors(),
                                        title = { Text(text = driveLetter) },
                                        subtitle = { Text(text = drivePath) },
                                        onClick = {},
                                        // action = {
                                        //     IconButton(
                                        //         onClick = {
                                        //             config = config.copy(
                                        //                 drives = config.drives.replace("$driveLetter:$drivePath", ""),
                                        //             )
                                        //         },
                                        //         content = { Icon(Icons.Filled.Delete, contentDescription = "Delete drive") },
                                        //     )
                                        // },
                                    )
                                }
                            } else {
                                SettingsCenteredLabel(
                                    colors = settingsTileColors(),
                                    title = { Text(text = stringResource(R.string.container_no_drives)) },
                                )
                            }

                            SettingsMenuLink(
                                title = {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center,
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.AddCircleOutline,
                                            contentDescription = stringResource(R.string.desc_add_env_variable),
                                        )
                                    }
                                },
                                onClick = {
                                    // TODO: add way to create new drive
                                    // directoryLauncher.launch(null)
                                    Toast.makeText(context, "Adding drives not yet available", Toast.LENGTH_LONG).show()
                                },
                            )
                        }
                        SettingsGroup(title = { Text(text = stringResource(R.string.container_group_launch_options)) }) {
                            OutlinedTextField(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 32.dp),
                                value = launchParams,
                                onValueChange = {
                                    launchParams = it
                                    config = config.copy(launchParams = it)
                                },
                            )
                        }
                        SettingsGroup(title = { Text(text = stringResource(R.string.advanced)) }) {
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_box64_version)) },
                                subtitle = { Text(text = stringResource(R.string.box64)) },
                                value = box64Versions.indexOfFirst { StringUtils.parseIdentifier(it) == config.box64Version },
                                items = box64Versions,
                                onItemSelected = {
                                    config = config.copy(
                                        box64Version = StringUtils.parseIdentifier(box64Versions[it]),
                                    )
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = "Box64 Preset") },
                                subtitle = { Text(text = stringResource(R.string.box64)) },
                                value = box64Presets.indexOfFirst { it.id == config.box64Preset },
                                items = box64Presets.map { it.name },
                                onItemSelected = {
                                    config = config.copy(
                                        box64Preset = box64Presets[it].id,
                                    )
                                },
                            )
                            SettingsListDropdown(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_startup_selection)) },
                                subtitle = { Text(text = stringResource(R.string.system)) },
                                value = config.startupSelection.toInt(),
                                items = startupSelectionEntries,
                                onItemSelected = {
                                    config = config.copy(
                                        startupSelection = it.toByte(),
                                    )
                                },
                            )
                            SettingsCPUList(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_proc_affinity)) },
                                value = config.cpuList,
                                onValueChange = {
                                    config = config.copy(
                                        cpuList = it,
                                    )
                                },
                            )
                            SettingsCPUList(
                                colors = settingsTileColors(),
                                title = { Text(text = stringResource(R.string.container_proc_affinity_32)) },
                                value = config.cpuListWoW64,
                                onValueChange = { config = config.copy(cpuListWoW64 = it) },
                            )
                        }
                    }
                }
            },
        )
    }
}

/**
 * Gets the component title for Win Components settings group.
 */
@Composable
private fun winComponentsItemTitle(string: String): String {
    val resource = when (string) {
        "direct3d" -> R.string.direct3d
        "directsound" -> R.string.directsound
        "directmusic" -> R.string.directmusic
        "directplay" -> R.string.directplay
        "directshow" -> R.string.directshow
        "directx" -> R.string.directx
        "vcrun2010" -> R.string.vcrun2010
        "wmdecoder" -> R.string.wmdecoder
        else -> throw IllegalArgumentException("No string res found for Win Components title: $string")
    }
    return stringResource(resource)
}

// won't render because of 'Environment' in Container
// @Preview
// @Preview
// @Composable
// private fun Preview_ContainerConfigDialog() {
//    PluviaTheme {
//        ContainerConfigDialog(
//            title = "Title",
//            initialConfig = ContainerData(),
//            onDismissRequest = {},
//            onSave = {},
//        )
//    }
// }
