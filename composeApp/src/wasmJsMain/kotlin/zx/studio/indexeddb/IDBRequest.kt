@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.indexeddb

import org.w3c.dom.events.Event

external interface IDBRequest {
    val result: JsAny
    val error: JsAny
    var onsuccess: (Event) -> Unit
    var onerror: (Event) -> Unit

}
