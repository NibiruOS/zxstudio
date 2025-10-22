package zx.studio

import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import zx.studio.di.commonModule
import zx.studio.di.platformModule
import zx.studio.impl.ui.Navigation

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(commonModule(), platformModule())
    }) {
        Navigation()
//
//        val coroutineScope = rememberCoroutineScope()
//        val snapshotManager: SnapshotManager = koinInject()
//        MaterialTheme {
//            var showContent by remember { mutableStateOf(false) }
//            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
//                Button(onClick = {
//                    showContent = !showContent
//                    coroutineScope.launch {
//                        snapshotManager.save(Snapshot())
//                    }
//                }) {
//                    Text("Click me!")
//                }
//                AnimatedVisibility(showContent) {
//                    val greeting = remember { Greeting().greet() }
//                    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
//                        Image(painterResource(Res.drawable.compose_multiplatform), null)
//                        Text("Compose: $greeting")
//                    }
//                }
//            }
//        }
    }
}