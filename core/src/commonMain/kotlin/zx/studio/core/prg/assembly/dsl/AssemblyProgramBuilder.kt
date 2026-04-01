package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.common.BaseAssemblyBuilder
import zx.studio.core.prg.assembly.common.LabelRef
import zx.studio.core.prg.assembly.dsl.SixBitRegister.IX
import zx.studio.core.prg.assembly.dsl.SixBitRegister.IY
import zx.studio.core.prg.assembly.model.*

@OptIn(ExperimentalUnsignedTypes::class)
class AssemblyProgramBuilder : BaseAssemblyBuilder() {
    fun ORG(address: UShort) = startBlock(address)
    fun label(labelRef: LabelRef) = addLabel(labelRef, Label(labelRef.name, currentAddress()))

    fun DEFB(vararg values: UByte) = addLine(DefB(values.toList().map { DecByteLiteral(it) }))
    fun DEFB(value: String) = addLine(StringDefB(value))

    fun ADD(register: EightBitRegister, value: UByte) {
        OpCode.ADD.addOp(register.name, PLACEHOLDER) {
            listOf(HexByteLiteral(value))
        }
    }

    fun ADD(reg1: EightBitRegister, reg2: EightBitRegister) {
        OpCode.ADD.addOp(reg1.name, reg2.name)
    }

    fun ADD(reg1: SixBitRegister, reg2: SixBitRegister) {
        OpCode.ADD.addOp(reg1.name, reg2.name)
    }

    fun AND(value: UByte) {
        OpCode.AND.addOp(PLACEHOLDER) {
            listOf(HexByteLiteral(value))
        }
    }

    fun AND(ref: RegisterMemoryReference) {
        when (ref) {
            is UnindexedRegisterMemoryReference ->
                OpCode.AND.addOp(ref.refName)

            is IndexedRegisterMemoryReference ->
                OpCode.AND.addOp(ref.refName) {
                    listOf(DecByteLiteral(ref.index))
                }
        }
    }

    fun AND(register: EightBitRegister) {
        OpCode.AND.addOp(register.name)
    }

