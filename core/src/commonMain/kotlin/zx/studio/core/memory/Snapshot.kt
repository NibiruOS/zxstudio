package zx.studio.core.memory

class Snapshot(
    val I: UByte = 0x3fu,
    val `HL'`: UShort = 0x107fu,
    val `DE'`: UShort = 0x0006u,
    val `BC'`: UShort = 0x174bu,
    val `AF'`: UShort = 0x0044u,
    val HL: UShort = 0x10a8u,
    val DE: UShort = 0x5cb9u,
    val BC: UShort = 0x1721u,
    val IY: UShort = 0x5c3au,
    val IX: UShort = 0x03d4u,
    val IFF1: Boolean = false,
    val IFF2: Boolean = false,
    val R: UByte = 0x73u,
    val AF: UShort = 0x005cu,
    val SP: UShort = 0xff46u,
    val PC: UShort = 0x0038u,
    val interruptMode: UByte = 0x01u,
    val joystickType: JoystickType = JoystickType.Cursor_Protek_AGF,
    val borderColour: Color = Color.WHITE,
    val memory: Memory = baseMemory()
)
