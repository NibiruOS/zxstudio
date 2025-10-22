package zx.studio.core.prg.assembly.model

fun main() {
    for (mn in MnemonicGen.entries.filter { !it.name.endsWith("_2") }) {
        val availableArgNames = listOf("byte", "word", "index", "address")
        mn.apply {
            val paramList = params.split(",")
                .joinToString(", ") { "\"$it\"" }

            var tmpMachineCode = machineCode
            availableArgNames.forEach { tmpMachineCode = tmpMachineCode.replace(it, ",$it,") }
            val parsedMachineCode = tmpMachineCode.split(",")
                .map {
                    if (availableArgNames.contains(it)) {
                        listOf(it)
                    } else {
                        it.chunked(2)
                    }
                }.flatten()

            val rawMachineCode = parsedMachineCode.joinToString(", ") {
                if (availableArgNames.contains(it)) {
                    if (it == "word" || it == "address") {
                        "0u,0u"
                    } else {
                        "0u"
                    }
                } else {
                    "0x${it}u"
                }
            }

            val argNames = availableArgNames.map { Pair(it, name.indexOf(it)) }
                .filter { it.second >= 0 }
                .sortedBy { it.second }
                .joinToString(", ") {
                    val size = when (it.first) {
                        "byte", "index" -> 1
                        "word", "address" -> 2
                        else -> throw RuntimeException("Invalid arg ${it.first}")
                    }
                    "ArgDef(\"${it.first}\", ${parsedMachineCode.indexOf(it.first)}, $size)"
                }

            var key = name
            availableArgNames.forEach { key = key.replace(it, "_") }


            println(
                "`$name`(OpCode.${opcode.name}, listOf($paramList), listOf($argNames), listOf($rawMachineCode), \"$key\", \"$description\"),"
            )
        }
    }
}