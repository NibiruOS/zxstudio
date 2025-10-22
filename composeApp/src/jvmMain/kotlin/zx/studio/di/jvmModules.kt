package zx.studio.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import kotlinx.coroutines.runBlocking
import org.koin.dsl.module
import zx.studio.api.data.ProgramDao
import zx.studio.api.data.SnapshotDao
import zx.studio.db.ZxDb
import zx.studio.impl.data.SqlProgramDao
import zx.studio.impl.data.SqlSnapshotDao

actual fun platformModule() = module {
    single<SqlDriver> {
        val driver: SqlDriver = JdbcSqliteDriver("jdbc:sqlite:./zxdb")
        runBlocking {
            try {
                ZxDb.Schema.create(driver).await()
            } catch (e: Exception) {
                // Ignorada por ahora
            }
        }
        driver
    }

    single<SnapshotDao> { SqlSnapshotDao(get()) }
    single<ProgramDao> { SqlProgramDao(get()) }
}