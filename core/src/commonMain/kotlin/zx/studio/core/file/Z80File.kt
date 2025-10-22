package zx.studio.core.file

import zx.studio.core.memory.*
import zx.studio.core.memory.Memory.Companion.BASE_OFFSET

// Note: the only one that seems to be working is toZ80V3()
// toZ80() seems to work only fi 0xFF is set in byte 12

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
    // ------------------------------------------
    // PASO 1: CABECERA INICIAL (30 BYTES)
    // ------------------------------------------
    val headerV1 = headerV1(0u, false)

    // ------------------------------------------
    // PASO 2: CABECERA ADICIONAL V2 (23 BYTES)
    // ------------------------------------------

    // Flag Spectator, MGT, Multiface, ROM/RAM flags, Joystick mappings (7 bytes) [2, 4]
    // Para un 48K simple: asumimos 7 bytes de 0x00 para simplificar.
    val additionalFlags2: List<UByte> = List(7) { 0x00u.toUByte() }

    val headerV2 = headerV2Base(23u) + // V2 Core Fields (Offset 30 - 57)
            additionalFlags2                                 // 7 bytes (Offset 58-64. En el documento original V2 es hasta 85)

    // Nota: Si se estuviera implementando la especificación completa, los offsets 65-85 también deberían incluirse,
    // pero para un archivo de 23 bytes (V2), la cabecera termina en el Offset 52 (30 + 23 = 53 bytes en total).

    return headerV1 + headerV2 + memoryBlocks(compress)
}

fun Snapshot.toZ80V3(compress: Boolean): List<UByte> {
    // Definición de constantes V3/V2
    val additionalHeaderLength: UShort = 54u // Longitud en bytes para la cabecera V3 (hasta Offset 85)

    // ------------------------------------------
    // PASO 1: CABECERA INICIAL (30 BYTES)
    // ------------------------------------------
    val headerV1 = headerV1(0u, false)

    // ------------------------------------------
    // PASO 2: CABECERA ADICIONAL V3 (54 BYTES)
    // ------------------------------------------

    // Campos V3 Adicionales (Offsets 58 a 85): [2]
    val spectatorFlag: UByte = 0x00u      // Byte 58: Usado por Spectator. Cero al guardar. [2]
    val mgtRomPaged: UByte = 0x00u        // Byte 59: 0xFF si MGT Rom paginada. [2]
    val multifaceRomPaged: UByte = 0x00u  // Byte 60: 0xFF si Multiface Rom paginada. Debe ser cero. [2, 4]
    val romFlag61: UByte = 0x00u          // Byte 61: 0xFF si 0-8191 es ROM. [2, 4]
    val romFlag62: UByte = 0x00u          // Byte 62: 0xFF si 8192-16383 es ROM. [2, 4]

    // Mapeos de Joystick (Bytes 63 a 82): Asumiendo valores nulos/por defecto si no se usan joysticks V3
    val userJoystickMappings: List<UByte> = List(20) { 0x00u.toUByte() }

    // MGT/Disciple flags (Bytes 83 a 85): Asumiendo cero
    val mgtType: UByte = 0x00u
    val discipleInhibitButton: UByte = 0x00u
    val discipleInhibitFlag: UByte = 0x00u

    val headerV3: List<UByte> = headerV2Base(additionalHeaderLength) + // V2 Core Fields (Offset 30 - 57)
            // V3 Extension Fields (Offset 58 - 85)
            listOf(spectatorFlag) +             // 58: Spectator flag
            listOf(mgtRomPaged) +               // 59: MGT Rom Paged
            listOf(multifaceRomPaged) +         // 60: Multiface Rom Paged (Debe ser 0) [4]
            listOf(romFlag61) +                 // 61: ROM/RAM 0-8191
            listOf(romFlag62) +                 // 62: ROM/RAM 8192-16383
            userJoystickMappings +              // 63-82: 5x Joystick Mappings (20 bytes)
            listOf(mgtType) +                   // 83: MGT Type
            listOf(discipleInhibitButton) +     // 84: Disciple Inhibit Button
            listOf(discipleInhibitFlag)         // 85: Disciple Inhibit Flag

    return headerV1 + headerV3 + memoryBlocks(compress)
}

