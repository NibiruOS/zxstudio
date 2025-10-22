package zx.studio.core.memory

import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.log2
import kotlin.math.pow

fun UShort.toUBytes() = listOf(lo(), hi())

fun List<UShort>.toUBytes() = flatMap { it.toUBytes() }

fun UShort.lo(): UByte = (this and 0xFFu).toUByte()

fun UShort.hi(): UByte = (toUInt() shr 8).lo()

fun UInt.lo() = (this and 0xFFu).toUByte()

fun UShort.to2Complement(): List<UByte> {
    val twosComplement = if (this >= 0u) this else (inv() + 1u).toUShort()
    return twosComplement.toUBytes()
}

// Constantes clave para la aritmética de Sinclair BASIC
private const val EXPONENT_BIAS: Int = 128
private const val MANTISSA_SHIFT: Int = 32

fun Float.to5BytesFloat(): List<UByte> = toDouble().to5BytesFloat()

@OptIn(ExperimentalUnsignedTypes::class)
fun Double.to5BytesFloat(): List<UByte> {
    val result = UByteArray(5)

    val absValue = abs(this)

    // El bit de signo se gestiona después de la normalización
    // Manejo especial para -0.0
    val isNegative = this < 0.0 || (this == 0.0 && 1.0 / this < 0)

    // 1. Manejo del Cero
    // El cero (0.0) se almacena como 00 00 00 00 00 [1, 2].
    if (absValue == 0.0) {
        return UByteArray(5) { 0x00u }.toList()
    }

    // 2. Normalización Z80: X = m * 2^e, donde 0.5 <= m < 1.0

    // Obtenemos el exponente base (basado en log2)
    var trueExponent = floor(log2(absValue)).toInt()
    var mantissa = absValue / 2.0.pow(trueExponent.toDouble())

    // Aseguramos la normalización estricta 0.5 <= m < 1.0.
    if (mantissa >= 1.0) {
        trueExponent += 1
        mantissa /= 2.0
    }
    if (mantissa < 0.5) {
        trueExponent -= 1
        mantissa *= 2.0
    }

    // 3. Byte del Exponente (UByte 1)
    // Exponente aumentado (e' + 128) [1, 3]
    val exponent = trueExponent + EXPONENT_BIAS

    // El formato de 5 bytes de ZX Spectrum maneja exponentes de -128 a 127
    if (exponent !in 0..255) {
        // Esto indica un posible desbordamiento (overflow) o subdesbordamiento (underflow).
        // En el ZX Spectrum, un desbordamiento reporta el error 6 (Arithmetic overflow) [187, 31AD].
        // Para este parser, si hay desbordamiento, devolvemos el valor máximo/cero.
        if (exponent > 255) return UByteArray(5) { 0xFFu }.toList() // Representación máxima para simplificación
        if (exponent < 0) return UByteArray(5) { 0x00u }.toList() // Se trata como cero
    }

    result[0] = exponent.toUByte()

    // 4. Mantisa (UBytes 2-5)

    // Calculamos el valor de 32 bits (m * 2^32).
    // Redondeamos para simular la precisión limitada del sistema.
    var m32bitULong: ULong = (mantissa * 2.0.pow(MANTISSA_SHIFT.toDouble())).toLong().toULong()

    // 5. Aplicar Bit de Signo y Complemento a Dos

    // El MSB (bit 31 del ULong) se utiliza como el bit de signo (0 para +, 1 para -) [1, 3].

    if (isNegative) {
        // Establecer el bit de signo (Bit 31) a 1
        m32bitULong = m32bitULong or 0x80000000UL

        // Aplicar Complemento a Dos a los 32 bits (NOT + 1)
        // La mantisa para números negativos se almacena en complemento a dos [4].
        m32bitULong = m32bitULong.inv() + 1UL
        m32bitULong = m32bitULong and 0xFFFFFFFFUL // Asegurar que solo usamos 32 bits

    } else {
        // Para positivo: El bit de signo se establece a 0
        m32bitULong = m32bitULong and 0x7FFFFFFFUL
    }

    // 6. Almacenar Mantisa en Big Endian (UBytes 2, 3, 4, 5)

    // Byte 2 (MSB)
    result[1] = ((m32bitULong shr 24) and 0xFFUL).toUByte()
    // Byte 3
    result[2] = ((m32bitULong shr 16) and 0xFFUL).toUByte()
    // Byte 4
    result[3] = ((m32bitULong shr 8) and 0xFFUL).toUByte()
    // Byte 5 (LSB)
    result[4] = (m32bitULong and 0xFFUL).toUByte()

    return result.toList()
}

