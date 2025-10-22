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
import zx.studio.api.buisiness.ProgramManager
import zx.studio.core.prg.common.model.ProgramType

@Composable
fun ProgramsView(nav: Nav) {
    val manager = koinInject<ProgramManager>()
    val coroutineScope = rememberCoroutineScope()
    var names by remember { mutableStateOf(listOf<String>()) }
    var maybeOpenFileType by remember { mutableStateOf<ProgramType?>(null) }

    fun refresh() {
        coroutineScope.launch {
            names = manager.allNames()
        }
    }

    refresh()

    MaterialTheme {
        maybeOpenFileType?.also { openFileType ->
            Prompt(
                "Enter ${openFileType.description} Program name",
                onDismissRequest = { maybeOpenFileType = null }) { name ->
                coroutineScope.launch {
                    manager.save(name, openFileType, "")
                    refresh()
                }
            }
        }

        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Programs")
            LazyColumn(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                items(names.size) { pos ->
                    val name = names[pos]
                    Button(
                        onClick = { nav.program(name) },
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
                for (programType in ProgramType.entries) {
                    Button(onClick = { maybeOpenFileType = programType }) {
                        Text("New ${programType.description}")
                    }
                    Button(onClick = {
                        coroutineScope.launch {
                            FileKit.pickFile(File(listOf(programType.extension)), PickerMode.Single)?.apply {
                                val fileCode = readBytes().map { it.toInt().toChar() }.toCharArray().concatToString()
                                manager.save(
                                    name.removeExtension(programType.extension),
                                    programType,
                                    fileCode
                                )
                                refresh()
                            }
                        }
                    }) {
                        Text("Load ${programType.extension.uppercase()}")
                    }
                }

                Button(onClick = nav::back) {
                    Text("Back")
                }
            }
        }
    }
}