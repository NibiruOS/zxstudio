package zx.studio.core.prg.assembly.common

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class StringLabelRef(override val name: String) : LabelRef

@OptIn(ExperimentalUuidApi::class)
fun randomLabel() = StringLabelRef(Uuid.random().toString())