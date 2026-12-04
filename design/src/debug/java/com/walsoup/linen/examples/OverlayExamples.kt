package com.walsoup.linen.examples

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.walsoup.linen.ActionButton
import com.walsoup.linen.ConfirmDialog
import com.walsoup.linen.LinenSheet
import com.walsoup.linen.LinenSnackbar
import com.walsoup.linen.SwitchLine

/** Destructive confirmation over the list. The dialog names what will be lost. */
@Composable
fun ConfirmDialogExample() {
    Box(Modifier.fillMaxSize()) {
        ListScreenExample()
        ConfirmDialog(
            title = "Delete this entry?",
            text = "North window and its notes will be removed from this device.",
            confirmLabel = "Delete",
            onConfirm = {},
            onDismiss = {},
            destructive = true,
        )
    }
}

/** Picker study. The sheet component owns the scrim, handle, and insets. */
@Composable
fun PickerSheetExample() {
    var chosen by remember {
        mutableStateOf(mapOf("Mail" to true, "Calendar" to true, "Tasks" to false, "Notes" to false))
    }
    Box(Modifier.fillMaxSize()) {
        SettingsScreenExample()
        LinenSheet(
            onDismiss = {},
            title = "Notify",
            lede = "Only the places you pick get a line when an entry changes.",
        ) {
            chosen.entries.forEachIndexed { i, (name, on) ->
                SwitchLine(
                    name,
                    checked = on,
                    onCheckedChange = { chosen = chosen + (name to it) },
                    showHairline = i < chosen.size - 1,
                )
            }
            Spacer(Modifier.height(16.dp))
            ActionButton("Done", onClick = {}, modifier = Modifier.fillMaxWidth())
        }
    }
}

/** Snackbar above the thumb-zone action. */
@Composable
fun SnackbarExample() {
    Box(Modifier.fillMaxSize()) {
        ListScreenExample()
        LinenSnackbar(
            message = "Entry copied.",
            actionLabel = "Undo",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 14.dp)
                .padding(bottom = 120.dp),
        )
    }
}
