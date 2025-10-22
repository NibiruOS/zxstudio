package zx.studio.indexeddb

external interface IDBFactory {
    fun open(dbName: String, dbVersion: Int): IDBOpenDBRequest

}
