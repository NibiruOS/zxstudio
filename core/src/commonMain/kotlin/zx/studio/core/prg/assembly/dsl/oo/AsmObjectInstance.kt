package zx.studio.core.prg.assembly.dsl.oo

import zx.studio.core.prg.assembly.common.LabelRef
import zx.studio.core.prg.assembly.common.randomLabel
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder
import zx.studio.core.prg.assembly.dsl.EightBitRegister
import zx.studio.core.prg.assembly.dsl.EightBitRegister.*
import zx.studio.core.prg.assembly.dsl.SixBitRegister
import zx.studio.core.prg.assembly.dsl.SixBitRegister.*

data class AsmObjectInstance(
    private val assembly: AssemblyProgramBuilder,
    private val fields: List<TypedField>,
    private val fieldToClassInstance: Map<TypedField, AsmClassInstance>,
    private val memoryOffset: UShort
) {
    private val instanceLabel = randomLabel()

    fun dot(field: TypedField) =
        classInstance(field).reference(getFieldOffset(field))

    fun getAddress(field: TypedField, outputRegister: SixBitRegister) = assembly.run {
        // Asumimos que queremos la dirección en HL para poder hacer aritmética de 16 bits
        LD(A, IXh) // 8 ciclos [9]
        LD(H, A)   // 4 ciclos [12]
        LD(A, IXl) // 8 ciclos [9]
        LD(L, A)   // 4 ciclos [12]

        val offset = getFieldOffset(field)

        if (offset == 0u.toUShort()) return@run // Ya está en la base (IX)

        // 2. Suma del offset de forma inteligente
        if (offset <= 3u) {
            // Para offsets muy pequeños (como coordenadas X, Y en los primeros bytes)
            // INC es más compacto (1 byte) y rápido (6 ciclos) [6, 7]
            repeat(offset.toInt()) { INC(HL) }
        } else {
            // Para bloques grandes (como la imagen o el buffer de fondo)
            // Usamos BC como registro temporal para la suma de 16 bits
            PUSH(BC)           // Protegemos BC si el framework lo usa para otra cosa [3]
            LD(BC, offset)     // Carga el offset (10 ciclos) [8]
            ADD(HL, BC)        // Suma de 16 bits (11 ciclos) [3, 8]
            POP(BC)
        }
        // 2. Transferencia al registro solicitado
        if (outputRegister != HL) {
            when (outputRegister) {
                DE -> EX(DE, HL) // EB - Intercambio rápido en 4 ciclos [3]
                BC -> {
                    LD(B, H) // 4 ciclos [7]
                    LD(C, L) // 4 ciclos [8]
                }

                SP -> LD(SP, HL) // F9 - 6 ciclos [2]
                else -> throw IllegalArgumentException("Not supported output register: $outputRegister")
            }
        }
    }

    fun get(field: TypedField, outputRegister: EightBitRegister) = assembly.apply {
        LD(outputRegister, ref(IX, fieldOffsetForIndexedAccess(field)))
    }

    fun set(field: TypedField, inputRegister: EightBitRegister) = assembly.apply {
        LD(ref(IX, fieldOffsetForIndexedAccess(field)), inputRegister)
    }

    fun set(field: TypedField, value: UByte) = assembly.apply {
        LD(ref(IX, fieldOffsetForIndexedAccess(field)), value)
    }

    fun invoke(label: LabelRef) = assembly.apply {
        CALL(label)
    }

    fun asmApply(block: AsmObjectInstance.() -> Unit) = apply {
        assembly.apply {
            PUSH(IX)
            LD(IX, instanceLabel)
            block()
            POP(IX)
        }
    }

    @OptIn(ExperimentalUnsignedTypes::class)
    fun new(): UShort = assembly.run {
        val address = currentAddress()
        label(instanceLabel)
        fields.forEach { field ->
            val zeroes = UByteArray(field.type.size.toInt()) { 0u }
            DEFB(*zeroes)
        }
        address
    }

    fun getFieldOffset(field: TypedField): UShort {
        var offset: UShort = 0u
        for (f in fields) {
            if (f == field) {
                return (memoryOffset + offset).toUShort()
            } else {
                offset = (offset + f.type.size).toUShort()
            }
        }
        throw IllegalArgumentException("Field offset $offset not found")
    }

    private fun fieldOffsetForIndexedAccess(field: TypedField) =
        getFieldOffset(field).also {
            require(it < 128u) { "Field offset $it must be less than 128." }
        }.toUByte()


    private fun classInstance(field: TypedField) =
        requireNotNull(fieldToClassInstance[field]) { "No class has been found for field $field" }
}