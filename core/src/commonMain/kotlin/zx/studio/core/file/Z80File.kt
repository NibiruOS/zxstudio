package zx.studio.core.file

import zx.studio.core.memory.*
import zx.studio.core.memory.Memory.Companion.BASE_OFFSET

// https://worldofspectrum.org/faq/reference/z80format.htm
fun Snapshot.toZ80(compress: Boolean): List<UByte> {
    val header = headerV1(PC, compress)

    val memoryBlock = if (compress) {
        memory.content().compress() + listOf(0x00u, 0xEDu, 0xEDu, 0x00u)
    } else {
        memory.content()
    }

    return header + memoryBlock
}

fun Snapshot.toZ80V2(compress: Boolean): List<UByte> {
    val headerV1 = headerV1(0u, false)

    val additionalFlags2: List<UByte> = List(7) { 0x00u.toUByte() }

    val headerV2 = headerV2Base(23u) +
            additionalFlags2

    return headerV1 + headerV2 + memoryBlocks(compress)
}

fun Snapshot.toZ80V3(compress: Boolean): List<UByte> {
    val additionalHeaderLength: UShort = 54u

    val headerV1 = headerV1(0u, false)

    val spectatorFlag: UByte = 0x00u
    val mgtRomPaged: UByte = 0x00u
    val multifaceRomPaged: UByte = 0x00u
    val romFlag61: UByte = 0x00u
    val romFlag62: UByte = 0x00u

    val userJoystickMappings: List<UByte> = List(20) { 0x00u.toUByte() }

    val mgtType: UByte = 0x00u
    val discipleInhibitButton: UByte = 0x00u
    val discipleInhibitFlag: UByte = 0x00u

    val headerV3: List<UByte> = headerV2Base(additionalHeaderLength) +
            listOf(spectatorFlag) +
            listOf(mgtRomPaged) +
            listOf(multifaceRomPaged) +
            listOf(romFlag61) +
            listOf(romFlag62) +
            userJoystickMappings +
            listOf(mgtType) +
            listOf(discipleInhibitButton) +
            listOf(discipleInhibitFlag)

    return headerV1 + headerV3 + memoryBlocks(compress)
}

fun List<UByte>.readZ80(): Snapshot {
    val pcV1 = uShort(6)

    if (pcV1 != 0x0000u.toUShort()) {
        return readZ80V1(pcV1)
    } else {
        val addHeaderLen = uShort(30)
        val pcV2V3 = uShort(32)

        return if (addHeaderLen == 23u.toUShort()) {
            readZ80V2(pcV2V3)
        } else {
            readZ80V3(pcV2V3)
        }
    }
}

fun List<UByte>.readZ80V1(pc: UShort): Snapshot {
    val snapshot = extractCommonSnapshot(pc)
    val isCompressed = (this[4].toInt() and 0x20) != 0 // Bit 5 [1]

    val memoryData = this.subList(30, this.size)
    val ram = if (isCompressed) {
        memoryData.decompress(49152)
    } else {
        memoryData.subList(0, 49152)
    }

    snapshot.memory.update(0x4000u, ram)
    return snapshot
}

fun List<UByte>.readZ80V2(pc: UShort) = readZ80Paged(pc, 30 + 2 + 23)

fun List<UByte>.readZ80V3(pc: UShort) = readZ80Paged(pc, 30 + 2 + uShort(30).toInt())

private fun Snapshot.headerV1(pcSignal: UShort, compress: Boolean): List<UByte> {
    val flagByteV1: UByte =
        ((borderColour.value and 0x07u).toInt() shl 1).toUByte() or
                ((R.toUInt() shr 7).toUByte() and 0x01u) or
                (if (compress) 0x20u else 0x00u) // <-- MOVIDO AQUÍ

    val imJyByte: UByte =
        (interruptMode and 0x03u) or
                ((joystickType.value.toUInt() shl 6).toUByte())

    return listOf(AF.hi(), AF.lo()) +
            listOf(BC, HL, pcSignal, SP).toUBytes() +
            listOf(I, R) +
            listOf(flagByteV1) + // Byte 12 corregido
            listOf(DE, `BC'`, `DE'`, `HL'`).toUBytes() +
            listOf(`AF'`.hi(), `AF'`.lo()) +
            listOf(IY, IX).toUBytes() +
            listOf(
                if (IFF1) 0x01u else 0x00u, // Byte 27: 0=DI, otro=EI
                if (IFF2) 0x01u else 0x00u,
                imJyByte // Byte 29 corregido
            )
}

private fun Snapshot.headerV2Base(additionalHeaderLength: UShort): List<UByte> {
    val hardwareMode: UByte = 0x00u

    val last7ffdOut: UByte = 0x00u

    val if1RomPaged: UByte = 0x00u

    val flagByte: UByte = 0x02u

    val ayReg: UByte = 0x00u

    val ayRegisters = List(16) { 0x00u.toUByte() }

    val tStateLow: UShort = 0x0000u

    val tStateHigh: UByte = 0x00u

    return additionalHeaderLength.toUBytes() +
            PC.toUBytes() +
            listOf(hardwareMode) +
            listOf(last7ffdOut) +
            listOf(if1RomPaged) +
            listOf(flagByte) +
            listOf(ayReg) +
            ayRegisters +
            tStateLow.toUBytes() +
            listOf(tStateHigh)
}

