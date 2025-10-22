package zx.studio.impl.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog

@Composable
fun <T> Select(
    dialogText: String,
    elements: Sequence<T>,
    onDismissRequest: () -> Unit,
    onConfirmation: (T) -> Unit
) {
    Dialog(onDismissRequest = { onDismissRequest() }) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(dialogText)
            for (element in elements) {
                Button(
                    onClick = {
                        onConfirmation(element)
                        onDismissRequest()
                    }
                ) {
                    Text("$element")
                }
            }
            Button(onClick = onDismissRequest) {
                Text("Cancel")
            }
        }
    }
}
