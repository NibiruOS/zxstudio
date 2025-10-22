package zx.studio.core.prg.assembly.model

data class Operation(val operationDef: OperationDef, val args: List<Expression>) : AssemblyLine {
    override fun source() = operationDef.source(args)

    override fun binary() = operationDef.binary(args)
}