    fun CALL(label: LabelRef) {
        OpCode.CALL.addOp(PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun CP(byte: UByte) {
        OpCode.CP.addOp(PLACEHOLDER) {
            listOf(DecByteLiteral(byte))
        }
    }

    fun CPL() {
        OpCode.CPL.addOp()
    }

    fun DEC(ref: RegisterReference) {
        OpCode.DEC.addOp(ref.name)
    }

    fun DJNZ(label: LabelRef) {
        OpCode.DJNZ.addRelativeJump(label)
    }

    fun EI() {
        OpCode.EI.addOp()
    }

    fun EX(reg1: SixBitRegister, reg2: SixBitRegister) {
        OpCode.EX.addOp(reg1.name, reg2.name)
    }

    fun EXX() {
        OpCode.EXX.addOp()
    }

    fun HALT() {
        OpCode.HALT.addOp()
    }

    fun IM(im: ImToken) {
        OpCode.IM.addOp(im.name)
    }

    fun INC(ref: RegisterReference) {
        OpCode.INC.addOp(ref.name)
    }

    fun JP(label: LabelRef) {
        OpCode.JP.addOp(PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun `JP C`(label: LabelRef) {
        OpCode.JP.addOp("C", PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun `JP NZ`(label: LabelRef) {
        OpCode.JP.addOp("NZ", PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun JR(register: EightBitRegister, label: LabelRef) {
        OpCode.JR.addRelativeJump(label, register.name)
    }

    fun JR(label: LabelRef) {
        OpCode.JR.addRelativeJump(label)
    }

    fun `JR NC`(label: LabelRef) {
        OpCode.JR.addRelativeJump(label, "NC")
    }

    fun `JR NZ`(label: LabelRef) {
        OpCode.JR.addRelativeJump(label, "NZ")
    }

    fun `JR Z`(label: LabelRef) {
        OpCode.JR.addRelativeJump(label, "Z")
    }

    fun `JR C`(label: LabelRef) {
        OpCode.JR.addRelativeJump(label, "C")
    }

    fun LD(register: EightBitRegister, value: UByte) {
        OpCode.LD.addOp(
            listOf(register.name, PLACEHOLDER),
            listOf(HexByteLiteral(value))
        )
    }

    fun LD(register: SixBitRegister, value: UShort) {
        OpCode.LD.addOp(
            listOf(register.name, PLACEHOLDER),
            listOf(HexWordLiteral(value))
        )
    }

    fun LD(register: SixBitRegister, label: LabelRef) {
        OpCode.LD.addOp(register.name, PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun LD(register: RegisterReference, label: LabelMemoryReference) {
        OpCode.LD.addOp(register.name, REF_PLACEHOLDER) {
            listOf(buildLabelRef(label.labelRef))
        }
    }

    fun LD(register: EightBitRegister, ref: HexMemoryReference) {
        OpCode.LD.addOp(
            listOf(register.name, REF_PLACEHOLDER),
            listOf(HexWordLiteral(ref.address))
        )
    }

    fun LD(ref: HexMemoryReference, register: EightBitRegister) {
        OpCode.LD.addOp(
            listOf(REF_PLACEHOLDER, register.name),
            listOf(HexWordLiteral(ref.address))
        )
    }

    fun LD(ref: LabelMemoryReference, register: EightBitRegister) {
        OpCode.LD.addOp(REF_PLACEHOLDER, register.name) {
            listOf(buildLabelRef(ref.labelRef))
        }
    }

    fun LD(register: EightBitRegister, ref: RegisterMemoryReference) {
        when (ref) {
            is UnindexedRegisterMemoryReference ->
                OpCode.LD.addOp(register.name, ref.refName)

            is IndexedRegisterMemoryReference ->
                OpCode.LD.addOp(register.name, ref.refName) {
                    listOf(DecByteLiteral(ref.index))
                }
        }
    }

    fun LD(ref: RegisterMemoryReference, register: EightBitRegister) {
        when (ref) {
            is UnindexedRegisterMemoryReference ->
                OpCode.LD.addOp(ref.refName, register.name)

            is IndexedRegisterMemoryReference ->
                OpCode.LD.addOp(ref.refName, register.name) {
                    listOf(DecByteLiteral(ref.index))
                }
        }
    }

    fun LD(ref: RegisterMemoryReference, value: UByte) {
        when (ref) {
            is UnindexedRegisterMemoryReference ->
                OpCode.LD.addOp(ref.refName, PLACEHOLDER) {
                    listOf(HexByteLiteral(value))
                }

            is IndexedRegisterMemoryReference ->
                OpCode.LD.addOp(ref.refName, PLACEHOLDER) {
                    listOf(DecByteLiteral(ref.index), HexByteLiteral(value))
                }
        }
    }

    fun LD(label: LabelRef, reg: RegisterReference) {
        OpCode.LD.addOp(REF_PLACEHOLDER, reg.name) {
            listOf(buildLabelRef(label))
        }
    }

    fun LD(reg1: EightBitRegister, reg2: EightBitRegister) {
        OpCode.LD.addOp(reg1.name, reg2.name)
    }

    fun LD(reg1: SixBitRegister, reg2: SixBitRegister) {
        OpCode.LD.addOp(reg1.name, reg2.name)
    }

    fun NOP() {
        OpCode.NOP.addOp()
    }

    fun OR(value: UByte) {
        OpCode.OR.addOp(PLACEHOLDER) {
            listOf(HexByteLiteral(value))
        }
    }

    fun OR(register: EightBitRegister) {
        OpCode.OR.addOp(register.name)
    }

    fun OR(ref: RegisterMemoryReference) {
        when (ref) {
            is UnindexedRegisterMemoryReference ->
                OpCode.OR.addOp(ref.refName)

            is IndexedRegisterMemoryReference ->
                OpCode.OR.addOp(ref.refName) {
                    listOf(DecByteLiteral(ref.index))
                }
        }
    }

    fun POP(token: SixBitRegister) {
        OpCode.POP.addOp(token.name)
    }

    fun PUSH(register: SixBitRegister) {
        OpCode.PUSH.addOp(register.name)
    }

    fun RET() {
        OpCode.RET.addOp()
    }

    fun RST(rstToken: RstToken) {
        OpCode.RST.addOp(rstToken.name)
    }

    fun RLA() {
        OpCode.RLA.addOp()
    }

    fun RLCA() {
        OpCode.RLCA.addOp()
    }

    fun RR(register: EightBitRegister) {
        OpCode.RR.addOp(register.name)
    }

    fun RR(registerMemoryReference: RegisterMemoryReference) {
        OpCode.RR.addOp(registerMemoryReference.refName)
    }

    fun RRC(register: EightBitRegister) {
        OpCode.RRC.addOp(register.name)
    }

    fun RRA() {
        OpCode.RRA.addOp()
    }

    fun RRCA() {
        OpCode.RRCA.addOp()
    }

    fun SCF() {
        OpCode.SCF.addOp()
    }

    fun SRL(register: EightBitRegister) {
        OpCode.SRL.addOp(register.name)
    }

    fun SRL(registerMemoryReference: RegisterMemoryReference) {
        OpCode.SRL.addOp(registerMemoryReference.refName)
    }

    fun SUB(value: UByte) {
        OpCode.SUB.addOp(PLACEHOLDER) {
            listOf(HexByteLiteral(value))
        }
    }

    fun SUB(register: EightBitRegister) {
        OpCode.SUB.addOp(register.name)
    }

    fun XOR(register: EightBitRegister) {
        OpCode.XOR.addOp(register.name)
    }

    fun ref(address: UShort) = HexMemoryReference(address)

    fun ref(register: SixBitRegister) = if (register == IX || register == IY) {
        ref(register, 0u)
    } else {
        UnindexedRegisterMemoryReference(register)
    }

    fun ref(register: SixBitRegister, offset: UByte) = if (register == IX || register == IY) {
        IndexedRegisterMemoryReference(register, offset)
    } else {
        throw IllegalArgumentException("Register ${register.name} doesn't support offset")
    }

    fun ref(label: LabelRef) = LabelMemoryReference(label)

    private fun OpCode.addRelativeJump(label: LabelRef, vararg args: String) {
        val instructionAddress = currentAddress()
        addOp(*args, PLACEHOLDER) {
            val offset = getLabel(label).address.toInt() - (instructionAddress.toInt() + 2)
            require(offset >= -128 && offset <= 127) { "Offset for relative jump out of range: $offset jumping to ${label.name}" }
            listOf(RelativeLabelAddress(label.name, offset.toByte()))
        }
    }
}

