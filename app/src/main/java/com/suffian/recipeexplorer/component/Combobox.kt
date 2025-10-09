package com.suffian.recipeexplorer.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> Combobox(options: List<T>, builder: (T) -> String, onSelected: (T) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val selectedOption = remember { mutableStateOf<T?>(null) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        Row() {
            Text(
                text = if (selectedOption == null) {
                    "Please Select"
                } else {
                    builder?.invoke(selectedOption!!)
                },
                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = @Composable { Text(option.toString()) },
                    onClick = {
                        textFieldState = option
                        expanded = false
                    }
                )
            }
        }
    }
}