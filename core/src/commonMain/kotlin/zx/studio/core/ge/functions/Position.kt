package zx.studio.core.ge.functions

import zx.studio.core.ge.functions.Position.X
import zx.studio.core.ge.functions.Position.Y
import zx.studio.core.prg.assembly.dsl.EightBitRegister
import zx.studio.core.prg.assembly.dsl.oo.AsmClass
import zx.studio.core.prg.assembly.dsl.oo.AsmObjectInstance
import zx.studio.core.prg.assembly.dsl.oo.AsmType
import zx.studio.core.prg.assembly.dsl.oo.PrimitiveAsmType.BYTE
import zx.studio.core.prg.assembly.dsl.oo.TypedField

enum class Position(override val type: AsmType) : TypedField {
    X(BYTE),
    Y(BYTE);

    companion object {
        val asmClass = AsmClass(entries) {}
    }
}

data class PositionObject(private val position: AsmObjectInstance) {
    fun getX(outputRegister: EightBitRegister) {
        position.get(X, outputRegister)
    }

    fun setX(x: UByte) {
        position.set(X, x)
    }

    fun setX(inputRegister: EightBitRegister) {
        position.set(X, inputRegister)
    }

    fun setY(y: UByte) {
        position.set(Y, y)
    }

    fun setY(inputRegister: EightBitRegister) {
        position.set(Y, inputRegister)
    }

    fun getY(outputRegister: EightBitRegister) {
        position.get(Y, outputRegister)
    }
}
