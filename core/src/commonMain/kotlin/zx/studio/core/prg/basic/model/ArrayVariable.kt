package zx.studio.core.prg.basic.model

import kotlin.collections.List

class ArrayVariable(val name: String) : Variable(name) {
    override fun source() = normalizedName()

    override fun binary(): List<UByte> {
        return listOf() // TODO: Implementar esto
    }
}