package zx.studio.impl.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.vinceglb.filekit.core.FileKit
import io.github.vinceglb.filekit.core.PickerMode
import io.github.vinceglb.filekit.core.PickerType.File
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import zx.studio.api.buisiness.SnapshotManager
import zx.studio.core.file.SnapshotFileType
import zx.studio.core.memory.Snapshot

@OptIn(ExperimentalUnsignedTypes::class)
@Composable
fun SnapshotsView(nav: Nav) {
    val manager = koinInject<SnapshotManager>()
    val coroutineScope = rememberCoroutineScope()
    var names by remember { mutableStateOf(listOf<String>()) }
    var openNameDialog by remember { mutableStateOf(false) }

    fun refresh() {
        coroutineScope.launch {
            names = manager.allNames()
        }
    }

    refresh()

    MaterialTheme {
        if (openNameDialog) {
            Prompt("Enter Snapshot name", onDismissRequest = { openNameDialog = false }) { name ->
                coroutineScope.launch {
                    manager.save(name, Snapshot())
                    refresh()
                }
            }
        }

        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Snapshots")
            LazyColumn(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                items(names.size) { pos ->
                    val name = names[pos]
                    Button(
                        onClick = { nav.snapshot(name) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(name)
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(onClick = { openNameDialog = true }) {
                    Text("New")
                }
                for (fileType in SnapshotFileType.entries) {
                    Button(onClick = {
                        coroutineScope.launch {
                            FileKit.pickFile(File(listOf(fileType.extension)), PickerMode.Single)?.apply {
                                manager.save(
                                    name.removeExtension(fileType.extension),
                                    fileType.toSnapshot(
                                        readBytes()
                                            .toUByteArray()
                                            .toList()
                                    )
                                )
                                refresh()
                            }
                        }
                    }) {
                        Text("Load ${fileType.extension.uppercase()}")
                    }
                }
                Button(onClick = nav::back) {
                    Text("Back")
                }
            }
        }
    }
}