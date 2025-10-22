package zx.studio.indexeddb

external interface IDBTransaction {
    fun objectStore(storeName: String): IDBObjectStore
}
