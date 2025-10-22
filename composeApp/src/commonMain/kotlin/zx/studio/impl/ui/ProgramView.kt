package zx.studio.impl.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import io.github.vinceglb.filekit.core.FileKit
import io.github.vinceglb.filekit.core.PickerMode
import io.github.vinceglb.filekit.core.PickerType.File
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import zx.studio.api.buisiness.ProgramManager
import zx.studio.api.buisiness.SnapshotManager
import zx.studio.core.memory.code
import zx.studio.core.prg.basic.parser.BasicProgramParser
import zx.studio.core.prg.common.model.ProgramType

@Composable
fun ProgramView(nav: Nav, name: String) {
    val manager = koinInject<ProgramManager>()
    val snapshotManager = koinInject<SnapshotManager>()
    val coroutineScope = rememberCoroutineScope()
    var code by remember { mutableStateOf("") }
    var prgType by remember { mutableStateOf<ProgramType?>(null) }
    var errorMessage by remember { mutableStateOf("") }
    var maybeSnapshotsToApply by remember { mutableStateOf<List<String>?>(null) }

    if (prgType == null) {
        coroutineScope.launch {
            manager.findByName(name).apply {
                prgType = first
                code = second
            }
        }
    }

    prgType?.also { programType ->
        val parser = programType.parser()

        fun save(newCode: String) {
            code = newCode
            coroutineScope.launch {
                manager.save(name, programType, code)
            }
        }

        fun withError(callback: () -> Unit) {
            try {
                errorMessage = ""
                callback()
            } catch (e: Exception) {
                errorMessage = e.message ?: e.toString()
            }
        }

        MaterialTheme {
            maybeSnapshotsToApply?.also { snapshotsToApply ->
                Select(
                    "Select snapshot",
                    snapshotsToApply.asSequence(),
                    { maybeSnapshotsToApply = null }) { snapshotName ->
                    withError {
                        coroutineScope.launch {
                            val snapshot = snapshotManager.findByName(snapshotName);
                            val program = programType.parser().parse(code)
                            program.writeTo(snapshot)
                            snapshotManager.save(snapshotName, snapshot);
                        }
                    }
                }
            }

            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Program")
                Text(name)
                TextField(
                    value = code,
                    onValueChange = {
                        save(it)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    singleLine = false
                )
                Text(errorMessage)
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Button(onClick = {
                        withError {
                            parser.parse(code).apply {
                                save(source())
                            }
                        }

                    }) {
                        Text("Format")
                    }
                    if (parser is BasicProgramParser) {
                        Button(onClick = {
                            withError {
                                parser.parse(code)
                                    .renum().apply {
                                        save(source())
                                    }
                            }

                        }) {
                            Text("Renum")
                        }
                    }

                    Button(onClick = {
                        coroutineScope.launch {
                            FileKit.saveFile(
                                baseName = name,
                                extension = programType.extension,
                                bytes = code.toCharArray().map { it.code().toByte() }.toByteArray()
                            )
                        }
                    }) {
                        Text("Save")
                    }
                    Button(onClick = {
                        coroutineScope.launch {
                            FileKit.pickFile(File(listOf(programType.extension)), PickerMode.Single)?.apply {
                                val fileCode = readBytes().map { it.toInt().toChar() }.toCharArray().concatToString()
                                manager.save(
                                    name,
                                    prgType!!,
                                    fileCode
                                )
                                save(fileCode)
                            }
                        }
                    }) {
                        Text("Load")
                    }
                    Button(onClick = {
                        coroutineScope.launch {
                            maybeSnapshotsToApply = snapshotManager.allNames();
                        }
                    }) {
                        Text("Apply to Snapshot")
                    }
                    Button(onClick = nav::back) {
                        Text("Back")
                    }
                }
            }
        }
    }
}