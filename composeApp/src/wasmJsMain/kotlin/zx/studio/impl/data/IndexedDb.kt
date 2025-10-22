@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.impl.data

import zx.studio.indexeddb.IDBDatabase
import zx.studio.indexeddb.window
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import kotlin.js.JsArray

import kotlin.js.toList

/**
 * Wrapper para IndexedDB que funciona en el target wasmJs.
 * Usa JS interop para interactuar con las APIs nativas del navegador.
 */
class IndexedDb(
    private val dbName: String,
    private val dbVersion: Int,
    private val stores: List<String>
) {
    suspend fun putData(storeName: String, key: String, value: JsAny) {
        val db = openDb()
        val transaction = db.transaction(storeName, "readwrite")
        val store = transaction.objectStore(storeName)
        val request = store.put(value, key)

        suspendCoroutine { continuation ->
            request.onsuccess = { continuation.resume(Unit) }
            request.onerror = { continuation.resumeWithException(Exception("Error al guardar los datos")) }
        }
    }

    suspend fun <T> getData(storeName: String, key: String): T? {
        val db = openDb()
        val transaction = db.transaction(storeName, "readonly")
        val store = transaction.objectStore(storeName)
        val request = store.get(key)

        return suspendCoroutine { continuation ->
            request.onsuccess = {
                @Suppress("UNCHECKED_CAST")
                continuation.resume(request.result as T?)
            }
            request.onerror = {
                continuation.resumeWithException(Exception("Error al obtener los datos"))
            }
        }
    }

    suspend fun <T: JsAny?> getAllData(storeName: String): List<T> {
        val db = openDb()
        val transaction = db.transaction(storeName, "readonly")
        val store = transaction.objectStore(storeName)
        val request = store.getAll()

        return suspendCoroutine { continuation ->
            request.onsuccess = {
                @Suppress("UNCHECKED_CAST")
                val result = request.result as JsArray<T>
                continuation.resume(result.toList())
            }
            request.onerror = {
                continuation.resumeWithException(Exception("Error al leer todos los datos: ${request.error}"))
            }
        }
    }

    private suspend fun openDb(): IDBDatabase = suspendCoroutine { continuation ->
        val request = window.indexedDB.open(dbName, dbVersion)

        request.onsuccess = { event ->
            continuation.resume(request.result)
        }

        request.onerror = { event ->
            continuation.resumeWithException(Exception("Error al abrir la base de datos"))
        }

        request.onupgradeneeded = { event ->
            val db = request.result
//            if (db.objectStoreNames.contains("myStore")) {
//                db.deleteObjectStore("myStore")
//            }
            stores.forEach { db.createObjectStore(it) }
        }
    }
}
