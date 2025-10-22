package zx.studio.core.memory


class Memory {
    companion object {
        val BASE_OFFSET: UShort = 0x4000u
        private val RAM_SIZE: UShort = 0xC000u
    }

    private var content = MutableList<UByte>(RAM_SIZE.toInt()) { 0u }

    fun content(): List<UByte> = content

    fun readB(offset: UShort) = content[offset.offsetToIndex()]

    fun readB(variable: SystemVariable) = readB(variable.address)

    fun readS(offset: UShort): UShort {
        val contentOffset = offset.offsetToIndex()
        return toUShort(content[contentOffset], content[contentOffset + 1])
    }

    fun readS(variable: SystemVariable) = readS(variable.address)

    fun updateB(offset: UShort, value: UByte) {
        content[offset.offsetToIndex()] = value
    }

    fun updateB(variable: SystemVariable, value: UShort) = updateS(variable.address, value)

    fun updateS(offset: UShort, value: UShort) {
        val contentOffset = offset.offsetToIndex()
        content[contentOffset] = value.lo()
        content[contentOffset + 1] = value.hi()
    }

    fun updateS(variable: SystemVariable, value: UShort) = updateS(variable.address, value)

    fun update(offset: UShort, newContent: List<UByte>) {
        val contentOffset = offset.offsetToIndex()
        newContent.withIndex().forEach {
            content[contentOffset + it.index] = it.value
        }
    }

    private fun UShort.offsetToIndex() = (this - BASE_OFFSET).toInt()
}