package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.common.BaseAssemblyBuilder
import zx.studio.core.prg.assembly.model.*

private const val PLACEHOLDER = "_"

@OptIn(ExperimentalUnsignedTypes::class)
class AssemblyProgramBuilder<L : Enum<L>> : BaseAssemblyBuilder<L>() {
    fun ORG(address: UShort) = startBlock(address)
    fun ORG(address: Int) = ORG(address.toUShort())
    fun label(labelEnum: L) = addLabel(labelEnum, Label(labelEnum.name, currentAddress()))

    fun DEFB(vararg values: UByte) = addLine(DefB(values.toList().map { DecWordLiteral(it.toUShort()) }))
    fun DEFB(vararg values: Int) = DEFB(*values.map { it.toUByte() }.toUByteArray())
    fun DEFB(value: String) = addLine(StringDefB(value))

    fun LD(token: RegisterToken, label: L) {
        OpCode.LD.addOp(token.name, PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun LD(token: RegisterToken, byte: UByte) {
        OpCode.LD.addOp(
            listOf(token.name, PLACEHOLDER),
            listOf<Expression>(HexByteLiteral(byte))
        )
    }

    fun LD(token: RegisterToken, word: UShort) {
        OpCode.LD.addOp(
            listOf(token.name, PLACEHOLDER),
            listOf<Expression>(HexWordLiteral(word))
        )
    }

    fun LD(token: RegisterToken, byteOrWord: Int) = if (byteOrWord < 256) {
        LD(token, byteOrWord.toUByte())
    } else {
        LD(token, byteOrWord.toUShort())
    }

    fun LD(t1: RegisterToken, t2: RegisterToken) {
        OpCode.LD.addOp(t1.name, t2.name)
    }

    fun CP(byte: UByte) {
        OpCode.CP.addOp(PLACEHOLDER) {
            listOf(DecWordLiteral(byte.toUShort()))
        }
    }

    fun CP(byte: Int) = CP(byte.toUByte())

    fun JR(token: RegisterToken, label: L) {
        OpCode.JR.addOp(token.name, PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun JR(label: L) {
        OpCode.JR.addOp(PLACEHOLDER) {
            listOf(buildLabelRef(label))
        }
    }

    fun RST(token: RstToken) {
        OpCode.RST.addOp(token.name)
    }

    fun INC(token: RegisterToken) {
        OpCode.INC.addOp(token.name)
    }

    fun RET() {
        OpCode.RET.addOp()
    }
}

