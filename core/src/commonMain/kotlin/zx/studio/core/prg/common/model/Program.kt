package zx.studio.core.prg.common.model

import zx.studio.core.memory.Snapshot

interface Program : CodeElement {
    fun writeTo(snapshot: Snapshot)
}