private fun Snapshot.headerV1(PCsignal: UShort, compress: Boolean): List<UByte> {
    // Byte 12 (Flag Byte): Bits 4 y 5 ya no tienen significado en V2/V3. [2]
    val borderAndFlagsV3: UByte =
        ((borderColour.value and 0x07u).toInt() shl 1).toUByte() or
                ((R.toUInt() shr 7).toUByte() and 0x01u)

    // Byte 29 (Interrupt Mode / Joystick Type)
    // Este byte se mantiene igual, aunque algunos bits cambian de significado en V3. [3]
    val imJyByte: UByte =
        (interruptMode and 0x03u) or
                (joystickType.value.toUInt() shl 6).toUByte() or
                // Bit 5: Bandera de compresión - se ignora en V2 y V3.
                if (compress) 0x20u else 0x00u

    // Bytes 0-1: A, F
    return listOf(AF.hi(), AF.lo()) +
            // Bytes 2-9: BC, HL, PC_signal (0x0000), SP (LSB, MSB)
            listOf(BC, HL, PCsignal, SP).toUBytes() +
            // Bytes 10-11: I, R
            listOf(I, R) +
            // Byte 12: Flags V3
            listOf(borderAndFlagsV3) +
            // Bytes 13-20: DE, BC', DE', HL' (LSB, MSB)
            listOf(DE, `BC'`, `DE'`, `HL'`).toUBytes() +
            // Bytes 21-22: A', F'
            listOf(`AF'`.hi(), `AF'`.lo()) +
            // Bytes 23-26: IY, IX (LSB, MSB)
            listOf(IY, IX).toUBytes() +
            // Byte 27: IFF1, Byte 28: IFF2, Byte 29: IM/Joystick
            listOf(
                if (IFF1) 0x01u else 0x00u,
                if (IFF2) 0x01u else 0x00u,
                imJyByte
            )
}

private fun Snapshot.headerV2Base(additionalHeaderLength: UShort): List<UByte> {
    // Hardware Mode: 0 = 48K (otros valores 1, 3, 4, etc. para otros modelos) [2, 3]
    val hardwareMode: UByte = 0x00u

    // 0x7ffd out: No relevante para 48K, asumimos 0x00 [2]
    val last7ffdOut: UByte = 0x00u

    // Interface I rom paged: 0x00 para 48K sin If.1 [2]
    val if1RomPaged: UByte = 0x00u

    // Flag byte:
    // Bit 0: R register emulation (asumimos 0 si no se emula, depende de la implementación)
    // Bit 2: AY sound in use (asumimos 0) [2]
    val flagByte: UByte = 0x02u

    // Last OUT 0xfffd (Registro AY): Asumimos 0x00 [2]
    val ayReg: UByte = 0x00u

    // Contenidos de los 16 registros AY (R0-R15): Asumimos 16 bytes de 0x00 [2]
    val ayRegisters = List(16) { 0x00u.toUByte() }

    // T-state Low: 2 bytes (Asumimos 0x0000) [2]
    val tStateLow: UShort = 0x0000u

    // T-state High: 1 byte (Asumimos 0x00) [2]
    val tStateHigh: UByte = 0x00u

    return additionalHeaderLength.toUBytes() + // 2 bytes (Offset 30)
            PC.toUBytes() +                // 2 bytes (Offset 32)
            listOf(hardwareMode) +              // 1 byte  (Offset 34)
            listOf(last7ffdOut) +               // 1 byte  (Offset 35)
            listOf(if1RomPaged) +               // 1 byte  (Offset 36)
            listOf(flagByte) +                  // 1 byte  (Offset 37)
            listOf(ayReg) +                     // 1 byte  (Offset 38)
            ayRegisters +                       // 16 bytes (Offset 39-54)
            tStateLow.toUBytes() +              // 2 bytes (Offset 55)
            listOf(tStateHigh)                // 1 byte  (Offset 57)
}

private fun Snapshot.memoryBlocks(compress: Boolean) =
    // Para 48K, la V2 guarda las páginas 4 (8000-BFFF), 5 (C000-FFFF) y 8 (4000-7FFF) [5].
    createMemoryBlock(0x08u, memory.getPage(8u), compress) + // 4000h - 7FFFh
            createMemoryBlock(0x04u, memory.getPage(4u), compress) + // 8000h - BFFFh
            createMemoryBlock(0x05u, memory.getPage(5u), compress)   // C000h - FFFFh

