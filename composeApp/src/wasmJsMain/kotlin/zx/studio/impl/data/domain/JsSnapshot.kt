@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.impl.data.domain

external interface JsSnapshot : JsAny {
    val name: String
    val memory: JsArray<JsNumber>
}

fun createSnapshot(name: String, memory: JsArray<JsNumber>): JsSnapshot = js("({ name: name, memory: memory })")