fun toUShort(first: UByte, second: UByte): UShort = first.toUShort() or (second.toUInt() shl 8).toUShort()

fun Char.code(): UByte = code.toUByte()

fun String.toAscii() = toCharArray().map { it.code() }

fun Number.toAscii() = toString().toAscii()

fun baseMemory(): Memory = Memory().apply {
    update(0x4000u, List(0xC000) { 0u })
    update(0x50E0u, listOf(0x3Cu))
    update(
        0x51E0u,
        listOf(
            0x42u,
            0x00u,
            0x18u,
            0x3Cu,
            0x3Cu,
            0x3Cu,
            0x00u,
            0x3Cu,
            0x10u,
            0x00u,
            0x00u,
            0x10u,
            0x00u,
            0x10u,
            0x00u,
            0x00u,
            0x7Cu,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x40u,
            0x00u,
            0x40u,
            0x10u,
            0x04u,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    update(
        0x52E0u,
        listOf(
            0x99u,
            0x00u,
            0x28u,
            0x42u,
            0x42u,
            0x42u,
            0x00u,
            0x40u,
            0x00u,
            0x78u,
            0x1Cu,
            0x10u,
            0x38u,
            0x00u,
            0x1Cu,
            0x00u,
            0x42u,
            0x38u,
            0x38u,
            0x38u,
            0x38u,
            0x1Cu,
            0x1Cu,
            0x40u,
            0x00u,
            0x40u,
            0x38u,
            0x04u,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    update(
        0x53E0u,
        listOf(
            0xA1u,
            0x00u,
            0x08u,
            0x42u,
            0x3Cu,
            0x02u,
            0x00u,
            0x3Cu,
            0x30u,
            0x44u,
            0x20u,
            0x10u,
            0x04u,
            0x30u,
            0x20u,
            0x00u,
            0x42u,
            0x44u,
            0x40u,
            0x44u,
            0x04u,
            0x20u,
            0x20u,
            0x78u,
            0x00u,
            0x40u,
            0x10u,
            0x3Cu,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    update(
        0x54E0u,
        listOf(
            0xA1u,
            0x00u,
            0x08u,
            0x3Eu,
            0x42u,
            0x3Cu,
            0x00u,
            0x02u,
            0x10u,
            0x44u,
            0x20u,
            0x10u,
            0x3Cu,
            0x10u,
            0x20u,
            0x00u,
            0x7Cu,
            0x78u,
            0x38u,
            0x78u,
            0x3Cu,
            0x20u,
            0x20u,
            0x44u,
            0x00u,
            0x40u,
            0x10u,
            0x44u,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    update(
        0x55E0u,
        listOf(
            0x99u,
            0x00u,
            0x08u,
            0x02u,
            0x42u,
            0x40u,
            0x00u,
            0x42u,
            0x10u,
            0x44u,
            0x20u,
            0x10u,
            0x44u,
            0x10u,
            0x20u,
            0x00u,
            0x44u,
            0x40u,
            0x04u,
            0x40u,
            0x44u,
            0x20u,
            0x20u,
            0x44u,
            0x00u,
            0x40u,
            0x10u,
            0x44u,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    update(
        0x56E0u,
        listOf(
            0x42u,
            0x00u,
            0x3Eu,
            0x3Cu,
            0x3Cu,
            0x7Eu,
            0x00u,
            0x3Cu,
            0x38u,
            0x44u,
            0x1Cu,
            0x0Cu,
            0x3Cu,
            0x38u,
            0x20u,
            0x00u,
            0x42u,
            0x3Cu,
            0x78u,
            0x3Cu,
            0x3Cu,
            0x20u,
            0x1Cu,
            0x44u,
            0x00u,
            0x7Eu,
            0x0Cu,
            0x3Cu,
            0x00u,
            0x00u,
            0x00u,
            0x00u
        )
    )
    updateB(0x57E0u, 0x3Cu)
    update(0x5800u, List(0x0300) { 0x38u })
    update(
        0x5C00u, listOf(
            0xFFu,
            0x00u,
            0x00u,
            0x00u,
            0xFFu,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x23u,
            0x05u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x01u,
            0x00u,
            0x06u,
            0x00u,
            0x0Bu,
            0x00u,
            0x01u,
            0x00u,
            0x01u,
            0x00u,
            0x06u,
            0x00u,
            0x10u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x3Cu,
            0x40u,
            0x00u,
            0x00u,
            0x00u,
            0x21u,
            0x50u,
            0xFFu,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x38u,
            0x00u,
            0x00u,
            0xCBu,
            0x5Cu,
            0x00u,
            0x00u,
            0xB6u,
            0x5Cu,
            0xB6u,
            0x5Cu,
            0xCBu,
            0x5Cu,
            0x00u,
            0x00u,
            0xCAu,
            0x5Cu,
            0xCCu,
            0x5Cu,
            0xCCu,
            0x5Cu,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0xCEu,
            0x5Cu,
            0xCEu,
            0x5Cu,
            0xCEu,
            0x5Cu,
            0x00u,
            0x92u,
            0x5Cu,
            0x10u,
            0x02u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0xCBu,
            0x02u,
            0x00u,
            0x58u,
            0xFFu,
            0x00u,
            0x00u,
            0x21u,
            0x00u,
            0x5Bu,
            0x05u,
            0x17u,
            0x00u,
            0x40u,
            0xFCu,
            0x50u,
            0x21u,
            0x18u,
            0x05u,
            0x17u,
            0x01u,
            0x38u,
            0x00u,
            0x38u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x57u,
            0xFFu,
            0xFFu,
            0xFFu,
            0xF4u,
            0x09u,
            0xA8u,
            0x10u,
            0x4Bu,
            0xF4u,
            0x09u,
            0xC4u,
            0x15u,
            0x53u,
            0x81u,
            0x0Fu,
            0xC4u,
            0x15u,
            0x52u,
            0xF4u,
            0x09u,
            0xC4u,
            0x15u,
            0x50u,
            0x80u,
            0x80u,
            0x0Du,
            0x80u,
            0x00u,
            0x00u
        )
    )
    update(
        0xFF30u, listOf(
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0x00u,
            0xDBu,
            0x02u,
            0xDBu,
            0x02u,
            0xDBu,
            0x02u,
            0x4Du,
            0x00u,
            0xB9u,
            0x5Cu,
            0x21u,
            0x17u,
            0xB8u,
            0x5Cu,
            0xB4u,
            0x10u,
            0xFEu,
            0x15u,
            0x00u,
            0x00u,
            0xE1u,
            0x15u,
            0x3Bu,
            0x0Fu,
            0x7Fu,
            0x10u,
            0x54u,
            0xFFu,
            0xB4u,
            0x12u,
            0x00u,
            0x3Eu,
            0x00u,
            0x3Cu,
            0x42u,
            0x42u,
            0x7Eu,
            0x42u,
            0x42u,
            0x00u,
            0x00u,
            0x7Cu,
            0x42u,
            0x7Cu,
            0x42u,
            0x42u,
            0x7Cu,
            0x00u,
            0x00u,
            0x3Cu,
            0x42u,
            0x40u,
            0x40u,
            0x42u,
            0x3Cu,
            0x00u,
            0x00u,
            0x78u,
            0x44u,
            0x42u,
            0x42u,
            0x44u,
            0x78u,
            0x00u,
            0x00u,
            0x7Eu,
            0x40u,
            0x7Cu,
            0x40u,
            0x40u,
            0x7Eu,
            0x00u,
            0x00u,
            0x7Eu,
            0x40u,
            0x7Cu,
            0x40u,
            0x40u,
            0x40u,
            0x00u,
            0x00u,
            0x3Cu,
            0x42u,
            0x40u,
            0x4Eu,
            0x42u,
            0x3Cu,
            0x00u,
            0x00u,
            0x42u,
            0x42u,
            0x7Eu,
            0x42u,
            0x42u,
            0x42u,
            0x00u,
            0x00u,
            0x3Eu,
            0x08u,
            0x08u,
            0x08u,
            0x08u,
            0x3Eu,
            0x00u,
            0x00u,
            0x02u,
            0x02u,
            0x02u,
            0x42u,
            0x42u,
            0x3Cu,
            0x00u,
            0x00u,
            0x44u,
            0x48u,
            0x70u,
            0x48u,
            0x44u,
            0x42u,
            0x00u,
            0x00u,
            0x40u,
            0x40u,
            0x40u,
            0x40u,
            0x40u,
            0x7Eu,
            0x00u,
            0x00u,
            0x42u,
            0x66u,
            0x5Au,
            0x42u,
            0x42u,
            0x42u,
            0x00u,
            0x00u,
            0x42u,
            0x62u,
            0x52u,
            0x4Au,
            0x46u,
            0x42u,
            0x00u,
            0x00u,
            0x3Cu,
            0x42u,
            0x42u,
            0x42u,
            0x42u,
            0x3Cu,
            0x00u
        )
    )
}
