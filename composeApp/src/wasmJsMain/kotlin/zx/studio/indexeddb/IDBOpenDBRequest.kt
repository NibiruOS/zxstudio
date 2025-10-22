package zx.studio.indexeddb

import org.w3c.dom.events.Event


external interface IDBOpenDBRequest {
    val result: IDBDatabase
    var onsuccess: (Event) -> Unit
    var onerror: (Event) -> Unit
    var onupgradeneeded: (Event) -> Unit
}
