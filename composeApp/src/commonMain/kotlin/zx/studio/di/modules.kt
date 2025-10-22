package zx.studio.di

import org.koin.core.module.Module
import org.koin.dsl.module
import zx.studio.api.buisiness.ProgramManager
import zx.studio.api.buisiness.SnapshotManager
import zx.studio.db.ZxDb
import zx.studio.impl.business.ProgramManagerImpl
import zx.studio.impl.business.SnapshotManagerImpl

fun commonModule() = module {
    single<SnapshotManager> { SnapshotManagerImpl(get()) }
    single<ProgramManager> { ProgramManagerImpl(get()) }

    single<ZxDb> { ZxDb.invoke(get()) }
    single { get<ZxDb>().snapshotQueries }
    single { get<ZxDb>().programQueries }
}

expect fun platformModule(): Module