private fun Snapshot.memoryBlocks(compress: Boolean) =
    createMemoryBlock(0x08u, memory.getPage(8u), compress) +
            createMemoryBlock(0x04u, memory.getPage(4u), compress) +
            createMemoryBlock(0x05u, memory.getPage(5u), compress)

private fun Memory.getPage(pageNumber: UByte): List<UByte> {
    val pageSize = 0x4000

    val startAddress: UShort = when (pageNumber) {
        0x08u.toUByte() -> 0x4000u
        0x04u.toUByte() -> 0x8000u
        0x05u.toUByte() -> 0xC000u
        else -> throw IllegalArgumentException("Page number not valid for 48K Z80 V2: $pageNumber")
    }

    val startIndex = (startAddress - BASE_OFFSET).toInt()

    return content().subList(startIndex, startIndex + pageSize)
}

private fun List<UByte>.extractCommonSnapshot(pc: UShort): Snapshot {
    val rBit7 = (this[12].toInt() and 0x01) shl 7
    val rValue = (this[5].toInt() and 0x7F) or rBit7

    val border = (this[12].toInt() shr 1) and 0x07

    return Snapshot(
        I = this[6],
        `HL'` = uShort(19),
        `DE'` = uShort(17),
        `BC'` = uShort(15),
        `AF'` = toUShort(this[7], this[8]),
        HL = uShort(4),
        DE = uShort(13),
        BC = uShort(2),
        IY = uShort(23),
        IX = uShort(25),
        IFF1 = this[9] != 0x00u.toUByte(),
        IFF2 = this[10] != 0x00u.toUByte(),
        R = rValue.toUByte(),
        AF = uShort(0),
        SP = uShort(8),
        PC = pc,
        interruptMode = this[12].toInt().and(0x03).toUByte(),
        borderColour = Color.fromValue(border.toUByte())
    )
}

private fun List<UByte>.readZ80Paged(pc: UShort, startOffset: Int): Snapshot {
    val snapshot = extractCommonSnapshot(pc)
    var currentPos = startOffset

    while (currentPos < this.size) {
        val blockLen = toUShort(this[currentPos], this[currentPos + 1])
        val pageNum = this[currentPos + 2].toInt()
        currentPos += 3

        val isCompressed = blockLen != 0xFFFF.toUShort()
        val dataSize = if (isCompressed) blockLen.toInt() else 16384

        val blockData = this.subList(currentPos, currentPos + dataSize)

        val targetAddress = when (pageNum) {
            8 -> 0x4000u
            4 -> 0x8000u
            5 -> 0xC000u
            0 -> null
            else -> null
        }?.toUShort()

        if (targetAddress != null) {
            val decompressed = if (isCompressed) {
                blockData.decompress(16384)
            } else {
                blockData
            }
            snapshot.memory.update(targetAddress, decompressed)
        } else {
            // If targetAddress es null nothing is done.
        }

        currentPos += dataSize
    }
    return snapshot
}

private fun List<UByte>.compress(): List<UByte> {
    val input = this
    val output = mutableListOf<UByte>()
    var i = 0

    while (i < input.size) {
        val currentByte = input[i]
        var count = 0

        while (i < input.size && input[i] == currentByte && count < 255) {
            count++
            i++
        }

        if (currentByte == 0xED.toUByte()) {
            if (count >= 2) {
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(count.toUByte())
                output.add(0xEDu)
            } else {
                output.add(0xEDu)
                if (i < input.size) {
                    output.add(input[i])
                    i++
                }
            }
        } else {
            if (count >= 5) {
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(count.toUByte())
                output.add(currentByte)
            } else {
                for (k in 0 until count) {
                    output.add(currentByte)
                }
            }
        }
    }

    return output
}

private fun List<UByte>.decompress(expectedSize: Int): List<UByte> {
    val output = mutableListOf<UByte>()
    var inIdx = 0

    while (output.size < expectedSize && inIdx < this.size) {
        val byte = this[inIdx++]

        if (byte == 0xED.toUByte()) {
            if (inIdx < this.size && this[inIdx] == 0xED.toUByte()) {
                inIdx++

                val count = this[inIdx++].toInt() and 0xFF
                val value = this[inIdx++]

                repeat(count) {
                    if (output.size < expectedSize) {
                        output.add(value)
                    }
                }
            } else {
                output.add(byte)
            }
        } else {
            output.add(byte)
        }
    }
    return output
}

private fun createMemoryBlock(pageNumber: UByte, pageData: List<UByte>, compress: Boolean): List<UByte> {
    val compressedData = if (compress) pageData.compress() else pageData
    val dataLength = compressedData.size.toUInt()

    val blockLength: UShort = if (compress && dataLength < 16384u) {
        dataLength.toUShort()
    } else {
        0xFFFFu.toUShort()
    }

    return blockLength.toUBytes() + listOf(pageNumber) + compressedData
}
