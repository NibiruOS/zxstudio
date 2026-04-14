package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.model.HasAddress

data class HexMemoryReference(override val address: UShort) : HasAddress
