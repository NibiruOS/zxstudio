package zx.studio.core.file

import zx.studio.core.memory.Color
import zx.studio.core.memory.Memory
import zx.studio.core.memory.Snapshot
import zx.studio.core.memory.toUBytes

// https://sinclair.wiki.zxnet.co.uk/wiki/SNA_format
fun Snapshot.toSna(): List<UByte> {
    // Registro PC se lee del stack en SNA?
    memory.updateS(SP, PC)

    val header =
        listOf(I) +
                listOf(`HL'`, `DE'`, `BC'`, `AF'`, HL, DE, BC, IY, IX).toUBytes() +
                listOf(if (IFF2) 0x04u else 0x00u, R) +
                listOf(AF, SP).toUBytes() +
                listOf(interruptMode, borderColour.value)
    return header + memory.content()
}

fun List<UByte>.readSna(): Snapshot {
    val memory = Memory().also {
        it.update(Memory.BASE_OFFSET, subList(27, size))
    }

    return Snapshot(
        I = this[0],
        `HL'` = uShort(1),
        `DE'` = uShort(3),
        `BC'` = uShort(5),
        `AF'` = uShort(7),
        HL = uShort(9),
        DE = uShort(11),
        BC = uShort(13),
        IY = uShort(15),
        IX = uShort(17),
        IFF2 = (this[19] == 0x02u.toUByte()),
        R = this[20],
        AF = uShort(21),
        SP = uShort(23),
        //PC = uShort((SP - Memory.BASE_OFFSET).toInt()),
        interruptMode = this[25],
        borderColour = Color.fromValue(this[26]),
        memory = memory
    )
}