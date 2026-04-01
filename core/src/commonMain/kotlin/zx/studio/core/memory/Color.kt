package zx.studio.core.memory

enum class Color(val value: UByte) {
    BLACK(0x00u),
    BLUE(0x01u),
    RED(0x02u),
    MAGENTA(0x03u),
    GREEN(0x04u),
    CYAN(0x05u),
    YELLOW(0x06u),
    WHITE(0x07u);

    companion object {
        fun fromValue(value: UByte) = entries.first { it.value == value }
    }
}