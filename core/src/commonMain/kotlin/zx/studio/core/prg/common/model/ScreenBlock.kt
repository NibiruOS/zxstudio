package zx.studio.core.prg.common.model

@OptIn(ExperimentalUnsignedTypes::class)
class ScreenBlock(val bytes: UByteArray) : MemoryBlock(0x4000u, bytes)