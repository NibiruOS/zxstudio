package zx.studio.impl.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.vinceglb.filekit.core.FileKit
import io.github.vinceglb.filekit.core.PickerMode
import io.github.vinceglb.filekit.core.PickerType.File
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import zx.studio.api.buisiness.SnapshotManager
import zx.studio.core.file.SnapshotFileType

@OptIn(ExperimentalUnsignedTypes::class)
@Composable
fun SnapshotView(nav: Nav, name: String) {
    val manager = koinInject<SnapshotManager>()
    val coroutineScope = rememberCoroutineScope()

    MaterialTheme {
        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Snapshot")
            Text(name)

            for (fileType in SnapshotFileType.entries) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {

                    Button(onClick = {
                        coroutineScope.launch {
                            val snapshot = manager.findByName(name)
                            FileKit.saveFile(
                                baseName = name,
                                extension = fileType.extension,
                                bytes = fileType.fromSnapshot(snapshot)
                                    .toUByteArray()
                                    .toByteArray()
                            )
                        }
                    }) {
                        Text("Save ${fileType.extension.uppercase()}")
                    }
                    Button(onClick = {
                        coroutineScope.launch {
                            FileKit.pickFile(File(listOf(fileType.extension)), PickerMode.Single)?.apply {
                                manager.save(
                                    name,
                                    fileType.toSnapshot(
                                        readBytes()
                                            .toUByteArray()
                                            .toList()
                                    )
                                )
                            }
                        }
                    }) {
                        Text("Load ${fileType.extension.uppercase()}")
                    }
                }
            }
            Button(onClick = nav::back) {
                Text("Back")
            }
        }
    }
}