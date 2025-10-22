@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.di

import org.koin.dsl.module
import zx.studio.api.data.ProgramDao
import zx.studio.api.data.SnapshotDao
import zx.studio.impl.data.IndexedDb
import zx.studio.impl.data.IndexedDbProgramDao
import zx.studio.impl.data.IndexedDbSnapshotDao

private const val SNAPSHOT_STORE = "Snapshot"
private const val PROGRAM_STORE = "Program"

actual fun platformModule() = module {
    single<IndexedDb> {
        IndexedDb("ZxStudio", 1, listOf(SNAPSHOT_STORE, PROGRAM_STORE))
    }
    single<SnapshotDao> { IndexedDbSnapshotDao(get(), SNAPSHOT_STORE) }
    single<ProgramDao> { IndexedDbProgramDao(get(), PROGRAM_STORE) }

}