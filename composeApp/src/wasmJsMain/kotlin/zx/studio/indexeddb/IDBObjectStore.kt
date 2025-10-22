@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.indexeddb

external interface IDBObjectStore {
    fun put(item: JsAny, key: String): IDBRequest
    fun get(key: String): IDBRequest
    fun getAll(): IDBRequest
}