private fun Memory.getPage(pageNumber: UByte): List<UByte> {
    val pageSize = 0x4000 // 16384 decimal (16K)

    val startAddress: UShort = when (pageNumber) {
        // Página 8: 4000h - 7FFFh
        0x08u.toUByte() -> 0x4000u

        // Página 4: 8000h - BFFFh
        0x04u.toUByte() -> 0x8000u

        // Página 5: C000h - FFFFh
        0x05u.toUByte() -> 0xC000u

        // Manejo de error o retorno de una página vacía/predeterminada
        // (En un 48K V2, solo deberías solicitar 4, 5 u 8)
        else -> throw IllegalArgumentException("Page number not valid for 48K Z80 V2: $pageNumber")
    }

    // Convertir la dirección de inicio a índice de matriz (asumiendo que 0x4000 es el índice 0)
    // Ya que la RAM de 48K comienza en 0x4000 [1], debes restar 0x4000 a la dirección.
    val startIndex = (startAddress - BASE_OFFSET).toInt()

    return content().subList(startIndex, startIndex + pageSize)
}

private fun List<UByte>.compress(): List<UByte> {
    // La memoria del Spectrum 48K es de 49152 bytes (0x4000 a 0xFFFF).
    val input = this
    val output = mutableListOf<UByte>()
    var i = 0

    while (i < input.size) {
        val currentByte = input[i]
        var count = 0
        val startIndex = i

        // 1. Contar la secuencia de bytes iguales (máximo 255 repeticiones en el formato .z80)
        while (i < input.size && input[i] == currentByte && count < 255) {
            count++
            i++
        }

        // 2. Manejo de la Excepción ED
        // Si el byte actual es 0xED, debemos manejarlo especialmente.
        if (currentByte == 0xED.toUByte()) {
            // El contador 'i' avanzó al final de la secuencia de 0xED.
            // Regla: 'even two ED's are encoded into ED ED 02 ED' [1].

            if (count >= 5) {
                // Si la secuencia de ED es 5 o más, la codificamos.
                // ED ED xx ED
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(count.toUByte())
                output.add(0xEDu)

            } else if (count == 4) {
                // 4 EDs -> ED ED 04 ED
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(0x04u) // xx = 4
                output.add(0xEDu)

            } else if (count == 3) {
                // 3 EDs -> ED ED 02 ED + ED (Secuencia comprimida + 1 ED sin comprimir)
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(0x02u) // xx = 2
                output.add(0xEDu)
                output.add(0xEDu)

            } else if (count == 2) {
                // 2 EDs -> ED ED 02 ED
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(0x02u) // xx = 2
                output.add(0xEDu)

            } else if (count == 1) {
                // 1 ED simple se escribe sin comprimir
                output.add(0xEDu)
            }

            // Después de procesar la secuencia de EDs,
            // 'i' ya apunta al siguiente byte fuera de la secuencia.

        } else {
            // 3. Manejo de Repeticiones de Bytes NO ED

            if (count >= 5) {
                // Regla: Repeticiones de AL MENOS cinco bytes iguales -> ED ED xx yy [1].
                output.add(0xEDu)
                output.add(0xEDu)
                output.add(count.toUByte()) // xx = count
                output.add(currentByte)     // yy = byte repetido

            } else {
                // Si la repetición es < 5, o si el byte está solo, se escribe sin comprimir.
                // Volvemos 'i' a su posición inicial y agregamos los bytes uno por uno.
                i = startIndex
                for (k in 0 until count) {
                    // Si el byte anterior era 0xED y este no es 0xED,
                    // se debe escribir sin comprimir (Regla 3).
                    // En nuestro enfoque, esto ya está implícito ya que
                    // solo se comprime si count >= 5.

                    output.add(input[i])
                    i++
                }
            }
        }
    }

    return output
}

private fun createMemoryBlock(pageNumber: UByte, pageData: List<UByte>, compress: Boolean): List<UByte> {
    val compressedData = if (compress) pageData.compress() else pageData
    val dataLength = compressedData.size.toUInt()

    val blockLength: UShort = if (compress && dataLength < 16384u) {
        dataLength.toUShort() // Longitud comprimida
    } else {
        0xFFFFu.toUShort()    // No comprimido (longitud 16384) [6]
    }

    // Estructura: Longitud (2 bytes LSB/MSB) + Número de página (1 byte) + Datos
    return blockLength.toUBytes() + listOf(pageNumber) + compressedData
}
