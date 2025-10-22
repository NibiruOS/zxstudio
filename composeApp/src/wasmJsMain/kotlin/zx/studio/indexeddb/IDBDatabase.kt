@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.indexeddb

external interface IDBDatabase {
    fun createObjectStore(storeName: String)
    fun transaction(storeName: String, mode: String): IDBTransaction
}
