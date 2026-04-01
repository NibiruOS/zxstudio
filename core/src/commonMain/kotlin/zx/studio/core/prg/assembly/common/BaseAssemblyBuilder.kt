package zx.studio.core.prg.assembly.common

import zx.studio.core.prg.assembly.model.*

open class BaseAssemblyBuilder {
    private val blocks = mutableListOf<Lazy<AssemblyBlock>>()
    private var currentOrg: Int = -1
    private var currentAddress: Int = -1
    private val labels = mutableMapOf<LabelRef, Label>()
    private val currentLines = mutableListOf<Lazy<AssemblyLine>>()
    private val breakpoints = mutableSetOf<UShort>()

    fun build(): AssemblyProgram {
        addCurrentBlock()
        return AssemblyProgram(
            blocks.map { it.value },
            breakpoints
        )
    }

    fun currentAddress() = if (currentAddress >= 0) {
        currentAddress.toUShort()
    } else {
        throw IllegalStateException("No current address set")
    }

    fun addBreakpoint() {
        breakpoints.add(currentAddress())
    }

    private fun addCurrentBlock() {
        if (currentOrg >= 0) {
            val org = currentOrg.toUShort()
            val lines = currentLines.toList()
            blocks.add(lazy { AssemblyBlock(org, lines.map { it.value }) })
            currentOrg = -1
            currentAddress = -1
            currentLines.clear()
        } else {
            if (!currentLines.isEmpty()) throw IllegalStateException(
                "Lines without address"
            )
        }
    }

    protected fun startBlock(address: UShort) {
        addCurrentBlock()
        currentOrg = address.toInt()
        currentAddress = currentOrg
    }

    protected fun addLabel(labelKey: LabelRef, label: Label) {
        labels[labelKey] = label
        addLine(label)
    }

    private fun addOp(initializer: () -> Operation, definition: OperationDef) {
        addOp(lazy(initializer), definition)
    }

    private fun addOp(op: Lazy<Operation>, definition: OperationDef) {
        addLine(op, definition.machineCode.size)
    }

    protected fun addLine(line: AssemblyLine) {
        addLine(lazyOf(line), line.binary().size)
    }

    private fun addLine(line: Lazy<AssemblyLine>, size: Int) {
        currentLines.add(line)
        currentAddress += size
    }

    protected fun buildLabelRef(labelKey: LabelRef) =
        LabelReference(getLabel(labelKey))

    protected fun getLabel(labelKey: LabelRef) =
        labels[labelKey] ?: throw IllegalArgumentException("Label not found: $labelKey")

    protected fun OpCode.addOp(vararg args: String) = addOp(*args) {
        listOf()
    }

    protected fun OpCode.addOp(vararg args: String, opArgsProvider: () -> List<Expression>) {
        findOperationDef(this, args.toList()).also {
            addOp({ Operation(it, opArgsProvider()) }, it)
        }
    }

    protected fun OpCode.addOp(args: List<String>, opArgs: List<Expression>) {
        findOperationDef(this, args).also {
            addLine(Operation(it, opArgs))
        }
    }
}