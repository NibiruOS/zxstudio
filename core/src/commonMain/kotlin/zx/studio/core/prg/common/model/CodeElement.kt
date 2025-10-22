package zx.studio.core.prg.common.model

interface CodeElement {
    fun source(): String
    fun binary(): List<UByte>
}