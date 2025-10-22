@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.impl.data.domain

external interface JsProgram : JsAny {
    val name: String
    val type: Int
    val code: String
}

fun createProgram(name: String, type: Int, code: String): JsProgram = js("({ name: name, type: type, code: code })")
