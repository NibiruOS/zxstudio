package zx.studio.core.prg.assembly.model

enum class OperationDef(
    val opCode: OpCode,
    val opArgs: List<String>,
    val argDefinitions: List<ArgDef>,
    val machineCode: List<UByte>,
    val key: String,
    val description: String
) {
    NOP(OpCode.NOP, listOf(), listOf(), listOf(0x00u), "NOP", "NOP"),
    `LD A,A`(OpCode.LD, listOf("A", "A"), listOf(), listOf(0x7Fu), "LD A,A", "A <- A "),
    `LD A,B`(OpCode.LD, listOf("A", "B"), listOf(), listOf(0x78u), "LD A,B", "A <- B "),
    `LD A,C`(OpCode.LD, listOf("A", "C"), listOf(), listOf(0x79u), "LD A,C", "A <- C "),
    `LD A,D`(OpCode.LD, listOf("A", "D"), listOf(), listOf(0x7Au), "LD A,D", "A <- D "),
    `LD A,E`(OpCode.LD, listOf("A", "E"), listOf(), listOf(0x7Bu), "LD A,E", "A <- E "),
    `LD A,H`(OpCode.LD, listOf("A", "H"), listOf(), listOf(0x7Cu), "LD A,H", "A <- H "),
    `LD A,L`(OpCode.LD, listOf("A", "L"), listOf(), listOf(0x7Du), "LD A,L", "A <- L "),
    `LD A,IXh`(OpCode.LD, listOf("A", "IXh"), listOf(), listOf(0xDDu, 0x7Cu), "LD A,IXh", "A <- IXh"),
    `LD A,IXl`(OpCode.LD, listOf("A", "IXl"), listOf(), listOf(0xDDu, 0x7Du), "LD A,IXl", "A <- IXl"),

    // No se puede cargar directamente de IX a HL, es una limitación física del Z80
//    `LD H,IXh`(OpCode.LD, listOf("H", "IXh"), listOf(), listOf(0xDDu, 0x60u), "LD H,IXh", "H <- IXh"),
//    `LD L,IXl`(OpCode.LD, listOf("L", "IXl"), listOf(), listOf(0xDDu, 0x6Du), "LD L,IXl", "L <- IXl"),
    `LD A,(HL)`(OpCode.LD, listOf("A", "(HL)"), listOf(), listOf(0x7Eu), "LD A,(HL)", "A <- (HL) "),
    `LD A,(BC)`(OpCode.LD, listOf("A", "(BC)"), listOf(), listOf(0x0Au), "LD A,(BC)", "A <- (BC) "),
    `LD A,(DE)`(OpCode.LD, listOf("A", "(DE)"), listOf(), listOf(0x1Au), "LD A,(DE)", "A <- (DE) "),
    `LD A,(word)`(
        OpCode.LD,
        listOf("A", "(word)"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x3Au, 0u, 0u),
        "LD A,(_)",
        "A <- (word) "
    ),
    `LD A,(IX+index)`(
        OpCode.LD,
        listOf("A", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x7Eu, 0u),
        "LD A,(IX+_)",
        "A <- (IX+index) "
    ),
    `LD A,(IY+index)`(
        OpCode.LD,
        listOf("A", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x7Eu, 0u),
        "LD A,(IY+_)",
        "A <- (IY+index) "
    ),
    `LD B,A`(OpCode.LD, listOf("B", "A"), listOf(), listOf(0x47u), "LD B,A", "B <- A "),
    `LD B,B`(OpCode.LD, listOf("B", "B"), listOf(), listOf(0x40u), "LD B,B", "B <- B "),
    `LD B,C`(OpCode.LD, listOf("B", "C"), listOf(), listOf(0x41u), "LD B,C", "B <- C "),
    `LD B,D`(OpCode.LD, listOf("B", "D"), listOf(), listOf(0x42u), "LD B,D", "B <- D "),
    `LD B,E`(OpCode.LD, listOf("B", "E"), listOf(), listOf(0x43u), "LD B,E", "B <- E "),
    `LD B,H`(OpCode.LD, listOf("B", "H"), listOf(), listOf(0x44u), "LD B,H", "B <- H "),
    `LD B,L`(OpCode.LD, listOf("B", "L"), listOf(), listOf(0x45u), "LD B,L", "B <- L "),
    `LD B,(HL)`(OpCode.LD, listOf("B", "(HL)"), listOf(), listOf(0x46u), "LD B,(HL)", "B <- (HL) "),
    `LD B,(IX+index)`(
        OpCode.LD,
        listOf("B", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x46u, 0u),
        "LD B,(IX+_)",
        "B <- (IX+index) "
    ),
    `LD B,(IY+index)`(
        OpCode.LD,
        listOf("B", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x46u, 0u),
        "LD B,(IY+_)",
        "B <- (IY+index) "
    ),
    `LD C,A`(OpCode.LD, listOf("C", "A"), listOf(), listOf(0x4Fu), "LD C,A", "C <- A "),
    `LD C,B`(OpCode.LD, listOf("C", "B"), listOf(), listOf(0x48u), "LD C,B", "C <- B "),
    `LD C,C`(OpCode.LD, listOf("C", "C"), listOf(), listOf(0x49u), "LD C,C", "C <- C "),
    `LD C,D`(OpCode.LD, listOf("C", "D"), listOf(), listOf(0x4Au), "LD C,D", "C <- D "),
    `LD C,E`(OpCode.LD, listOf("C", "E"), listOf(), listOf(0x4Bu), "LD C,E", "C <- E "),
    `LD C,H`(OpCode.LD, listOf("C", "H"), listOf(), listOf(0x4Cu), "LD C,H", "C <- H "),
    `LD C,L`(OpCode.LD, listOf("C", "L"), listOf(), listOf(0x4Du), "LD C,L", "C <- L "),
    `LD C,(HL)`(OpCode.LD, listOf("C", "(HL)"), listOf(), listOf(0x4Eu), "LD C,(HL)", "C <- (HL) "),
    `LD C,(IX+index)`(
        OpCode.LD,
        listOf("C", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x4Eu, 0u),
        "LD C,(IX+_)",
        "C <- (IX+index) "
    ),
    `LD C,(IY+index)`(
        OpCode.LD,
        listOf("C", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x4Eu, 0u),
        "LD C,(IY+_)",
        "C <- (IY+index) "
    ),
    `LD D,A`(OpCode.LD, listOf("D", "A"), listOf(), listOf(0x57u), "LD D,A", "D <- A "),
    `LD D,B`(OpCode.LD, listOf("D", "B"), listOf(), listOf(0x50u), "LD D,B", "D <- B "),
    `LD D,C`(OpCode.LD, listOf("D", "C"), listOf(), listOf(0x51u), "LD D,C", "D <- C "),
    `LD D,D`(OpCode.LD, listOf("D", "D"), listOf(), listOf(0x52u), "LD D,D", "D <- D "),
    `LD D,E`(OpCode.LD, listOf("D", "E"), listOf(), listOf(0x53u), "LD D,E", "D <- E "),
    `LD D,H`(OpCode.LD, listOf("D", "H"), listOf(), listOf(0x54u), "LD D,H", "D <- H "),
    `LD D,L`(OpCode.LD, listOf("D", "L"), listOf(), listOf(0x55u), "LD D,L", "D <- L "),
    `LD D,(HL)`(OpCode.LD, listOf("D", "(HL)"), listOf(), listOf(0x56u), "LD D,(HL)", "D <- (HL) "),
    `LD D,(IX+index)`(
        OpCode.LD,
        listOf("D", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x56u, 0u),
        "LD D,(IX+_)",
        "D <- (IX+index) "
    ),
    `LD D,(IY+index)`(
        OpCode.LD,
        listOf("D", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x56u, 0u),
        "LD D,(IY+_)",
        "D <- (IY+index) "
    ),
    `LD E,A`(OpCode.LD, listOf("E", "A"), listOf(), listOf(0x5Fu), "LD E,A", "E <- A "),
    `LD E,B`(OpCode.LD, listOf("E", "B"), listOf(), listOf(0x58u), "LD E,B", "E <- B "),
    `LD E,C`(OpCode.LD, listOf("E", "C"), listOf(), listOf(0x59u), "LD E,C", "E <- C "),
    `LD E,D`(OpCode.LD, listOf("E", "D"), listOf(), listOf(0x5Au), "LD E,D", "E <- D "),
    `LD E,E`(OpCode.LD, listOf("E", "E"), listOf(), listOf(0x5Bu), "LD E,E", "E <- E "),
    `LD E,H`(OpCode.LD, listOf("E", "H"), listOf(), listOf(0x5Cu), "LD E,H", "E <- H "),
    `LD E,L`(OpCode.LD, listOf("E", "L"), listOf(), listOf(0x5Du), "LD E,L", "E <- L "),
    `LD E,(HL)`(OpCode.LD, listOf("E", "(HL)"), listOf(), listOf(0x5Eu), "LD E,(HL)", "E <- (HL) "),
    `LD E,(IX+index)`(
        OpCode.LD,
        listOf("E", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x5Eu, 0u),
        "LD E,(IX+_)",
        "E <- (IX+index) "
    ),
    `LD E,(IY+index)`(
        OpCode.LD,
        listOf("E", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x5Eu, 0u),
        "LD E,(IY+_)",
        "E <- (IY+index) "
    ),
    `LD H,A`(OpCode.LD, listOf("H", "A"), listOf(), listOf(0x67u), "LD H,A", "H <- A "),
    `LD H,B`(OpCode.LD, listOf("H", "B"), listOf(), listOf(0x60u), "LD H,B", "H <- B "),
    `LD H,C`(OpCode.LD, listOf("H", "C"), listOf(), listOf(0x61u), "LD H,C", "H <- C "),
    `LD H,D`(OpCode.LD, listOf("H", "D"), listOf(), listOf(0x62u), "LD H,D", "H <- D "),
    `LD H,E`(OpCode.LD, listOf("H", "E"), listOf(), listOf(0x63u), "LD H,E", "H <- E "),
    `LD H,H`(OpCode.LD, listOf("H", "H"), listOf(), listOf(0x64u), "LD H,H", "H <- H "),
    `LD H,L`(OpCode.LD, listOf("H", "L"), listOf(), listOf(0x65u), "LD H,L", "H <- L "),
    `LD H,(HL)`(OpCode.LD, listOf("H", "(HL)"), listOf(), listOf(0x66u), "LD H,(HL)", "H <- (HL) "),
    `LD H,(IX+index)`(
        OpCode.LD,
        listOf("H", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x66u, 0u),
        "LD H,(IX+_)",
        "H <- (IX+index) "
    ),
    `LD H,(IY+index)`(
        OpCode.LD,
        listOf("H", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x66u, 0u),
        "LD H,(IY+_)",
        "H <- (IY+index) "
    ),
    `LD L,A`(OpCode.LD, listOf("L", "A"), listOf(), listOf(0x6Fu), "LD L,A", "L <- A "),
    `LD L,B`(OpCode.LD, listOf("L", "B"), listOf(), listOf(0x68u), "LD L,B", "L <- B "),
    `LD L,C`(OpCode.LD, listOf("L", "C"), listOf(), listOf(0x69u), "LD L,C", "L <- C "),
    `LD L,D`(OpCode.LD, listOf("L", "D"), listOf(), listOf(0x6Au), "LD L,D", "L <- D "),
    `LD L,E`(OpCode.LD, listOf("L", "E"), listOf(), listOf(0x6Bu), "LD L,E", "L <- E "),
    `LD L,H`(OpCode.LD, listOf("L", "H"), listOf(), listOf(0x6Cu), "LD L,H", "L <- H "),
    `LD L,L`(OpCode.LD, listOf("L", "L"), listOf(), listOf(0x6Du), "LD L,L", "L <- L "),
    `LD L,(HL)`(OpCode.LD, listOf("L", "(HL)"), listOf(), listOf(0x6Eu), "LD L,(HL)", "L <- (HL) "),
    `LD L,(IX+index)`(
        OpCode.LD,
        listOf("L", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x6Eu, 0u),
        "LD L,(IX+_)",
        "L <- (IX+index) "
    ),
    `LD L,(IY+index)`(
        OpCode.LD,
        listOf("L", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x6Eu, 0u),
        "LD L,(IY+_)",
        "L <- (IY+index) "
    ),
    `LD (HL),A`(OpCode.LD, listOf("(HL)", "A"), listOf(), listOf(0x77u), "LD (HL),A", "(HL) <- A "),
    `LD (HL),B`(OpCode.LD, listOf("(HL)", "B"), listOf(), listOf(0x70u), "LD (HL),B", "(HL) <- B "),
    `LD (HL),C`(OpCode.LD, listOf("(HL)", "C"), listOf(), listOf(0x71u), "LD (HL),C", "(HL) <- C "),
    `LD (HL),D`(OpCode.LD, listOf("(HL)", "D"), listOf(), listOf(0x72u), "LD (HL),D", "(HL) <- D "),
    `LD (HL),E`(OpCode.LD, listOf("(HL)", "E"), listOf(), listOf(0x73u), "LD (HL),E", "(HL) <- E "),
    `LD (HL),H`(OpCode.LD, listOf("(HL)", "H"), listOf(), listOf(0x74u), "LD (HL),H", "(HL) <- H "),
    `LD (HL),L`(OpCode.LD, listOf("(HL)", "L"), listOf(), listOf(0x75u), "LD (HL),L", "(HL) <- L "),
    `LD (IX+index),A`(
        OpCode.LD,
        listOf("(IX+index)", "A"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x77u, 0u),
        "LD (IX+_),A",
        "(IX+index) <- A "
    ),
    `LD (IX+index),B`(
        OpCode.LD,
        listOf("(IX+index)", "B"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x70u, 0u),
        "LD (IX+_),B",
        "(IX+index) <- B "
    ),
    `LD (IX+index),C`(
        OpCode.LD,
        listOf("(IX+index)", "C"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x71u, 0u),
        "LD (IX+_),C",
        "(IX+index) <- C "
    ),
    `LD (IX+index),D`(
        OpCode.LD,
        listOf("(IX+index)", "D"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x72u, 0u),
        "LD (IX+_),D",
        "(IX+index) <- D "
    ),
    `LD (IX+index),E`(
        OpCode.LD,
        listOf("(IX+index)", "E"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x73u, 0u),
        "LD (IX+_),E",
        "(IX+index) <- E "
    ),
    `LD (IX+index),H`(
        OpCode.LD,
        listOf("(IX+index)", "H"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x74u, 0u),
        "LD (IX+_),H",
        "(IX+index) <- H "
    ),
    `LD (IX+index),L`(
        OpCode.LD,
        listOf("(IX+index)", "L"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x75u, 0u),
        "LD (IX+_),L",
        "(IX+index) <- L "
    ),
    `LD (IX+index),byte`(
        OpCode.LD,
        listOf("(IX+index)", "byte"),
        listOf(ArgDef("index", 2, 1), ArgDef("byte", 3, 1)),
        listOf(0xDDu, 0x36u, 0u, 0u),
        "LD (IX+_),_",
        "(IX+index) <- byte "
    ),
    `LD IXh,A`(OpCode.LD, listOf("IXh", "A"), listOf(), listOf(0xDDu, 0x67u), "LD IXh,A", "IXh <- A"),
    `LD IXl,A`(OpCode.LD, listOf("IXl", "A"), listOf(), listOf(0xDDu, 0x6Fu), "LD IXl,A", "IXl <- A"),
    `LD (IY+index),A`(
        OpCode.LD,
        listOf("(IY+index)", "A"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x77u, 0u),
        "LD (IY+_),A",
        "(IY+index) <- A "
    ),
    `LD (IY+index),B`(
        OpCode.LD,
        listOf("(IY+index)", "B"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x70u, 0u),
        "LD (IY+_),B",
        "(IY+index) <- B "
    ),
    `LD (IY+index),C`(
        OpCode.LD,
        listOf("(IY+index)", "C"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x71u, 0u),
        "LD (IY+_),C",
        "(IY+index) <- C "
    ),
    `LD (IY+index),D`(
        OpCode.LD,
        listOf("(IY+index)", "D"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x72u, 0u),
        "LD (IY+_),D",
        "(IY+index) <- D "
    ),
    `LD (IY+index),E`(
        OpCode.LD,
        listOf("(IY+index)", "E"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x73u, 0u),
        "LD (IY+_),E",
        "(IY+index) <- E "
    ),
    `LD (IY+index),H`(
        OpCode.LD,
        listOf("(IY+index)", "H"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x74u, 0u),
        "LD (IY+_),H",
        "(IY+index) <- H "
    ),
    `LD (IY+index),L`(
        OpCode.LD,
        listOf("(IY+index)", "L"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x75u, 0u),
        "LD (IY+_),L",
        "(IY+index) <- L "
    ),
    `LD (IY+index),byte`(
        OpCode.LD,
        listOf("(IY+index)", "byte"),
        listOf(ArgDef("index", 2, 1), ArgDef("byte", 3, 1)),
        listOf(0xFDu, 0x76u, 0u, 0u),
        "LD (IY+_),_",
        "(IY+index) <- byte "
    ),
    `LD IYh,A`(OpCode.LD, listOf("IYh", "A"), listOf(), listOf(0xFDu, 0x67u), "LD IYh,A", "IYh <- A"),
    `LD IYl,A`(OpCode.LD, listOf("IYl", "A"), listOf(), listOf(0xFDu, 0x6Fu), "LD IYl,A", "IYl <- A"),
    `LD A,byte`(
        OpCode.LD,
        listOf("A", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x3Eu, 0u),
        "LD A,_",
        "A <- byte "
    ),
    `LD B,byte`(
        OpCode.LD,
        listOf("B", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x06u, 0u),
        "LD B,_",
        "B <- byte "
    ),
    `LD C,byte`(
        OpCode.LD,
        listOf("C", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x0Eu, 0u),
        "LD C,_",
        "C <- byte "
    ),
    `LD D,byte`(
        OpCode.LD,
        listOf("D", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x16u, 0u),
        "LD D,_",
        "D <- byte "
    ),
    `LD E,byte`(
        OpCode.LD,
        listOf("E", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x1Eu, 0u),
        "LD E,_",
        "E <- byte "
    ),
    `LD H,byte`(
        OpCode.LD,
        listOf("H", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x26u, 0u),
        "LD H,_",
        "H <- byte "
    ),
    `LD L,byte`(
        OpCode.LD,
        listOf("L", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x2Eu, 0u),
        "LD L,_",
        "L <- byte "
    ),
    `LD (HL),byte`(
        OpCode.LD,
        listOf("(HL)", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0x36u, 0u),
        "LD (HL),_",
        "(HL) <- byte "
    ),
    `LD (BC),A`(OpCode.LD, listOf("(BC)", "A"), listOf(), listOf(0x02u), "LD (BC),A", "(BC) <- A "),
    `LD (DE),A`(OpCode.LD, listOf("(DE)", "A"), listOf(), listOf(0x12u), "LD (DE),A", "(DE) <- A "),
    `LD (word),A`(
        OpCode.LD,
        listOf("(word)", "A"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x32u, 0u, 0u),
        "LD (_),A",
        "(word) <- A "
    ),
    `LD BC,word`(
        OpCode.LD,
        listOf("BC", "word"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x01u, 0u, 0u),
        "LD BC,_",
        "BC <- word"
    ),
    `LD DE,word`(
        OpCode.LD,
        listOf("DE", "word"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x11u, 0u, 0u),
        "LD DE,_",
        "DE <- word"
    ),
    `LD HL,word`(
        OpCode.LD,
        listOf("HL", "word"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x21u, 0u, 0u),
        "LD HL,_",
        "HL <- word"
    ),
    `LD SP,word`(
        OpCode.LD,
        listOf("SP", "word"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x31u, 0u, 0u),
        "LD SP,_",
        "SP <- word"
    ),
    `LD IX,word`(
        OpCode.LD,
        listOf("IX", "word"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xDDu, 0x21u, 0u, 0u),
        "LD IX,_",
        "IX <- word"
    ),
    `LD IY,word`(
        OpCode.LD,
        listOf("IY", "word"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xFDu, 0x21u, 0u, 0u),
        "LD IY,_",
        "IY <- word"
    ),
    `LD HL,(word)`(
        OpCode.LD,
        listOf("HL", "(word)"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x2Au, 0u, 0u),
        "LD HL,(_)",
        "HL <- (word)"
    ),
    `LD BC,(word)`(
        OpCode.LD,
        listOf("BC", "(word)"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x4Bu, 0u, 0u),
        "LD BC,(_)",
        "BC <- (word)"
    ),
    `LD DE,(word)`(
        OpCode.LD,
        listOf("DE", "(word)"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x5Bu, 0u, 0u),
        "LD DE,(_)",
        "DE <- (word)"
    ),
    `LD SP,(word)`(
        OpCode.LD,
        listOf("SP", "(word)"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x7Bu, 0u, 0u),
        "LD SP,(_)",
        "SP <- (word)"
    ),
    `LD IX,(word)`(
        OpCode.LD,
        listOf("IX", "(word)"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xDDu, 0x2Au, 0u, 0u),
        "LD IX,(_)",
        "IX <- (word)"
    ),
    `LD IY,(word)`(
        OpCode.LD,
        listOf("IY", "(word)"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xFDu, 0x2Au, 0u, 0u),
        "LD IY,(_)",
        "IY <- (word)"
    ),
    `LD (word),HL`(
        OpCode.LD,
        listOf("(word)", "HL"),
        listOf(ArgDef("word", 1, 2)),
        listOf(0x22u, 0u, 0u),
        "LD (_),HL",
        "(word) <- HL"
    ),
    `LD (word),BC`(
        OpCode.LD,
        listOf("(word)", "BC"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x43u, 0u, 0u),
        "LD (_),BC",
        "(word) <- BC"
    ),
    `LD (word),DE`(
        OpCode.LD,
        listOf("(word)", "DE"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x53u, 0u, 0u),
        "LD (_),DE",
        "(word) <- DE"
    ),
    `LD (word),IX`(
        OpCode.LD,
        listOf("(word)", "IX"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xDDu, 0x22u, 0u, 0u),
        "LD (_),IX",
        "(word) <- IX"
    ),
    `LD (word),IY`(
        OpCode.LD,
        listOf("(word)", "IY"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xFDu, 0x22u, 0u, 0u),
        "LD (_),IY",
        "(word) <- IY"
    ),
    `LD (word),SP`(
        OpCode.LD,
        listOf("(word)", "SP"),
        listOf(ArgDef("word", 2, 2)),
        listOf(0xEDu, 0x73u, 0u, 0u),
        "LD (_),SP",
        "(word) <- SP"
    ),
    `LD SP,HL`(OpCode.LD, listOf("SP", "HL"), listOf(), listOf(0xF9u), "LD SP,HL", "SP <- HL"),
    `LD SP,IX`(OpCode.LD, listOf("SP", "IX"), listOf(), listOf(0xDDu, 0xF9u), "LD SP,IX", "SP <- IX"),
    `LD SP,IY`(OpCode.LD, listOf("SP", "IY"), listOf(), listOf(0xFDu, 0xF9u), "LD SP,IY", "SP <- IY"),
    `EX AF,AF'`(OpCode.EX, listOf("AF", "AF'"), listOf(), listOf(0x08u), "EX AF,AF'", "AF <-> AF' "),
    `EX DE,HL`(OpCode.EX, listOf("DE", "HL"), listOf(), listOf(0xEBu), "EX DE,HL", "HL <-> DE "),
    `EX (SP),HL`(OpCode.EX, listOf("(SP)", "HL"), listOf(), listOf(0xE3u), "EX (SP),HL", "H <-> (SP+1); L <-> (SP) "),
    `EX (SP),IX`(
        OpCode.EX,
        listOf("(SP)", "IX"),
        listOf(),
        listOf(0xDDu, 0xE3u),
        "EX (SP),IX",
        "IXh <-> (SP+1); IXl <-> (SP) "
    ),
    `EX (SP),IY`(
        OpCode.EX,
        listOf("(SP)", "IY"),
        listOf(),
        listOf(0xFDu, 0xE3u),
        "EX (SP),IY",
        "IYh <-> (SP+1); IYl <-> (SP) "
    ),
    EXX(OpCode.EXX, listOf(), listOf(), listOf(0xD9u), "EXX", "BC/DE/HL <-> BC'/DE'/HL' "),
    HALT(OpCode.HALT, listOf(), listOf(), listOf(0x76u), "HALT", "HALT"),
    `ADD A,A`(OpCode.ADD, listOf("A", "A"), listOf(), listOf(0x87u), "ADD A,A", "A <- A + A "),
    `ADD A,B`(OpCode.ADD, listOf("A", "B"), listOf(), listOf(0x80u), "ADD A,B", "A <- A + B "),
    `ADD A,C`(OpCode.ADD, listOf("A", "C"), listOf(), listOf(0x81u), "ADD A,C", "A <- A + C "),
    `ADD A,D`(OpCode.ADD, listOf("A", "D"), listOf(), listOf(0x82u), "ADD A,D", "A <- A + D "),
    `ADD A,E`(OpCode.ADD, listOf("A", "E"), listOf(), listOf(0x83u), "ADD A,E", "A <- A + E "),
    `ADD A,H`(OpCode.ADD, listOf("A", "H"), listOf(), listOf(0x84u), "ADD A,H", "A <- A + H "),
    `ADD A,L`(OpCode.ADD, listOf("A", "L"), listOf(), listOf(0x85u), "ADD A,L", "A <- A + L "),
    `ADD A,(HL)`(OpCode.ADD, listOf("A", "(HL)"), listOf(), listOf(0x86u), "ADD A,(HL)", "A <- A + (HL) "),
    `ADD A,(IX+index)`(
        OpCode.ADD,
        listOf("A", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x86u, 0u),
        "ADD A,(IX+_)",
        "A <- A + (IX+index)"
    ),
    `ADD A,(IY+index)`(
        OpCode.ADD,
        listOf("A", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x86u, 0u),
        "ADD A,(IY+_)",
        "A <- A + (IY+index)"
    ),
    `ADD A,byte`(
        OpCode.ADD,
        listOf("A", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xC6u, 0u),
        "ADD A,_",
        "A <- A + byte "
    ),
    `ADC A,A`(OpCode.ADC, listOf("A", "A"), listOf(), listOf(0x8Fu), "ADC A,A", "A <- A + A + Carry "),
    `ADC A,B`(OpCode.ADC, listOf("A", "B"), listOf(), listOf(0x88u), "ADC A,B", "A <- A + B + Carry "),
    `ADC A,C`(OpCode.ADC, listOf("A", "C"), listOf(), listOf(0x89u), "ADC A,C", "A <- A + C + Carry "),
    `ADC A,D`(OpCode.ADC, listOf("A", "D"), listOf(), listOf(0x8Au), "ADC A,D", "A <- A + D + Carry "),
    `ADC A,E`(OpCode.ADC, listOf("A", "E"), listOf(), listOf(0x8Bu), "ADC A,E", "A <- A + E + Carry "),
    `ADC A,H`(OpCode.ADC, listOf("A", "H"), listOf(), listOf(0x8Cu), "ADC A,H", "A <- A + H + Carry "),
    `ADC A,L`(OpCode.ADC, listOf("A", "L"), listOf(), listOf(0x8Du), "ADC A,L", "A <- A + L + Carry "),
    `ADC A,(HL)`(OpCode.ADC, listOf("A", "(HL)"), listOf(), listOf(0x8Eu), "ADC A,(HL)", "A <- A + (HL) + Carry "),
    `ADC A,(IX+index)`(
        OpCode.ADC,
        listOf("A", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x8Eu, 0u),
        "ADC A,(IX+_)",
        "A <- A + (IX+index) + Carry"
    ),
    `ADC A,(IY+index)`(
        OpCode.ADC,
        listOf("A", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x8Eu, 0u),
        "ADC A,(IY+_)",
        "A <- A + (IY+index) + Carry"
    ),
    `ADC A,byte`(
        OpCode.ADC,
        listOf("A", "byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xCEu, 0u),
        "ADC A,_",
        "A <- A + byte + Carry "
    ),
    `SUB A`(OpCode.SUB, listOf("A"), listOf(), listOf(0x97u), "SUB A", "A <- A - A"),
    `SUB B`(OpCode.SUB, listOf("B"), listOf(), listOf(0x90u), "SUB B", "A <- A - B"),
    `SUB C`(OpCode.SUB, listOf("C"), listOf(), listOf(0x91u), "SUB C", "A <- A - C"),
    `SUB D`(OpCode.SUB, listOf("D"), listOf(), listOf(0x92u), "SUB D", "A <- A - D"),
    `SUB E`(OpCode.SUB, listOf("E"), listOf(), listOf(0x93u), "SUB E", "A <- A - E"),
    `SUB H`(OpCode.SUB, listOf("H"), listOf(), listOf(0x94u), "SUB H", "A <- A - H"),
    `SUB L`(OpCode.SUB, listOf("L"), listOf(), listOf(0x95u), "SUB L", "A <- A - L"),
    `SUB (HL)`(OpCode.SUB, listOf("(HL)"), listOf(), listOf(0x96u), "SUB (HL)", "A <- A - (HL)"),
    `SUB (IX+index)`(
        OpCode.SUB,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x96u, 0u),
        "SUB (IX+_)",
        "A <- A - (IX+index)"
    ),
    `SUB (IY+index)`(
        OpCode.SUB,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x96u, 0u),
        "SUB (IY+_)",
        "A <- A - (IY+index)"
    ),
    `SUB byte`(OpCode.SUB, listOf("byte"), listOf(ArgDef("byte", 1, 1)), listOf(0xD6u, 0u), "SUB _", "A <- A - byte"),
    `SBC A`(OpCode.SBC, listOf("A"), listOf(), listOf(0x9Fu), "SBC A", "A <- A - A - Carry"),
    `SBC B`(OpCode.SBC, listOf("B"), listOf(), listOf(0x98u), "SBC B", "A <- A - B - Carry"),
    `SBC C`(OpCode.SBC, listOf("C"), listOf(), listOf(0x99u), "SBC C", "A <- A - C - Carry"),
    `SBC D`(OpCode.SBC, listOf("D"), listOf(), listOf(0x9Au), "SBC D", "A <- A - D - Carry"),
    `SBC E`(OpCode.SBC, listOf("E"), listOf(), listOf(0x9Bu), "SBC E", "A <- A - E - Carry"),
    `SBC H`(OpCode.SBC, listOf("H"), listOf(), listOf(0x9Cu), "SBC H", "A <- A - H - Carry"),
    `SBC L`(OpCode.SBC, listOf("L"), listOf(), listOf(0x9Du), "SBC L", "A <- A - L - Carry"),
    `SBC (HL)`(OpCode.SBC, listOf("(HL)"), listOf(), listOf(0x9Eu), "SBC (HL)", "A <- A - (HL) - Carry"),
    `SBC (IX+index)`(
        OpCode.SBC,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x9Eu, 0u),
        "SBC (IX+_)",
        "A <- A - (IX+index) - Carry"
    ),
    `SBC (IY+index)`(
        OpCode.SBC,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x9Eu, 0u),
        "SBC (IY+_)",
        "A <- A - (IY+index) - Carry"
    ),
    `SBC byte`(
        OpCode.SBC,
        listOf("byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xDEu, 0u),
        "SBC _",
        "A <- A - byte - Carry"
    ),
    `ADD HL,BC`(OpCode.ADD, listOf("HL", "BC"), listOf(), listOf(0x09u), "ADD HL,BC", "HL <- HL + BC"),
    `ADD HL,DE`(OpCode.ADD, listOf("HL", "DE"), listOf(), listOf(0x19u), "ADD HL,DE", "HL <- HL + DE"),
    `ADD HL,HL`(OpCode.ADD, listOf("HL", "HL"), listOf(), listOf(0x29u), "ADD HL,HL", "HL <- HL + HL"),
    `ADD HL,SP`(OpCode.ADD, listOf("HL", "SP"), listOf(), listOf(0x39u), "ADD HL,SP", "HL <- HL + SP"),
    `ADD IX,BC`(OpCode.ADD, listOf("IX", "BC"), listOf(), listOf(0xDDu, 0x09u), "ADD IX,BC", "IX <- IX + BC"),
    `ADD IX,DE`(OpCode.ADD, listOf("IX", "DE"), listOf(), listOf(0xDDu, 0x19u), "ADD IX,DE", "IX <- IX + DE"),
    `ADD IX,IX`(OpCode.ADD, listOf("IX", "IX"), listOf(), listOf(0xDDu, 0x29u), "ADD IX,IX", "IX <- IX + IX"),
    `ADD IX,SP`(OpCode.ADD, listOf("IX", "SP"), listOf(), listOf(0xDDu, 0x39u), "ADD IX,SP", "IX <- IX + SP"),
    `ADD IY,BC`(OpCode.ADD, listOf("IY", "BC"), listOf(), listOf(0xFDu, 0x09u), "ADD IY,BC", "IY <- IY + BC"),
    `ADD IY,DE`(OpCode.ADD, listOf("IY", "DE"), listOf(), listOf(0xFDu, 0x19u), "ADD IY,DE", "IY <- IY + DE"),
    `ADD IY,IY`(OpCode.ADD, listOf("IY", "IY"), listOf(), listOf(0xFDu, 0x29u), "ADD IY,IY", "IY <- IY + IY"),
    `ADD IY,SP`(OpCode.ADD, listOf("IY", "SP"), listOf(), listOf(0xFDu, 0x39u), "ADD IY,SP", "IY <- IY + SP"),
    `ADC HL,BC`(OpCode.ADC, listOf("HL", "BC"), listOf(), listOf(0xEDu, 0x4Au), "ADC HL,BC", "HL <- HL + BC + Carry"),
    `ADC HL,DE`(OpCode.ADC, listOf("HL", "DE"), listOf(), listOf(0xEDu, 0x5Au), "ADC HL,DE", "HL <- HL + DE + Carry"),
    `ADC HL,HL`(OpCode.ADC, listOf("HL", "HL"), listOf(), listOf(0xEDu, 0x6Au), "ADC HL,HL", "HL <- HL + HL + Carry"),
    `ADC HL,SP`(OpCode.ADC, listOf("HL", "SP"), listOf(), listOf(0xEDu, 0x7Au), "ADC HL,SP", "HL <- HL + SP + Carry"),
    `SBC HL,BC`(OpCode.SBC, listOf("HL", "BC"), listOf(), listOf(0xEDu, 0x42u), "SBC HL,BC", "HL <- HL - BC - Carry"),
    `SBC HL,DE`(OpCode.SBC, listOf("HL", "DE"), listOf(), listOf(0xEDu, 0x52u), "SBC HL,DE", "HL <- HL - DE - Carry"),
    `SBC HL,HL`(OpCode.SBC, listOf("HL", "HL"), listOf(), listOf(0xEDu, 0x62u), "SBC HL,HL", "HL <- HL - HL - Carry"),
    `SBC HL,SP`(OpCode.SBC, listOf("HL", "SP"), listOf(), listOf(0xEDu, 0x72u), "SBC HL,SP", "HL <- HL - SP - Carry"),
    DI(OpCode.DI, listOf(), listOf(), listOf(0xF3u), "DI", "IFF <- 0"),
    EI(OpCode.EI, listOf(), listOf(), listOf(0xFBu), "EI", "IFF <- 1"),
    `IM 0`(OpCode.IM, listOf("0"), listOf(), listOf(0xEDu, 0x46u), "IM 0", "---"),
    `IM 1`(OpCode.IM, listOf("1"), listOf(), listOf(0xEDu, 0x56u), "IM 1", "---"),
    `IM 2`(OpCode.IM, listOf("2"), listOf(), listOf(0xEDu, 0x5Eu), "IM 2", "---"),
    `LD A,I`(OpCode.LD, listOf("A", "I"), listOf(), listOf(0xEDu, 0x57u), "LD A,I", "A <- Interrupt Page "),
    `LD I,A`(OpCode.LD, listOf("I", "A"), listOf(), listOf(0xEDu, 0x47u), "LD I,A", "Interrupt Page <- A "),
    `LD A,R`(OpCode.LD, listOf("A", "R"), listOf(), listOf(0xEDu, 0x5Fu), "LD A,R", "A <- Refresh Register "),
    `LD R,A`(OpCode.LD, listOf("R", "A"), listOf(), listOf(0xEDu, 0x4Fu), "LD R,A", "Refresh Register <- A "),
    HLT(OpCode.HLT, listOf(), listOf(), listOf(0x76u), "HLT", "NOP;PC <- PC-1"),
    `INC A`(OpCode.INC, listOf("A"), listOf(), listOf(0x3Cu), "INC A", "A <- A + 1"),
    `INC B`(OpCode.INC, listOf("B"), listOf(), listOf(0x4u), "INC B", "B <- B + 1"),
    `INC C`(OpCode.INC, listOf("C"), listOf(), listOf(0x0Cu), "INC C", "C <- C + 1"),
    `INC D`(OpCode.INC, listOf("D"), listOf(), listOf(0x14u), "INC D", "D <- D + 1"),
    `INC E`(OpCode.INC, listOf("E"), listOf(), listOf(0x1Cu), "INC E", "E <- E + 1"),
    `INC H`(OpCode.INC, listOf("H"), listOf(), listOf(0x24u), "INC H", "H <- H + 1"),
    `INC L`(OpCode.INC, listOf("L"), listOf(), listOf(0x2Cu), "INC L", "L <- L + 1"),
    `INC (HL)`(OpCode.INC, listOf("(HL)"), listOf(), listOf(0x34u), "INC (HL)", "(HL) <- (HL) + 1"),
    `INC (IX+index)`(
        OpCode.INC,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0x34u, 0u),
        "INC (IX+_)",
        "(IX+index) <- (IX+index) + 1"
    ),
    `INC (IY+index)`(
        OpCode.INC,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0x34u, 0u),
        "INC (IY+_)",
        "(IY+index) <- (IY+index) + 1"
    ),
    `DEC A`(OpCode.DEC, listOf("A"), listOf(), listOf(0x3Du), "DEC A", "A <- A - 1"),
    `DEC C`(OpCode.DEC, listOf("C"), listOf(), listOf(0x0Du), "DEC C", "C <- C - 1"),
    `DEC D`(OpCode.DEC, listOf("D"), listOf(), listOf(0x15u), "DEC D", "D <- D - 1"),
    `DEC E`(OpCode.DEC, listOf("E"), listOf(), listOf(0x1Du), "DEC E", "E <- E - 1"),
    `DEC H`(OpCode.DEC, listOf("H"), listOf(), listOf(0x25u), "DEC H", "H <- H - 1"),
    `DEC L`(OpCode.DEC, listOf("L"), listOf(), listOf(0x2Du), "DEC L", "L <- L - 1"),
    `DEC (HL)`(OpCode.DEC, listOf("(HL)"), listOf(), listOf(0x35u), "DEC (HL)", "(HL) <- (HL) - 1"),
    `DEC IXh`(OpCode.DEC, listOf("IXh"), listOf(), listOf(0xDDu, 0x25u), "DEC IXh", "IXh <- IXh - 1"),
    `DEC IXl`(OpCode.DEC, listOf("IXl"), listOf(), listOf(0xDDu, 0x2Du), "DEC IXl", "IXl <- IXl - 1"),

    //    `DEC (IX+index)`(
//        OpCode.DEC,
//        listOf("(IX+index)"),
//        listOf(ArgDef("index", 2, 1)),
//        listOf(0xDDu, 0x35u, 0u),
//        "DEC (IX+_)",
//        "(IX+index) <- (IX+index) - 1"
//    ),
//    `DEC (IY+index)`(
//        OpCode.DEC,
//        listOf("(IY+index)"),
//        listOf(ArgDef("index", 2, 1)),
//        listOf(0xFDu, 0x35u, 0u),
//        "DEC (IY+_)",
//        "(IY+index) <- (IY+index) - 1"
//    ),
    `INC BC`(OpCode.INC, listOf("BC"), listOf(), listOf(0x03u), "INC BC", "BC <- BC + 1"),
    `INC DE`(OpCode.INC, listOf("DE"), listOf(), listOf(0x13u), "INC DE", "DE <- DE + 1"),
    `INC HL`(OpCode.INC, listOf("HL"), listOf(), listOf(0x23u), "INC HL", "HL <- HL + 1"),
    `INC SP`(OpCode.INC, listOf("SP"), listOf(), listOf(0x33u), "INC SP", "SP <- SP + 1"),
    `INC IX`(OpCode.INC, listOf("IX"), listOf(), listOf(0xDDu, 0x23u), "INC IX", "IX <- IX + 1"),
    `INC IY`(OpCode.INC, listOf("IY"), listOf(), listOf(0xFDu, 0x23u), "INC IY", "IY <- IY + 1"),
    `DEC BC`(OpCode.DEC, listOf("BC"), listOf(), listOf(0x0Bu), "DEC BC", "BC <- BC - 1"),
    `DEC DE`(OpCode.DEC, listOf("DE"), listOf(), listOf(0x1Bu), "DEC DE", "DE <- DE - 1"),
    `DEC HL`(OpCode.DEC, listOf("HL"), listOf(), listOf(0x2Bu), "DEC HL", "HL <- HL - 1"),
    `DEC SP`(OpCode.DEC, listOf("SP"), listOf(), listOf(0x3Bu), "DEC SP", "SP <- SP - 1"),
    `DEC IX`(OpCode.DEC, listOf("IX"), listOf(), listOf(0xDDu, 0x2Bu), "DEC IX", "IX <- IX - 1"),
    `DEC IY`(OpCode.DEC, listOf("IY"), listOf(), listOf(0xFDu, 0x2Bu), "DEC IY", "IY <- IY - 1"),
    DAA(OpCode.DAA, listOf(), listOf(), listOf(0x27u), "DAA", "---"),
    CPL(OpCode.CPL, listOf(), listOf(), listOf(0x2Fu), "CPL", "A <- NOT A"),
    SCF(OpCode.SCF, listOf(), listOf(), listOf(0x37u), "SCF", "CF (Carry Flag) <- 1"),
    CCF(OpCode.CCF, listOf(), listOf(), listOf(0x3Fu), "CCF", "CF (Carry Flag) <- NOT CF"),
    NEG(OpCode.NEG, listOf(), listOf(), listOf(0xEDu, 0x44u), "NEG", "A <- 0-A"),
    RLCA(OpCode.RLCA, listOf(), listOf(), listOf(0x07u), "RLCA", "---"),
    RRCA(OpCode.RRCA, listOf(), listOf(), listOf(0x0Fu), "RRCA", "---"),
    RLA(OpCode.RLA, listOf(), listOf(), listOf(0x17u), "RLA", "---"),
    RRA(OpCode.RRA, listOf(), listOf(), listOf(0x1Fu), "RRA", "---"),
    RLD(OpCode.RLD, listOf(), listOf(), listOf(0xEDu, 0x6Fu), "RLD", "---"),
    RRD(OpCode.RRD, listOf(), listOf(), listOf(0xEDu, 0x67u), "RRD", "---"),
    `RLC A`(OpCode.RLC, listOf("A"), listOf(), listOf(0xCBu, 0x07u), "RLC A", "---"),
    `RLC B`(OpCode.RLC, listOf("B"), listOf(), listOf(0xCBu, 0x00u), "RLC B", "---"),
    `RLC C`(OpCode.RLC, listOf("C"), listOf(), listOf(0xCBu, 0x01u), "RLC C", "---"),
    `RLC D`(OpCode.RLC, listOf("D"), listOf(), listOf(0xCBu, 0x02u), "RLC D", "---"),
    `RLC E`(OpCode.RLC, listOf("E"), listOf(), listOf(0xCBu, 0x03u), "RLC E", "---"),
    `RLC H`(OpCode.RLC, listOf("H"), listOf(), listOf(0xCBu, 0x04u), "RLC H", "---"),
    `RLC L`(OpCode.RLC, listOf("L"), listOf(), listOf(0xCBu, 0x05u), "RLC L", "---"),
    `RLC (HL)`(OpCode.RLC, listOf("(HL)"), listOf(), listOf(0xCBu, 0x06u), "RLC (HL)", "---"),
    `RLC (IX+index)`(
        OpCode.RLC,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x06u),
        "RLC (IX+_)",
        "---"
    ),
    `RLC (IY+index)`(
        OpCode.RLC,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x06u),
        "RLC (IY+_)",
        "---"
    ),
    `RL A`(OpCode.RL, listOf("A"), listOf(), listOf(0xCBu, 0x17u), "RL A", "---"),
    `RL B`(OpCode.RL, listOf("B"), listOf(), listOf(0xCBu, 0x10u), "RL B", "---"),
    `RL C`(OpCode.RL, listOf("C"), listOf(), listOf(0xCBu, 0x11u), "RL C", "---"),
    `RL D`(OpCode.RL, listOf("D"), listOf(), listOf(0xCBu, 0x12u), "RL D", "---"),
    `RL E`(OpCode.RL, listOf("E"), listOf(), listOf(0xCBu, 0x13u), "RL E", "---"),
    `RL H`(OpCode.RL, listOf("H"), listOf(), listOf(0xCBu, 0x14u), "RL H", "---"),
    `RL L`(OpCode.RL, listOf("L"), listOf(), listOf(0xCBu, 0x15u), "RL L", "---"),
    `RL (HL)`(OpCode.RL, listOf("(HL)"), listOf(), listOf(0xCBu, 0x16u), "RL (HL)", "---"),
    `RL (IX+index)`(
        OpCode.RL,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x16u),
        "RL (IX+_)",
        "---"
    ),
    `RL (IY+index)`(
        OpCode.RL,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x16u),
        "RL (IY+_)",
        "---"
    ),
    `RR A`(OpCode.RR, listOf("A"), listOf(), listOf(0xCBu, 0x1Fu), "RR A", ""),
    `RR B`(OpCode.RR, listOf("B"), listOf(), listOf(0xCBu, 0x18u), "RR B", ""),
    `RR C`(OpCode.RR, listOf("C"), listOf(), listOf(0xCBu, 0x19u), "RR C", ""),
    `RR D`(OpCode.RR, listOf("D"), listOf(), listOf(0xCBu, 0x1Au), "RR D", ""),
    `RR E`(OpCode.RR, listOf("E"), listOf(), listOf(0xCBu, 0x1Bu), "RR E", ""),
    `RR H`(OpCode.RR, listOf("H"), listOf(), listOf(0xCBu, 0x1Cu), "RR H", ""),
    `RR L`(OpCode.RR, listOf("L"), listOf(), listOf(0xCBu, 0x1Du), "RR L", ""),
    `RR (HL)`(OpCode.RR, listOf("(HL)"), listOf(), listOf(0xCBu, 0x1Eu), "RR (HL)", ""),
    `RRC A`(OpCode.RRC, listOf("A"), listOf(), listOf(0xCBu, 0x0Fu), "RRC A", "---"),
    `RRC B`(OpCode.RRC, listOf("B"), listOf(), listOf(0xCBu, 0x08u), "RRC B", "---"),
    `RRC C`(OpCode.RRC, listOf("C"), listOf(), listOf(0xCBu, 0x09u), "RRC C", "---"),
    `RRC D`(OpCode.RRC, listOf("D"), listOf(), listOf(0xCBu, 0x0Au), "RRC D", "---"),
    `RRC E`(OpCode.RRC, listOf("E"), listOf(), listOf(0xCBu, 0x0Bu), "RRC E", "---"),
    `RRC H`(OpCode.RRC, listOf("H"), listOf(), listOf(0xCBu, 0x0Cu), "RRC H", "---"),
    `RRC L`(OpCode.RRC, listOf("L"), listOf(), listOf(0xCBu, 0x0Du), "RRC L", "---"),
    `RRC (HL)`(OpCode.RRC, listOf("(HL)"), listOf(), listOf(0xCBu, 0x0Eu), "RRC (HL)", "---"),
    `RRC (IX+index)`(
        OpCode.RRC,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x0Eu),
        "RRC (IX+_)",
        "---"
    ),
    `RRC (IY+index)`(
        OpCode.RRC,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x0Eu),
        "RRC (IY+_)",
        "---"
    ),
    `AND A`(OpCode.AND, listOf("A"), listOf(), listOf(0xA7u), "AND A", "A <- A AND A "),
    `AND B`(OpCode.AND, listOf("B"), listOf(), listOf(0xA0u), "AND B", "A <- A AND B "),
    `AND C`(OpCode.AND, listOf("C"), listOf(), listOf(0xA1u), "AND C", "A <- A AND C "),
    `AND D`(OpCode.AND, listOf("D"), listOf(), listOf(0xA2u), "AND D", "A <- A AND D "),
    `AND E`(OpCode.AND, listOf("E"), listOf(), listOf(0xA3u), "AND E", "A <- A AND E "),
    `AND H`(OpCode.AND, listOf("H"), listOf(), listOf(0xA4u), "AND H", "A <- A AND H "),
    `AND L`(OpCode.AND, listOf("L"), listOf(), listOf(0xA5u), "AND L", "A <- A AND L "),
    `AND (HL)`(OpCode.AND, listOf("(HL)"), listOf(), listOf(0xA6u), "AND (HL)", "A <- A AND (HL) "),
    `AND (IX+index)`(
        OpCode.AND,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xA6u, 0u),
        "AND (IX+_)",
        "A <- A AND (IX+index) "
    ),
    `AND (IY+index)`(
        OpCode.AND,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xA6u, 0u),
        "AND (IY+_)",
        "A <- A AND (IY+index) "
    ),
    `AND byte`(
        OpCode.AND,
        listOf("byte"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xE6u, 0u),
        "AND _",
        "A <- A AND byte "
    ),
    `XOR A`(OpCode.XOR, listOf("A"), listOf(), listOf(0xAFu), "XOR A", "A <- A XOR A "),
    `XOR B`(OpCode.XOR, listOf("B"), listOf(), listOf(0xA8u), "XOR B", "A <- A XOR B "),
    `XOR C`(OpCode.XOR, listOf("C"), listOf(), listOf(0xA9u), "XOR C", "A <- A XOR C "),
    `XOR D`(OpCode.XOR, listOf("D"), listOf(), listOf(0xAAu), "XOR D", "A <- A XOR D "),
    `XOR E`(OpCode.XOR, listOf("E"), listOf(), listOf(0xABu), "XOR E", "A <- A XOR E "),
    `XOR H`(OpCode.XOR, listOf("H"), listOf(), listOf(0xACu), "XOR H", "A <- A XOR H "),
    `XOR L`(OpCode.XOR, listOf("L"), listOf(), listOf(0xADu), "XOR L", "A <- A XOR L "),
    `XOR (HL)`(OpCode.XOR, listOf("(HL)"), listOf(), listOf(0xAEu), "XOR (HL)", "A <- A XOR (HL) "),
    `XOR (IX+index)`(
        OpCode.XOR,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xAEu, 0u),
        "XOR (IX+_)",
        "A <- A XOR (IX+index)"
    ),
    `XOR (IY+index)`(
        OpCode.XOR,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xAEu, 0u),
        "XOR (IY+_)",
        "A <- A XOR (IY+index)"
    ),
    `XOR byte`(OpCode.XOR, listOf("byte"), listOf(ArgDef("byte", 1, 1)), listOf(0xEEu, 0u), "XOR _", "A <- A XOR byte"),
    `OR A`(OpCode.OR, listOf("A"), listOf(), listOf(0xB7u), "OR A", "A <- A OR A"),
    `OR B`(OpCode.OR, listOf("B"), listOf(), listOf(0xB0u), "OR B", "A <- A OR B"),
    `OR C`(OpCode.OR, listOf("C"), listOf(), listOf(0xB1u), "OR C", "A <- A OR C"),
    `OR D`(OpCode.OR, listOf("D"), listOf(), listOf(0xB2u), "OR D", "A <- A OR D"),
    `OR E`(OpCode.OR, listOf("E"), listOf(), listOf(0xB3u), "OR E", "A <- A OR E"),
    `OR H`(OpCode.OR, listOf("H"), listOf(), listOf(0xB4u), "OR H", "A <- A OR H"),
    `OR L`(OpCode.OR, listOf("L"), listOf(), listOf(0xB5u), "OR L", "A <- A OR L"),
    `OR (HL)`(OpCode.OR, listOf("(HL)"), listOf(), listOf(0xB6u), "OR (HL)", "A <- A OR (HL)"),
    `OR (IX+index)`(
        OpCode.OR,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xB6u, 0u),
        "OR (IX+_)",
        "A <- A OR (IX+index)"
    ),
    `OR (IY+index)`(
        OpCode.OR,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xB6u, 0u),
        "OR (IY+_)",
        "A <- A OR (IY+index)"
    ),
    `OR byte`(OpCode.OR, listOf("byte"), listOf(ArgDef("byte", 1, 1)), listOf(0xF6u, 0u), "OR _", "A <- A OR byte"),
    `CP A`(OpCode.CP, listOf("A"), listOf(), listOf(0xBFu), "CP A", "A - A"),
    `CP B`(OpCode.CP, listOf("B"), listOf(), listOf(0xB8u), "CP B", "A - B"),
    `CP C`(OpCode.CP, listOf("C"), listOf(), listOf(0xB9u), "CP C", "A - C"),
    `CP D`(OpCode.CP, listOf("D"), listOf(), listOf(0xBAu), "CP D", "A - D"),
    `CP E`(OpCode.CP, listOf("E"), listOf(), listOf(0xBBu), "CP E", "A - E"),
    `CP H`(OpCode.CP, listOf("H"), listOf(), listOf(0xBCu), "CP H", "A - H"),
    `CP L`(OpCode.CP, listOf("L"), listOf(), listOf(0xBDu), "CP L", "A - L"),
    `CP (HL)`(OpCode.CP, listOf("(HL)"), listOf(), listOf(0xBEu), "CP (HL)", "A - (HL)"),
    `CP (IX+index)`(
        OpCode.CP,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xBEu, 0u),
        "CP (IX+_)",
        "A - (IX+index)"
    ),
    `CP (IY+index)`(
        OpCode.CP,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xBEu, 0u),
        "CP (IY+_)",
        "A - (IY+index)"
    ),
    `CP byte`(OpCode.CP, listOf("byte"), listOf(ArgDef("byte", 1, 1)), listOf(0xFEu, 0u), "CP _", "A - byte"),
    CPI(OpCode.CPI, listOf(), listOf(), listOf(0xEDu, 0xA1u), "CPI", "A - (HL);HL <- HL+1;BC <- BC-1"),
    CPIR(OpCode.CPIR, listOf(), listOf(), listOf(0xEDu, 0xB1u), "CPIR", "A - (HL);HL <- HL+1;BC <- BC-1"),
    CPD(OpCode.CPD, listOf(), listOf(), listOf(0xEDu, 0xA9u), "CPD", "A - (HL);HL <- HL-1;BC <- BC-1"),
    CPDR(OpCode.CPDR, listOf(), listOf(), listOf(0xEDu, 0xB9u), "CPDR", "A - (HL);HL <- HL-1;BC <- BC-1"),
    `JP address`(
        OpCode.JP,
        listOf("address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xC3u, 0u, 0u),
        "JP _",
        "PC <- address"
    ),
    `JP NZ,address`(
        OpCode.JP,
        listOf("NZ", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xC2u, 0u, 0u),
        "JP NZ,_",
        "If NZ, PC <- address"
    ),
    `JP Z,address`(
        OpCode.JP,
        listOf("Z", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xCAu, 0u, 0u),
        "JP Z,_",
        "If Z, PC <- address"
    ),
    `JP NC,address`(
        OpCode.JP,
        listOf("NC", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xD2u, 0u, 0u),
        "JP NC,_",
        "If NC, PC <- address"
    ),
    `JP C,address`(
        OpCode.JP,
        listOf("C", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xDAu, 0u, 0u),
        "JP C,_",
        "If C, PC <- address"
    ),
    `JP PO,address`(
        OpCode.JP,
        listOf("PO", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xE2u, 0u, 0u),
        "JP PO,_",
        "If PO, PC <- address"
    ),
    `JP PE,address`(
        OpCode.JP,
        listOf("PE", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xEAu, 0u, 0u),
        "JP PE,_",
        "If PE, PC <- address"
    ),
    `JP P,address`(
        OpCode.JP,
        listOf("P", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xF2u, 0u, 0u),
        "JP P,_",
        "If P, PC <- address"
    ),
    `JP M,address`(
        OpCode.JP,
        listOf("M", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xFAu, 0u, 0u),
        "JP M,_",
        "If M, PC <- address"
    ),
    `JP (HL)`(OpCode.JP, listOf("(HL)"), listOf(), listOf(0xE9u), "JP (HL)", "PC <- HL"),
    `JP (IX)`(OpCode.JP, listOf("(IX)"), listOf(), listOf(0xDDu, 0xE9u), "JP (IX)", "PC <- IX"),
    `JP (IY)`(OpCode.JP, listOf("(IY)"), listOf(), listOf(0xFDu, 0xE9u), "JP (IY)", "PC <- IY"),
    `JR index`(
        OpCode.JR,
        listOf("index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x18u, 0u),
        "JR _",
        "PC <- PC + index"
    ),
    `JR NZ,index`(
        OpCode.JR,
        listOf("NZ", "index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x20u, 0u),
        "JR NZ,_",
        "If NZ, PC <- PC + index"
    ),
    `JR Z,index`(
        OpCode.JR,
        listOf("Z", "index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x28u, 0u),
        "JR Z,_",
        "If Z, PC <- PC + index"
    ),
    `JR NC,index`(
        OpCode.JR,
        listOf("NC", "index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x30u, 0u),
        "JR NC,_",
        "If NC, PC <- PC + index"
    ),
    `JR C,index`(
        OpCode.JR,
        listOf("C", "index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x38u, 0u),
        "JR C,_",
        "If C, PC <- PC + index"
    ),
    `DJNZ index`(
        OpCode.DJNZ,
        listOf("index"),
        listOf(ArgDef("index", 1, 1)),
        listOf(0x10u, 0u),
        "DJNZ _",
        "B <- B - 1; while B > 0, PC <- PC + index"
    ),
    `CALL address`(
        OpCode.CALL,
        listOf("address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xCDu, 0u, 0u),
        "CALL _",
        "(SP-1) <- PCh;(SP-2) <- PCl; SP <- SP - 2;PC <- address"
    ),
    `CALL NZ,address`(
        OpCode.CALL,
        listOf("NZ", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xC4u, 0u, 0u),
        "CALL NZ,_",
        "If NZ, CALL address"
    ),
    `CALL Z,address`(
        OpCode.CALL,
        listOf("Z", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xCCu, 0u, 0u),
        "CALL Z,_",
        "If Z, CALL address"
    ),
    `CALL NC,address`(
        OpCode.CALL,
        listOf("NC", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xD4u, 0u, 0u),
        "CALL NC,_",
        "If NC, CALL address"
    ),
    `CALL C,address`(
        OpCode.CALL,
        listOf("C", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xDCu, 0u, 0u),
        "CALL C,_",
        "If C, CALL address"
    ),
    `CALL PO,address`(
        OpCode.CALL,
        listOf("PO", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xE4u, 0u, 0u),
        "CALL PO,_",
        "If PO, CALL address"
    ),
    `CALL PE,address`(
        OpCode.CALL,
        listOf("PE", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xECu, 0u, 0u),
        "CALL PE,_",
        "If PE, CALL address"
    ),
    `CALL P,address`(
        OpCode.CALL,
        listOf("P", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xF4u, 0u, 0u),
        "CALL P,_",
        "If P, CALL address"
    ),
    `CALL M,address`(
        OpCode.CALL,
        listOf("M", "address"),
        listOf(ArgDef("address", 1, 2)),
        listOf(0xFCu, 0u, 0u),
        "CALL M,_",
        "If M, CALL address"
    ),
    RET(OpCode.RET, listOf(), listOf(), listOf(0xC9u), "RET", "PCl <- (SP);PCh <- (SP+1); SP <- (SP+2)"),
    `RET NZ`(OpCode.RET, listOf("NZ"), listOf(), listOf(0xC0u), "RET NZ", "If NZ, RET"),
    `RET Z`(OpCode.RET, listOf("Z"), listOf(), listOf(0xC8u), "RET Z", "If Z, RET"),
    `RET NC`(OpCode.RET, listOf("NC"), listOf(), listOf(0xD0u), "RET NC", "If NC, RET"),
    `RET C`(OpCode.RET, listOf("C"), listOf(), listOf(0xD8u), "RET C", "If C, RET"),
    `RET PO`(OpCode.RET, listOf("PO"), listOf(), listOf(0xE0u), "RET PO", "If PO, RET"),
    `RET PE`(OpCode.RET, listOf("PE"), listOf(), listOf(0xE8u), "RET PE", "If PE, RET"),
    `RET P`(OpCode.RET, listOf("P"), listOf(), listOf(0xF0u), "RET P", "If P, RET"),
    `RET M`(OpCode.RET, listOf("M"), listOf(), listOf(0xF8u), "RET M", "If M, RET"),
    RETI(OpCode.RETI, listOf(), listOf(), listOf(0xEDu, 0x4Du), "RETI", "Return from Interrupt"),
    RETN(OpCode.RETN, listOf(), listOf(), listOf(0xEDu, 0x45u), "RETN", "IFF1 <- IFF2;RETI"),
    `RST 0`(OpCode.RST, listOf("0"), listOf(), listOf(0xC7u), "RST 0", "CALL 0"),
    `RST 8`(OpCode.RST, listOf("8"), listOf(), listOf(0xCFu), "RST 8", "CALL 8"),
    `RST 10H`(OpCode.RST, listOf("10H"), listOf(), listOf(0xD7u), "RST 10H", "CALL 10H"),
    `RST 18H`(OpCode.RST, listOf("18H"), listOf(), listOf(0xDFu), "RST 18H", "CALL 18H"),
    `RST 20H`(OpCode.RST, listOf("20H"), listOf(), listOf(0xE7u), "RST 20H", "CALL 20H"),
    `RST 28H`(OpCode.RST, listOf("28H"), listOf(), listOf(0xEFu), "RST 28H", "CALL 28H"),
    `RST 30H`(OpCode.RST, listOf("30H"), listOf(), listOf(0xF7u), "RST 30H", "CALL 30H"),
    `RST 38H`(OpCode.RST, listOf("38H"), listOf(), listOf(0xFFu), "RST 38H", "CALL 38H"),
    `PUSH BC`(OpCode.PUSH, listOf("BC"), listOf(), listOf(0xC5u), "PUSH BC", "(SP-2) <- C; (SP-1) <- B; SP <- SP - 2"),
    `PUSH DE`(OpCode.PUSH, listOf("DE"), listOf(), listOf(0xD5u), "PUSH DE", "(SP-2) <- E; (SP-1) <- D; SP <- SP - 2"),
    `PUSH HL`(OpCode.PUSH, listOf("HL"), listOf(), listOf(0xE5u), "PUSH HL", "(SP-2) <- L; (SP-1) <- H; SP <- SP - 2"),
    `PUSH AF`(
        OpCode.PUSH,
        listOf("AF"),
        listOf(),
        listOf(0xF5u),
        "PUSH AF",
        "(SP-2) <- Flags; (SP-1) <- A; SP <- SP - 2"
    ),
    `PUSH IX`(
        OpCode.PUSH,
        listOf("IX"),
        listOf(),
        listOf(0xDDu, 0xE5u),
        "PUSH IX",
        "(SP-2) <- IXl; (SP-1) <- IXh; SP <- SP - 2"
    ),
    `PUSH IY`(
        OpCode.PUSH,
        listOf("IY"),
        listOf(),
        listOf(0xFDu, 0xE5u),
        "PUSH IY",
        "(SP-2) <- IYl; (SP-1) <- IYh; SP <- SP - 2"
    ),
    `POP BC`(OpCode.POP, listOf("BC"), listOf(), listOf(0xC1u), "POP BC", "B <- (SP+1); C <- (SP); SP <- SP + 2"),
    `POP DE`(OpCode.POP, listOf("DE"), listOf(), listOf(0xD1u), "POP DE", "D <- (SP+1); E <- (SP); SP <- SP + 2"),
    `POP HL`(OpCode.POP, listOf("HL"), listOf(), listOf(0xE1u), "POP HL", "H <- (SP+1); L <- (SP); SP <- SP + 2"),
    `POP AF`(OpCode.POP, listOf("AF"), listOf(), listOf(0xF1u), "POP AF", "A <- (SP+1); Flags <- (SP); SP <- SP + 2"),
    `POP IX`(
        OpCode.POP,
        listOf("IX"),
        listOf(),
        listOf(0xDDu, 0xE1u),
        "POP IX",
        "IXh <- (SP+1); IXl <- (SP); SP <- (SP+2)"
    ),
    `POP IY`(
        OpCode.POP,
        listOf("IY"),
        listOf(),
        listOf(0xFDu, 0xE1u),
        "POP IY",
        "IYh <- (SP+1); IYl <- (SP); SP <= (SP+2)"
    ),
    `IN A,(byte)`(
        OpCode.IN,
        listOf("A", "(byte)"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xDBu, 0u),
        "IN A,(_)",
        "A <- [byte]"
    ),
    `IN A,(C)`(OpCode.IN, listOf("A", "(C)"), listOf(), listOf(0xEDu, 0x78u), "IN A,(C)", "A <- [C]"),
    `IN B,(C)`(OpCode.IN, listOf("B", "(C)"), listOf(), listOf(0xEDu, 0x40u), "IN B,(C)", "B <- [C]"),
    `IN C,(C)`(OpCode.IN, listOf("C", "(C)"), listOf(), listOf(0xEDu, 0x48u), "IN C,(C)", "C <- [C]"),
    `IN D,(C)`(OpCode.IN, listOf("D", "(C)"), listOf(), listOf(0xEDu, 0x50u), "IN D,(C)", "D <- [C]"),
    `IN E,(C)`(OpCode.IN, listOf("E", "(C)"), listOf(), listOf(0xEDu, 0x58u), "IN E,(C)", "E <- [C]"),
    `IN H,(C)`(OpCode.IN, listOf("H", "(C)"), listOf(), listOf(0xEDu, 0x60u), "IN H,(C)", "H <- [C]"),
    `IN L,(C)`(OpCode.IN, listOf("L", "(C)"), listOf(), listOf(0xEDu, 0x68u), "IN L,(C)", "L <- [C]"),
    INI(OpCode.INI, listOf(), listOf(), listOf(0xEDu, 0xA2u), "INI", "(HL) <- [C];B <- B-1;HL <- HL+1"),
    INIR(
        OpCode.INIR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xB2u),
        "INIR",
        "(HL) <- [C];B <- B-1;HL <- HL+1; Repeat while B>0"
    ),
    IND(OpCode.IND, listOf(), listOf(), listOf(0xEDu, 0xAAu), "IND", "(HL) <- [C];B <- B-1;HL <- HL-1"),
    INDR(
        OpCode.INDR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xBAu),
        "INDR",
        "(HL) <- [C];B <- B-1;HL <- HL-1; Repeat while B>0"
    ),
    `OUT (byte),A`(
        OpCode.OUT,
        listOf("(byte)", "A"),
        listOf(ArgDef("byte", 1, 1)),
        listOf(0xD3u, 0u),
        "OUT (_),A",
        "[byte] <- A"
    ),
    `OUT (C),A`(OpCode.OUT, listOf("(C)", "A"), listOf(), listOf(0xEDu, 0x79u), "OUT (C),A", "[C] <- A"),
    `OUT (C),B`(OpCode.OUT, listOf("(C)", "B"), listOf(), listOf(0xEDu, 0x41u), "OUT (C),B", "[C] <- B"),
    `OUT (C),C`(OpCode.OUT, listOf("(C)", "C"), listOf(), listOf(0xEDu, 0x49u), "OUT (C),C", "[C] <- C"),
    `OUT (C),D`(OpCode.OUT, listOf("(C)", "D"), listOf(), listOf(0xEDu, 0x51u), "OUT (C),D", "[C] <- D"),
    `OUT (C),E`(OpCode.OUT, listOf("(C)", "E"), listOf(), listOf(0xEDu, 0x59u), "OUT (C),E", "[C] <- E"),
    `OUT (C),H`(OpCode.OUT, listOf("(C)", "H"), listOf(), listOf(0xEDu, 0x61u), "OUT (C),H", "[C] <- H"),
    `OUT (C),L`(OpCode.OUT, listOf("(C)", "L"), listOf(), listOf(0xEDu, 0x69u), "OUT (C),L", "[C] <- L"),
    OUTI(OpCode.OUTI, listOf(), listOf(), listOf(0xEDu, 0xA3u), "OUTI", "[C] <- (HL);B <- B-1;HL <- HL+1"),
    OTIR(
        OpCode.OTIR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xB3u),
        "OTIR",
        "[C] <- (HL);B <- B-1;HL <- HL+1; Repeat while B>0"
    ),
    OUTD(OpCode.OUTD, listOf(), listOf(), listOf(0xEDu, 0xABu), "OUTD", "[C] <- (HL);B <- B-1;HL <- HL-1"),
    OTDR(
        OpCode.OTDR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xBBu),
        "OTDR",
        "[C] <- (HL);B <- B-1;HL <- HL-1; Repeat while B>0"
    ),
    LDI(
        OpCode.LDI,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xA0u),
        "LDI",
        "(DE) <- (HL);HL <- HL+1; DE <- DE+1; BC <- BC-1"
    ),
    LDIR(
        OpCode.LDIR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xB0u),
        "LDIR",
        "(DE) <- (HL);HL <- HL+1; DE <- DE+1; BC <- BC-1; repeat while BC<>-1"
    ),
    LDD(
        OpCode.LDD,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xA8u),
        "LDD",
        "(DE) <- (HL);HL <- HL-1; DE <- DE-1; BC <- BC-1"
    ),
    LDDR(
        OpCode.LDDR,
        listOf(),
        listOf(),
        listOf(0xEDu, 0xB8u),
        "LDDR",
        "(DE) <- (HL);HL <- HL-1; DE <- DE-1; BC <- BC-1; repeat while BC<>-1"
    ),
    `BIT 0,A`(OpCode.BIT, listOf("0", "A"), listOf(), listOf(0xCBu, 0x47u), "BIT 0,A", "Z flag <- NOT Bit 0"),
    `BIT 0,B`(OpCode.BIT, listOf("0", "B"), listOf(), listOf(0xCBu, 0x40u), "BIT 0,B", "Z flag <- NOT Bit 0"),
    `BIT 0,C`(OpCode.BIT, listOf("0", "C"), listOf(), listOf(0xCBu, 0x41u), "BIT 0,C", "Z flag <- NOT Bit 0"),
    `BIT 0,D`(OpCode.BIT, listOf("0", "D"), listOf(), listOf(0xCBu, 0x42u), "BIT 0,D", "Z flag <- NOT Bit 0"),
    `BIT 0,E`(OpCode.BIT, listOf("0", "E"), listOf(), listOf(0xCBu, 0x43u), "BIT 0,E", "Z flag <- NOT Bit 0"),
    `BIT 0,H`(OpCode.BIT, listOf("0", "H"), listOf(), listOf(0xCBu, 0x44u), "BIT 0,H", "Z flag <- NOT Bit 0"),
    `BIT 0,L`(OpCode.BIT, listOf("0", "L"), listOf(), listOf(0xCBu, 0x45u), "BIT 0,L", "Z flag <- NOT Bit 0"),
    `BIT 0,(HL)`(OpCode.BIT, listOf("0", "(HL)"), listOf(), listOf(0xCBu, 0x46u), "BIT 0,(HL)", "Z flag <- NOT Bit 0"),
    `BIT 0,(IX+index)`(
        OpCode.BIT,
        listOf("0", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x46u),
        "BIT 0,(IX+_)",
        "Z flag <- NOT Bit 0"
    ),
    `BIT 0,(IY+index)`(
        OpCode.BIT,
        listOf("0", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x46u),
        "BIT 0,(IY+_)",
        "Z flag <- NOT Bit 0"
    ),
    `BIT 1,A`(OpCode.BIT, listOf("1", "A"), listOf(), listOf(0xCBu, 0x4Fu), "BIT 1,A", "Z flag <- NOT Bit 1"),
    `BIT 1,B`(OpCode.BIT, listOf("1", "B"), listOf(), listOf(0xCBu, 0x48u), "BIT 1,B", "Z flag <- NOT Bit 1"),
    `BIT 1,C`(OpCode.BIT, listOf("1", "C"), listOf(), listOf(0xCBu, 0x49u), "BIT 1,C", "Z flag <- NOT Bit 1"),
    `BIT 1,D`(OpCode.BIT, listOf("1", "D"), listOf(), listOf(0xCBu, 0x4Au), "BIT 1,D", "Z flag <- NOT Bit 1"),
    `BIT 1,E`(OpCode.BIT, listOf("1", "E"), listOf(), listOf(0xCBu, 0x4Bu), "BIT 1,E", "Z flag <- NOT Bit 1"),
    `BIT 1,H`(OpCode.BIT, listOf("1", "H"), listOf(), listOf(0xCBu, 0x4Cu), "BIT 1,H", "Z flag <- NOT Bit 1"),
    `BIT 1,L`(OpCode.BIT, listOf("1", "L"), listOf(), listOf(0xCBu, 0x4Du), "BIT 1,L", "Z flag <- NOT Bit 1"),
    `BIT 1,(HL)`(OpCode.BIT, listOf("1", "(HL)"), listOf(), listOf(0xCBu, 0x4Eu), "BIT 1,(HL)", "Z flag <- NOT Bit 1"),
    `BIT 1,(IX+index)`(
        OpCode.BIT,
        listOf("1", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x4Eu),
        "BIT 1,(IX+_)",
        "Z flag <- NOT Bit 1"
    ),
    `BIT 1,(IY+index)`(
        OpCode.BIT,
        listOf("1", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x4Eu),
        "BIT 1,(IY+_)",
        "Z flag <- NOT Bit 1"
    ),
    `BIT 2,A`(OpCode.BIT, listOf("2", "A"), listOf(), listOf(0xCBu, 0x57u), "BIT 2,A", "Z flag <- NOT Bit 2"),
    `BIT 2,B`(OpCode.BIT, listOf("2", "B"), listOf(), listOf(0xCBu, 0x50u), "BIT 2,B", "Z flag <- NOT Bit 2"),
    `BIT 2,C`(OpCode.BIT, listOf("2", "C"), listOf(), listOf(0xCBu, 0x51u), "BIT 2,C", "Z flag <- NOT Bit 2"),
    `BIT 2,D`(OpCode.BIT, listOf("2", "D"), listOf(), listOf(0xCBu, 0x52u), "BIT 2,D", "Z flag <- NOT Bit 2"),
    `BIT 2,E`(OpCode.BIT, listOf("2", "E"), listOf(), listOf(0xCBu, 0x53u), "BIT 2,E", "Z flag <- NOT Bit 2"),
    `BIT 2,H`(OpCode.BIT, listOf("2", "H"), listOf(), listOf(0xCBu, 0x54u), "BIT 2,H", "Z flag <- NOT Bit 2"),
    `BIT 2,L`(OpCode.BIT, listOf("2", "L"), listOf(), listOf(0xCBu, 0x55u), "BIT 2,L", "Z flag <- NOT Bit 2"),
    `BIT 2,(HL)`(OpCode.BIT, listOf("2", "(HL)"), listOf(), listOf(0xCBu, 0x56u), "BIT 2,(HL)", "Z flag <- NOT Bit 2"),
    `BIT 2,(IX+index)`(
        OpCode.BIT,
        listOf("2", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x56u),
        "BIT 2,(IX+_)",
        "Z flag <- NOT Bit 2"
    ),
    `BIT 2,(IY+index)`(
        OpCode.BIT,
        listOf("2", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x56u),
        "BIT 2,(IY+_)",
        "Z flag <- NOT Bit 2"
    ),
    `BIT 3,A`(OpCode.BIT, listOf("3", "A"), listOf(), listOf(0xCBu, 0x5Fu), "BIT 3,A", "Z flag <- NOT Bit 3"),
    `BIT 3,B`(OpCode.BIT, listOf("3", "B"), listOf(), listOf(0xCBu, 0x58u), "BIT 3,B", "Z flag <- NOT Bit 3"),
    `BIT 3,C`(OpCode.BIT, listOf("3", "C"), listOf(), listOf(0xCBu, 0x59u), "BIT 3,C", "Z flag <- NOT Bit 3"),
    `BIT 3,D`(OpCode.BIT, listOf("3", "D"), listOf(), listOf(0xCBu, 0x5Au), "BIT 3,D", "Z flag <- NOT Bit 3"),
    `BIT 3,E`(OpCode.BIT, listOf("3", "E"), listOf(), listOf(0xCBu, 0x5Bu), "BIT 3,E", "Z flag <- NOT Bit 3"),
    `BIT 3,H`(OpCode.BIT, listOf("3", "H"), listOf(), listOf(0xCBu, 0x5Cu), "BIT 3,H", "Z flag <- NOT Bit 3"),
    `BIT 3,L`(OpCode.BIT, listOf("3", "L"), listOf(), listOf(0xCBu, 0x5Du), "BIT 3,L", "Z flag <- NOT Bit 3"),
    `BIT 3,(HL)`(OpCode.BIT, listOf("3", "(HL)"), listOf(), listOf(0xCBu, 0x5Eu), "BIT 3,(HL)", "Z flag <- NOT Bit 3"),
    `BIT 3,(IX+index)`(
        OpCode.BIT,
        listOf("3", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x5Eu),
        "BIT 3,(IX+_)",
        "Z flag <- NOT Bit 3"
    ),
    `BIT 3,(IY+index)`(
        OpCode.BIT,
        listOf("3", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x5Eu),
        "BIT 3,(IY+_)",
        "Z flag <- NOT Bit 3"
    ),
    `BIT 4,A`(OpCode.BIT, listOf("4", "A"), listOf(), listOf(0xCBu, 0x67u), "BIT 4,A", "Z flag <- NOT Bit 4"),
    `BIT 4,B`(OpCode.BIT, listOf("4", "B"), listOf(), listOf(0xCBu, 0x60u), "BIT 4,B", "Z flag <- NOT Bit 4"),
    `BIT 4,C`(OpCode.BIT, listOf("4", "C"), listOf(), listOf(0xCBu, 0x61u), "BIT 4,C", "Z flag <- NOT Bit 4"),
    `BIT 4,D`(OpCode.BIT, listOf("4", "D"), listOf(), listOf(0xCBu, 0x62u), "BIT 4,D", "Z flag <- NOT Bit 4"),
    `BIT 4,E`(OpCode.BIT, listOf("4", "E"), listOf(), listOf(0xCBu, 0x63u), "BIT 4,E", "Z flag <- NOT Bit 4"),
    `BIT 4,H`(OpCode.BIT, listOf("4", "H"), listOf(), listOf(0xCBu, 0x64u), "BIT 4,H", "Z flag <- NOT Bit 4"),
    `BIT 4,L`(OpCode.BIT, listOf("4", "L"), listOf(), listOf(0xCBu, 0x65u), "BIT 4,L", "Z flag <- NOT Bit 4"),
    `BIT 4,(HL)`(OpCode.BIT, listOf("4", "(HL)"), listOf(), listOf(0xCBu, 0x66u), "BIT 4,(HL)", "Z flag <- NOT Bit 4"),
    `BIT 4,(IX+index)`(
        OpCode.BIT,
        listOf("4", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x66u),
        "BIT 4,(IX+_)",
        "Z flag <- NOT Bit 4"
    ),
    `BIT 4,(IY+index)`(
        OpCode.BIT,
        listOf("4", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x66u),
        "BIT 4,(IY+_)",
        "Z flag <- NOT Bit 4"
    ),
    `BIT 5,A`(OpCode.BIT, listOf("5", "A"), listOf(), listOf(0xCBu, 0x6Fu), "BIT 5,A", "Z flag <- NOT Bit 5"),
    `BIT 5,B`(OpCode.BIT, listOf("5", "B"), listOf(), listOf(0xCBu, 0x68u), "BIT 5,B", "Z flag <- NOT Bit 5"),
    `BIT 5,C`(OpCode.BIT, listOf("5", "C"), listOf(), listOf(0xCBu, 0x69u), "BIT 5,C", "Z flag <- NOT Bit 5"),
    `BIT 5,D`(OpCode.BIT, listOf("5", "D"), listOf(), listOf(0xCBu, 0x6Au), "BIT 5,D", "Z flag <- NOT Bit 5"),
    `BIT 5,E`(OpCode.BIT, listOf("5", "E"), listOf(), listOf(0xCBu, 0x6Bu), "BIT 5,E", "Z flag <- NOT Bit 5"),
    `BIT 5,H`(OpCode.BIT, listOf("5", "H"), listOf(), listOf(0xCBu, 0x6Cu), "BIT 5,H", "Z flag <- NOT Bit 5"),
    `BIT 5,L`(OpCode.BIT, listOf("5", "L"), listOf(), listOf(0xCBu, 0x6Du), "BIT 5,L", "Z flag <- NOT Bit 5"),
    `BIT 5,(HL)`(OpCode.BIT, listOf("5", "(HL)"), listOf(), listOf(0xCBu, 0x6Eu), "BIT 5,(HL)", "Z flag <- NOT Bit 5"),
    `BIT 5,(IX+index)`(
        OpCode.BIT,
        listOf("5", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x6Eu),
        "BIT 5,(IX+_)",
        "Z flag <- NOT Bit 5"
    ),
    `BIT 5,(IY+index)`(
        OpCode.BIT,
        listOf("5", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x6Eu),
        "BIT 5,(IY+_)",
        "Z flag <- NOT Bit 5"
    ),
    `BIT 6,A`(OpCode.BIT, listOf("6", "A"), listOf(), listOf(0xCBu, 0x77u), "BIT 6,A", "Z flag <- NOT Bit 6"),
    `BIT 6,B`(OpCode.BIT, listOf("6", "B"), listOf(), listOf(0xCBu, 0x70u), "BIT 6,B", "Z flag <- NOT Bit 6"),
    `BIT 6,C`(OpCode.BIT, listOf("6", "C"), listOf(), listOf(0xCBu, 0x71u), "BIT 6,C", "Z flag <- NOT Bit 6"),
    `BIT 6,D`(OpCode.BIT, listOf("6", "D"), listOf(), listOf(0xCBu, 0x72u), "BIT 6,D", "Z flag <- NOT Bit 6"),
    `BIT 6,E`(OpCode.BIT, listOf("6", "E"), listOf(), listOf(0xCBu, 0x73u), "BIT 6,E", "Z flag <- NOT Bit 6"),
    `BIT 6,H`(OpCode.BIT, listOf("6", "H"), listOf(), listOf(0xCBu, 0x74u), "BIT 6,H", "Z flag <- NOT Bit 6"),
    `BIT 6,L`(OpCode.BIT, listOf("6", "L"), listOf(), listOf(0xCBu, 0x75u), "BIT 6,L", "Z flag <- NOT Bit 6"),
    `BIT 6,(HL)`(OpCode.BIT, listOf("6", "(HL)"), listOf(), listOf(0xCBu, 0x76u), "BIT 6,(HL)", "Z flag <- NOT Bit 6"),
    `BIT 6,(IX+index)`(
        OpCode.BIT,
        listOf("6", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x76u),
        "BIT 6,(IX+_)",
        "Z flag <- NOT Bit 6"
    ),
    `BIT 6,(IY+index)`(
        OpCode.BIT,
        listOf("6", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x76u),
        "BIT 6,(IY+_)",
        "Z flag <- NOT Bit 6"
    ),
    `BIT 7,A`(OpCode.BIT, listOf("7", "A"), listOf(), listOf(0xCBu, 0x7Fu), "BIT 7,A", "Z flag <- NOT Bit 7"),
    `BIT 7,B`(OpCode.BIT, listOf("7", "B"), listOf(), listOf(0xCBu, 0x78u), "BIT 7,B", "Z flag <- NOT Bit 7"),
    `BIT 7,C`(OpCode.BIT, listOf("7", "C"), listOf(), listOf(0xCBu, 0x79u), "BIT 7,C", "Z flag <- NOT Bit 7"),
    `BIT 7,D`(OpCode.BIT, listOf("7", "D"), listOf(), listOf(0xCBu, 0x7Au), "BIT 7,D", "Z flag <- NOT Bit 7"),
    `BIT 7,E`(OpCode.BIT, listOf("7", "E"), listOf(), listOf(0xCBu, 0x7Bu), "BIT 7,E", "Z flag <- NOT Bit 7"),
    `BIT 7,H`(OpCode.BIT, listOf("7", "H"), listOf(), listOf(0xCBu, 0x7Cu), "BIT 7,H", "Z flag <- NOT Bit 7"),
    `BIT 7,L`(OpCode.BIT, listOf("7", "L"), listOf(), listOf(0xCBu, 0x7Du), "BIT 7,L", "Z flag <- NOT Bit 7"),
    `BIT 7,(HL)`(OpCode.BIT, listOf("7", "(HL)"), listOf(), listOf(0xCBu, 0x7Eu), "BIT 7,(HL)", "Z flag <- NOT Bit 7"),
    `BIT 7,(IX+index)`(
        OpCode.BIT,
        listOf("7", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x7Eu),
        "BIT 7,(IX+_)",
        "Z flag <- NOT Bit 7"
    ),
    `BIT 7,(IY+index)`(
        OpCode.BIT,
        listOf("7", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x7Eu),
        "BIT 7,(IY+_)",
        "Z flag <- NOT Bit 7"
    ),
    `RES 0,A`(OpCode.RES, listOf("0", "A"), listOf(), listOf(0xCBu, 0x87u), "RES 0,A", "Bit 0 <- 0"),
    `RES 0,B`(OpCode.RES, listOf("0", "B"), listOf(), listOf(0xCBu, 0x80u), "RES 0,B", "Bit 0 <- 0"),
    `RES 0,C`(OpCode.RES, listOf("0", "C"), listOf(), listOf(0xCBu, 0x81u), "RES 0,C", "Bit 0 <- 0"),
    `RES 0,D`(OpCode.RES, listOf("0", "D"), listOf(), listOf(0xCBu, 0x82u), "RES 0,D", "Bit 0 <- 0"),
    `RES 0,E`(OpCode.RES, listOf("0", "E"), listOf(), listOf(0xCBu, 0x83u), "RES 0,E", "Bit 0 <- 0"),
    `RES 0,H`(OpCode.RES, listOf("0", "H"), listOf(), listOf(0xCBu, 0x84u), "RES 0,H", "Bit 0 <- 0"),
    `RES 0,L`(OpCode.RES, listOf("0", "L"), listOf(), listOf(0xCBu, 0x85u), "RES 0,L", "Bit 0 <- 0"),
    `RES 0,(HL)`(OpCode.RES, listOf("0", "(HL)"), listOf(), listOf(0xCBu, 0x86u), "RES 0,(HL)", "Bit 0 <- 0"),
    `RES 0,(IX+index)`(
        OpCode.RES,
        listOf("0", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x86u),
        "RES 0,(IX+_)",
        "Bit 0 <- 0"
    ),
    `RES 0,(IY+index)`(
        OpCode.RES,
        listOf("0", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x86u),
        "RES 0,(IY+_)",
        "Bit 0 <- 0"
    ),
    `RES 1,A`(OpCode.RES, listOf("1", "A"), listOf(), listOf(0xCBu, 0x8Fu), "RES 1,A", "Bit 1 <- 0"),
    `RES 1,B`(OpCode.RES, listOf("1", "B"), listOf(), listOf(0xCBu, 0x88u), "RES 1,B", "Bit 1 <- 0"),
    `RES 1,C`(OpCode.RES, listOf("1", "C"), listOf(), listOf(0xCBu, 0x89u), "RES 1,C", "Bit 1 <- 0"),
    `RES 1,D`(OpCode.RES, listOf("1", "D"), listOf(), listOf(0xCBu, 0x8Au), "RES 1,D", "Bit 1 <- 0"),
    `RES 1,E`(OpCode.RES, listOf("1", "E"), listOf(), listOf(0xCBu, 0x8Bu), "RES 1,E", "Bit 1 <- 0"),
    `RES 1,H`(OpCode.RES, listOf("1", "H"), listOf(), listOf(0xCBu, 0x8Cu), "RES 1,H", "Bit 1 <- 0"),
    `RES 1,L`(OpCode.RES, listOf("1", "L"), listOf(), listOf(0xCBu, 0x8Du), "RES 1,L", "Bit 1 <- 0"),
    `RES 1,(HL)`(OpCode.RES, listOf("1", "(HL)"), listOf(), listOf(0xCBu, 0x8Eu), "RES 1,(HL)", "Bit 1 <- 0"),
    `RES 1,(IX+index)`(
        OpCode.RES,
        listOf("1", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x8Eu),
        "RES 1,(IX+_)",
        "Bit 1 <- 0"
    ),
    `RES 1,(IY+index)`(
        OpCode.RES,
        listOf("1", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x8Eu),
        "RES 1,(IY+_)",
        "Bit 1 <- 0"
    ),
    `RES 2,A`(OpCode.RES, listOf("2", "A"), listOf(), listOf(0xCBu, 0x97u), "RES 2,A", "Bit 2 <- 0"),
    `RES 2,B`(OpCode.RES, listOf("2", "B"), listOf(), listOf(0xCBu, 0x90u), "RES 2,B", "Bit 2 <- 0"),
    `RES 2,C`(OpCode.RES, listOf("2", "C"), listOf(), listOf(0xCBu, 0x91u), "RES 2,C", "Bit 2 <- 0"),
    `RES 2,D`(OpCode.RES, listOf("2", "D"), listOf(), listOf(0xCBu, 0x92u), "RES 2,D", "Bit 2 <- 0"),
    `RES 2,E`(OpCode.RES, listOf("2", "E"), listOf(), listOf(0xCBu, 0x93u), "RES 2,E", "Bit 2 <- 0"),
    `RES 2,H`(OpCode.RES, listOf("2", "H"), listOf(), listOf(0xCBu, 0x94u), "RES 2,H", "Bit 2 <- 0"),
    `RES 2,L`(OpCode.RES, listOf("2", "L"), listOf(), listOf(0xCBu, 0x95u), "RES 2,L", "Bit 2 <- 0"),
    `RES 2,(HL)`(OpCode.RES, listOf("2", "(HL)"), listOf(), listOf(0xCBu, 0x96u), "RES 2,(HL)", "Bit 2 <- 0"),
    `RES 2,(IX+index)`(
        OpCode.RES,
        listOf("2", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x96u),
        "RES 2,(IX+_)",
        "Bit 2 <- 0"
    ),
    `RES 2,(IY+index)`(
        OpCode.RES,
        listOf("2", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x96u),
        "RES 2,(IY+_)",
        "Bit 2 <- 0"
    ),
    `RES 3,A`(OpCode.RES, listOf("3", "A"), listOf(), listOf(0xCBu, 0x9Fu), "RES 3,A", "Bit 3 <- 0"),
    `RES 3,B`(OpCode.RES, listOf("3", "B"), listOf(), listOf(0xCBu, 0x98u), "RES 3,B", "Bit 3 <- 0"),
    `RES 3,C`(OpCode.RES, listOf("3", "C"), listOf(), listOf(0xCBu, 0x99u), "RES 3,C", "Bit 3 <- 0"),
    `RES 3,D`(OpCode.RES, listOf("3", "D"), listOf(), listOf(0xCBu, 0x9Au), "RES 3,D", "Bit 3 <- 0"),
    `RES 3,E`(OpCode.RES, listOf("3", "E"), listOf(), listOf(0xCBu, 0x9Bu), "RES 3,E", "Bit 3 <- 0"),
    `RES 3,H`(OpCode.RES, listOf("3", "H"), listOf(), listOf(0xCBu, 0x9Cu), "RES 3,H", "Bit 3 <- 0"),
    `RES 3,L`(OpCode.RES, listOf("3", "L"), listOf(), listOf(0xCBu, 0x9Du), "RES 3,L", "Bit 3 <- 0"),
    `RES 3,(HL)`(OpCode.RES, listOf("3", "(HL)"), listOf(), listOf(0xCBu, 0x9Eu), "RES 3,(HL)", "Bit 3 <- 0"),
    `RES 3,(IX+index)`(
        OpCode.RES,
        listOf("3", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x9Eu),
        "RES 3,(IX+_)",
        "Bit 3 <- 0"
    ),
    `RES 3,(IY+index)`(
        OpCode.RES,
        listOf("3", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x9Eu),
        "RES 3,(IY+_)",
        "Bit 3 <- 0"
    ),
    `RES 4,A`(OpCode.RES, listOf("4", "A"), listOf(), listOf(0xCBu, 0xA7u), "RES 4,A", "Bit 4 <- 0"),
    `RES 4,B`(OpCode.RES, listOf("4", "B"), listOf(), listOf(0xCBu, 0xA0u), "RES 4,B", "Bit 4 <- 0"),
    `RES 4,C`(OpCode.RES, listOf("4", "C"), listOf(), listOf(0xCBu, 0xA1u), "RES 4,C", "Bit 4 <- 0"),
    `RES 4,D`(OpCode.RES, listOf("4", "D"), listOf(), listOf(0xCBu, 0xA2u), "RES 4,D", "Bit 4 <- 0"),
    `RES 4,E`(OpCode.RES, listOf("4", "E"), listOf(), listOf(0xCBu, 0xA3u), "RES 4,E", "Bit 4 <- 0"),
    `RES 4,H`(OpCode.RES, listOf("4", "H"), listOf(), listOf(0xCBu, 0xA4u), "RES 4,H", "Bit 4 <- 0"),
    `RES 4,L`(OpCode.RES, listOf("4", "L"), listOf(), listOf(0xCBu, 0xA5u), "RES 4,L", "Bit 4 <- 0"),
    `RES 4,(HL)`(OpCode.RES, listOf("4", "(HL)"), listOf(), listOf(0xCBu, 0xA6u), "RES 4,(HL)", "Bit 4 <- 0"),
    `RES 4,(IX+index)`(
        OpCode.RES,
        listOf("4", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xA6u),
        "RES 4,(IX+_)",
        "Bit 4 <- 0"
    ),
    `RES 4,(IY+index)`(
        OpCode.RES,
        listOf("4", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xA6u),
        "RES 4,(IY+_)",
        "Bit 4 <- 0"
    ),
    `RES 5,A`(OpCode.RES, listOf("5", "A"), listOf(), listOf(0xCBu, 0xAFu), "RES 5,A", "Bit 5 <- 0"),
    `RES 5,B`(OpCode.RES, listOf("5", "B"), listOf(), listOf(0xCBu, 0xA8u), "RES 5,B", "Bit 5 <- 0"),
    `RES 5,C`(OpCode.RES, listOf("5", "C"), listOf(), listOf(0xCBu, 0xA9u), "RES 5,C", "Bit 5 <- 0"),
    `RES 5,D`(OpCode.RES, listOf("5", "D"), listOf(), listOf(0xCBu, 0xAAu), "RES 5,D", "Bit 5 <- 0"),
    `RES 5,E`(OpCode.RES, listOf("5", "E"), listOf(), listOf(0xCBu, 0xABu), "RES 5,E", "Bit 5 <- 0"),
    `RES 5,H`(OpCode.RES, listOf("5", "H"), listOf(), listOf(0xCBu, 0xACu), "RES 5,H", "Bit 5 <- 0"),
    `RES 5,L`(OpCode.RES, listOf("5", "L"), listOf(), listOf(0xCBu, 0xADu), "RES 5,L", "Bit 5 <- 0"),
    `RES 5,(HL)`(OpCode.RES, listOf("5", "(HL)"), listOf(), listOf(0xCBu, 0xAEu), "RES 5,(HL)", "Bit 5 <- 0"),
    `RES 5,(IX+index)`(
        OpCode.RES,
        listOf("5", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xAEu),
        "RES 5,(IX+_)",
        "Bit 5 <- 0"
    ),
    `RES 5,(IY+index)`(
        OpCode.RES,
        listOf("5", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xAEu),
        "RES 5,(IY+_)",
        "Bit 5 <- 0"
    ),
    `RES 6,A`(OpCode.RES, listOf("6", "A"), listOf(), listOf(0xCBu, 0xB7u), "RES 6,A", "Bit 6 <- 0"),
    `RES 6,B`(OpCode.RES, listOf("6", "B"), listOf(), listOf(0xCBu, 0xB0u), "RES 6,B", "Bit 6 <- 0"),
    `RES 6,C`(OpCode.RES, listOf("6", "C"), listOf(), listOf(0xCBu, 0xB1u), "RES 6,C", "Bit 6 <- 0"),
    `RES 6,D`(OpCode.RES, listOf("6", "D"), listOf(), listOf(0xCBu, 0xB2u), "RES 6,D", "Bit 6 <- 0"),
    `RES 6,E`(OpCode.RES, listOf("6", "E"), listOf(), listOf(0xCBu, 0xB3u), "RES 6,E", "Bit 6 <- 0"),
    `RES 6,H`(OpCode.RES, listOf("6", "H"), listOf(), listOf(0xCBu, 0xB4u), "RES 6,H", "Bit 6 <- 0"),
    `RES 6,L`(OpCode.RES, listOf("6", "L"), listOf(), listOf(0xCBu, 0xB5u), "RES 6,L", "Bit 6 <- 0"),
    `RES 6,(HL)`(OpCode.RES, listOf("6", "(HL)"), listOf(), listOf(0xCBu, 0xB6u), "RES 6,(HL)", "Bit 6 <- 0"),
    `RES 6,(IX+index)`(
        OpCode.RES,
        listOf("6", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xB6u),
        "RES 6,(IX+_)",
        "Bit 6 <- 0"
    ),
    `RES 6,(IY+index)`(
        OpCode.RES,
        listOf("6", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xB6u),
        "RES 6,(IY+_)",
        "Bit 6 <- 0"
    ),
    `RES 7,A`(OpCode.RES, listOf("7", "A"), listOf(), listOf(0xCBu, 0xBFu), "RES 7,A", "Bit 7 <- 0"),
    `RES 7,B`(OpCode.RES, listOf("7", "B"), listOf(), listOf(0xCBu, 0xB8u), "RES 7,B", "Bit 7 <- 0"),
    `RES 7,C`(OpCode.RES, listOf("7", "C"), listOf(), listOf(0xCBu, 0xB9u), "RES 7,C", "Bit 7 <- 0"),
    `RES 7,D`(OpCode.RES, listOf("7", "D"), listOf(), listOf(0xCBu, 0xBAu), "RES 7,D", "Bit 7 <- 0"),
    `RES 7,E`(OpCode.RES, listOf("7", "E"), listOf(), listOf(0xCBu, 0xBBu), "RES 7,E", "Bit 7 <- 0"),
    `RES 7,H`(OpCode.RES, listOf("7", "H"), listOf(), listOf(0xCBu, 0xBCu), "RES 7,H", "Bit 7 <- 0"),
    `RES 7,L`(OpCode.RES, listOf("7", "L"), listOf(), listOf(0xCBu, 0xBDu), "RES 7,L", "Bit 7 <- 0"),
    `RES 7,(HL)`(OpCode.RES, listOf("7", "(HL)"), listOf(), listOf(0xCBu, 0xBEu), "RES 7,(HL)", "Bit 7 <- 0"),
    `RES 7,(IX+index)`(
        OpCode.RES,
        listOf("7", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xBEu),
        "RES 7,(IX+_)",
        "Bit 7 <- 0"
    ),
    `RES 7,(IY+index)`(
        OpCode.RES,
        listOf("7", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xBEu),
        "RES 7,(IY+_)",
        "Bit 7 <- 0"
    ),
    `SET 0,A`(OpCode.SET, listOf("0", "A"), listOf(), listOf(0xCBu, 0xC7u), "SET 0,A", "Bit 0 <- 1"),
    `SET 0,B`(OpCode.SET, listOf("0", "B"), listOf(), listOf(0xCBu, 0xC0u), "SET 0,B", "Bit 0 <- 1"),
    `SET 0,C`(OpCode.SET, listOf("0", "C"), listOf(), listOf(0xCBu, 0xC1u), "SET 0,C", "Bit 0 <- 1"),
    `SET 0,D`(OpCode.SET, listOf("0", "D"), listOf(), listOf(0xCBu, 0xC2u), "SET 0,D", "Bit 0 <- 1"),
    `SET 0,E`(OpCode.SET, listOf("0", "E"), listOf(), listOf(0xCBu, 0xC3u), "SET 0,E", "Bit 0 <- 1"),
    `SET 0,H`(OpCode.SET, listOf("0", "H"), listOf(), listOf(0xCBu, 0xC4u), "SET 0,H", "Bit 0 <- 1"),
    `SET 0,L`(OpCode.SET, listOf("0", "L"), listOf(), listOf(0xCBu, 0xC5u), "SET 0,L", "Bit 0 <- 1"),
    `SET 0,(HL)`(OpCode.SET, listOf("0", "(HL)"), listOf(), listOf(0xCBu, 0xC6u), "SET 0,(HL)", "Bit 0 <- 1"),
    `SET 0,(IX+index)`(
        OpCode.SET,
        listOf("0", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xC6u),
        "SET 0,(IX+_)",
        "Bit 0 <- 1"
    ),
    `SET 0,(IY+index)`(
        OpCode.SET,
        listOf("0", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xC6u),
        "SET 0,(IY+_)",
        "Bit 0 <- 1"
    ),
    `SET 1,A`(OpCode.SET, listOf("1", "A"), listOf(), listOf(0xCBu, 0xCFu), "SET 1,A", "Bit 1 <- 1"),
    `SET 1,B`(OpCode.SET, listOf("1", "B"), listOf(), listOf(0xCBu, 0xC8u), "SET 1,B", "Bit 1 <- 1"),
    `SET 1,C`(OpCode.SET, listOf("1", "C"), listOf(), listOf(0xCBu, 0xC9u), "SET 1,C", "Bit 1 <- 1"),
    `SET 1,D`(OpCode.SET, listOf("1", "D"), listOf(), listOf(0xCBu, 0xCAu), "SET 1,D", "Bit 1 <- 1"),
    `SET 1,E`(OpCode.SET, listOf("1", "E"), listOf(), listOf(0xCBu, 0xCBu), "SET 1,E", "Bit 1 <- 1"),
    `SET 1,H`(OpCode.SET, listOf("1", "H"), listOf(), listOf(0xCBu, 0xCCu), "SET 1,H", "Bit 1 <- 1"),
    `SET 1,L`(OpCode.SET, listOf("1", "L"), listOf(), listOf(0xCBu, 0xCDu), "SET 1,L", "Bit 1 <- 1"),
    `SET 1,(HL)`(OpCode.SET, listOf("1", "(HL)"), listOf(), listOf(0xCBu, 0xCEu), "SET 1,(HL)", "Bit 1 <- 1"),
    `SET 1,(IX+index)`(
        OpCode.SET,
        listOf("1", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xCEu),
        "SET 1,(IX+_)",
        "Bit 1 <- 1"
    ),
    `SET 1,(IY+index)`(
        OpCode.SET,
        listOf("1", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xCEu),
        "SET 1,(IY+_)",
        "Bit 1 <- 1"
    ),
    `SET 2,A`(OpCode.SET, listOf("2", "A"), listOf(), listOf(0xCBu, 0xD7u), "SET 2,A", "Bit 2 <- 1"),
    `SET 2,B`(OpCode.SET, listOf("2", "B"), listOf(), listOf(0xCBu, 0xD0u), "SET 2,B", "Bit 2 <- 1"),
    `SET 2,C`(OpCode.SET, listOf("2", "C"), listOf(), listOf(0xCBu, 0xD1u), "SET 2,C", "Bit 2 <- 1"),
    `SET 2,D`(OpCode.SET, listOf("2", "D"), listOf(), listOf(0xCBu, 0xD2u), "SET 2,D", "Bit 2 <- 1"),
    `SET 2,E`(OpCode.SET, listOf("2", "E"), listOf(), listOf(0xCBu, 0xD3u), "SET 2,E", "Bit 2 <- 1"),
    `SET 2,H`(OpCode.SET, listOf("2", "H"), listOf(), listOf(0xCBu, 0xD4u), "SET 2,H", "Bit 2 <- 1"),
    `SET 2,L`(OpCode.SET, listOf("2", "L"), listOf(), listOf(0xCBu, 0xD5u), "SET 2,L", "Bit 2 <- 1"),
    `SET 2,(HL)`(OpCode.SET, listOf("2", "(HL)"), listOf(), listOf(0xCBu, 0xD6u), "SET 2,(HL)", "Bit 2 <- 1"),
    `SET 2,(IX+index)`(
        OpCode.SET,
        listOf("2", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xD6u),
        "SET 2,(IX+_)",
        "Bit 2 <- 1"
    ),
    `SET 2,(IY+index)`(
        OpCode.SET,
        listOf("2", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xD6u),
        "SET 2,(IY+_)",
        "Bit 2 <- 1"
    ),
    `SET 3,A`(OpCode.SET, listOf("3", "A"), listOf(), listOf(0xCBu, 0xDFu), "SET 3,A", "Bit 3 <- 1"),
    `SET 3,B`(OpCode.SET, listOf("3", "B"), listOf(), listOf(0xCBu, 0xD8u), "SET 3,B", "Bit 3 <- 1"),
    `SET 3,C`(OpCode.SET, listOf("3", "C"), listOf(), listOf(0xCBu, 0xD9u), "SET 3,C", "Bit 3 <- 1"),
    `SET 3,D`(OpCode.SET, listOf("3", "D"), listOf(), listOf(0xCBu, 0xDAu), "SET 3,D", "Bit 3 <- 1"),
    `SET 3,E`(OpCode.SET, listOf("3", "E"), listOf(), listOf(0xCBu, 0xDBu), "SET 3,E", "Bit 3 <- 1"),
    `SET 3,H`(OpCode.SET, listOf("3", "H"), listOf(), listOf(0xCBu, 0xDCu), "SET 3,H", "Bit 3 <- 1"),
    `SET 3,L`(OpCode.SET, listOf("3", "L"), listOf(), listOf(0xCBu, 0xDDu), "SET 3,L", "Bit 3 <- 1"),
    `SET 3,(HL)`(OpCode.SET, listOf("3", "(HL)"), listOf(), listOf(0xCBu, 0xDEu), "SET 3,(HL)", "Bit 3 <- 1"),
    `SET 3,(IX+index)`(
        OpCode.SET,
        listOf("3", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xDEu),
        "SET 3,(IX+_)",
        "Bit 3 <- 1"
    ),
    `SET 3,(IY+index)`(
        OpCode.SET,
        listOf("3", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xDEu),
        "SET 3,(IY+_)",
        "Bit 3 <- 1"
    ),
    `SET 4,A`(OpCode.SET, listOf("4", "A"), listOf(), listOf(0xCBu, 0xE7u), "SET 4,A", "Bit 4 <- 1"),
    `SET 4,B`(OpCode.SET, listOf("4", "B"), listOf(), listOf(0xCBu, 0xE0u), "SET 4,B", "Bit 4 <- 1"),
    `SET 4,C`(OpCode.SET, listOf("4", "C"), listOf(), listOf(0xCBu, 0xE1u), "SET 4,C", "Bit 4 <- 1"),
    `SET 4,D`(OpCode.SET, listOf("4", "D"), listOf(), listOf(0xCBu, 0xE2u), "SET 4,D", "Bit 4 <- 1"),
    `SET 4,E`(OpCode.SET, listOf("4", "E"), listOf(), listOf(0xCBu, 0xE3u), "SET 4,E", "Bit 4 <- 1"),
    `SET 4,H`(OpCode.SET, listOf("4", "H"), listOf(), listOf(0xCBu, 0xE4u), "SET 4,H", "Bit 4 <- 1"),
    `SET 4,L`(OpCode.SET, listOf("4", "L"), listOf(), listOf(0xCBu, 0xE5u), "SET 4,L", "Bit 4 <- 1"),
    `SET 4,(HL)`(OpCode.SET, listOf("4", "(HL)"), listOf(), listOf(0xCBu, 0xE6u), "SET 4,(HL)", "Bit 4 <- 1"),
    `SET 4,(IX+index)`(
        OpCode.SET,
        listOf("4", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xE6u),
        "SET 4,(IX+_)",
        "Bit 4 <- 1"
    ),
    `SET 4,(IY+index)`(
        OpCode.SET,
        listOf("4", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xE6u),
        "SET 4,(IY+_)",
        "Bit 4 <- 1"
    ),
    `SET 5,A`(OpCode.SET, listOf("5", "A"), listOf(), listOf(0xCBu, 0xEFu), "SET 5,A", "Bit 5 <- 1"),
    `SET 5,B`(OpCode.SET, listOf("5", "B"), listOf(), listOf(0xCBu, 0xE8u), "SET 5,B", "Bit 5 <- 1"),
    `SET 5,C`(OpCode.SET, listOf("5", "C"), listOf(), listOf(0xCBu, 0xE9u), "SET 5,C", "Bit 5 <- 1"),
    `SET 5,D`(OpCode.SET, listOf("5", "D"), listOf(), listOf(0xCBu, 0xEAu), "SET 5,D", "Bit 5 <- 1"),
    `SET 5,E`(OpCode.SET, listOf("5", "E"), listOf(), listOf(0xCBu, 0xEBu), "SET 5,E", "Bit 5 <- 1"),
    `SET 5,H`(OpCode.SET, listOf("5", "H"), listOf(), listOf(0xCBu, 0xECu), "SET 5,H", "Bit 5 <- 1"),
    `SET 5,L`(OpCode.SET, listOf("5", "L"), listOf(), listOf(0xCBu, 0xEDu), "SET 5,L", "Bit 5 <- 1"),
    `SET 5,(HL)`(OpCode.SET, listOf("5", "(HL)"), listOf(), listOf(0xCBu, 0xEEu), "SET 5,(HL)", "Bit 5 <- 1"),
    `SET 5,(IX+index)`(
        OpCode.SET,
        listOf("5", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xEEu),
        "SET 5,(IX+_)",
        "Bit 5 <- 1"
    ),
    `SET 5,(IY+index)`(
        OpCode.SET,
        listOf("5", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xEEu),
        "SET 5,(IY+_)",
        "Bit 5 <- 1"
    ),
    `SET 6,A`(OpCode.SET, listOf("6", "A"), listOf(), listOf(0xCBu, 0xF7u), "SET 6,A", "Bit 6 <- 1"),
    `SET 6,B`(OpCode.SET, listOf("6", "B"), listOf(), listOf(0xCBu, 0xF0u), "SET 6,B", "Bit 6 <- 1"),
    `SET 6,C`(OpCode.SET, listOf("6", "C"), listOf(), listOf(0xCBu, 0xF1u), "SET 6,C", "Bit 6 <- 1"),
    `SET 6,D`(OpCode.SET, listOf("6", "D"), listOf(), listOf(0xCBu, 0xF2u), "SET 6,D", "Bit 6 <- 1"),
    `SET 6,E`(OpCode.SET, listOf("6", "E"), listOf(), listOf(0xCBu, 0xF3u), "SET 6,E", "Bit 6 <- 1"),
    `SET 6,H`(OpCode.SET, listOf("6", "H"), listOf(), listOf(0xCBu, 0xF4u), "SET 6,H", "Bit 6 <- 1"),
    `SET 6,L`(OpCode.SET, listOf("6", "L"), listOf(), listOf(0xCBu, 0xF5u), "SET 6,L", "Bit 6 <- 1"),
    `SET 6,(HL)`(OpCode.SET, listOf("6", "(HL)"), listOf(), listOf(0xCBu, 0xF6u), "SET 6,(HL)", "Bit 6 <- 1"),
    `SET 6,(IX+index)`(
        OpCode.SET,
        listOf("6", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xF6u),
        "SET 6,(IX+_)",
        "Bit 6 <- 1"
    ),
    `SET 6,(IY+index)`(
        OpCode.SET,
        listOf("6", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xF6u),
        "SET 6,(IY+_)",
        "Bit 6 <- 1"
    ),
    `SET 7,A`(OpCode.SET, listOf("7", "A"), listOf(), listOf(0xCBu, 0xFFu), "SET 7,A", "Bit 7 <- 1"),
    `SET 7,B`(OpCode.SET, listOf("7", "B"), listOf(), listOf(0xCBu, 0xF8u), "SET 7,B", "Bit 7 <- 1"),
    `SET 7,C`(OpCode.SET, listOf("7", "C"), listOf(), listOf(0xCBu, 0xF9u), "SET 7,C", "Bit 7 <- 1"),
    `SET 7,D`(OpCode.SET, listOf("7", "D"), listOf(), listOf(0xCBu, 0xFAu), "SET 7,D", "Bit 7 <- 1"),
    `SET 7,E`(OpCode.SET, listOf("7", "E"), listOf(), listOf(0xCBu, 0xFBu), "SET 7,E", "Bit 7 <- 1"),
    `SET 7,H`(OpCode.SET, listOf("7", "H"), listOf(), listOf(0xCBu, 0xFCu), "SET 7,H", "Bit 7 <- 1"),
    `SET 7,L`(OpCode.SET, listOf("7", "L"), listOf(), listOf(0xCBu, 0xFDu), "SET 7,L", "Bit 7 <- 1"),
    `SET 7,(HL)`(OpCode.SET, listOf("7", "(HL)"), listOf(), listOf(0xCBu, 0xFEu), "SET 7,(HL)", "Bit 7 <- 1"),
    `SET 7,(IX+index)`(
        OpCode.SET,
        listOf("7", "(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0xFEu),
        "SET 7,(IX+_)",
        "Bit 7 <- 1"
    ),
    `SET 7,(IY+index)`(
        OpCode.SET,
        listOf("7", "(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0xFEu),
        "SET 7,(IY+_)",
        "Bit 7 <- 1"
    ),
    `SLA A`(OpCode.SLA, listOf("A"), listOf(), listOf(0xCBu, 0x27u), "SLA A", "---"),
    `SLA B`(OpCode.SLA, listOf("B"), listOf(), listOf(0xCBu, 0x20u), "SLA B", "---"),
    `SLA C`(OpCode.SLA, listOf("C"), listOf(), listOf(0xCBu, 0x21u), "SLA C", "---"),
    `SLA D`(OpCode.SLA, listOf("D"), listOf(), listOf(0xCBu, 0x22u), "SLA D", "---"),
    `SLA E`(OpCode.SLA, listOf("E"), listOf(), listOf(0xCBu, 0x23u), "SLA E", "---"),
    `SLA H`(OpCode.SLA, listOf("H"), listOf(), listOf(0xCBu, 0x24u), "SLA H", "---"),
    `SLA L`(OpCode.SLA, listOf("L"), listOf(), listOf(0xCBu, 0x25u), "SLA L", "---"),
    `SLA (HL)`(OpCode.SLA, listOf("(HL)"), listOf(), listOf(0xCBu, 0x26u), "SLA (HL)", "---"),
    `SLA (IX+index)`(
        OpCode.SLA,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x26u),
        "SLA (IX+_)",
        "---"
    ),
    `SLA (IY+index)`(
        OpCode.SLA,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x26u),
        "SLA (IY+_)",
        "---"
    ),
    `SRA A`(OpCode.SRA, listOf("A"), listOf(), listOf(0xCBu, 0x2Fu), "SRA A", "---"),
    `SRA B`(OpCode.SRA, listOf("B"), listOf(), listOf(0xCBu, 0x28u), "SRA B", "---"),
    `SRA C`(OpCode.SRA, listOf("C"), listOf(), listOf(0xCBu, 0x29u), "SRA C", "---"),
    `SRA D`(OpCode.SRA, listOf("D"), listOf(), listOf(0xCBu, 0x2Au), "SRA D", "---"),
    `SRA E`(OpCode.SRA, listOf("E"), listOf(), listOf(0xCBu, 0x2Bu), "SRA E", "---"),
    `SRA H`(OpCode.SRA, listOf("H"), listOf(), listOf(0xCBu, 0x2Cu), "SRA H", "---"),
    `SRA L`(OpCode.SRA, listOf("L"), listOf(), listOf(0xCBu, 0x2Du), "SRA L", "---"),
    `SRA (HL)`(OpCode.SRA, listOf("(HL)"), listOf(), listOf(0xCBu, 0x2Eu), "SRA (HL)", "---"),
    `SRA (IX+index)`(
        OpCode.SRA,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x2Eu),
        "SRA (IX+_)",
        "---"
    ),
    `SRA (IY+index)`(
        OpCode.SRA,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x2Eu),
        "SRA (IY+_)",
        "---"
    ),
    `SRL A`(OpCode.SRL, listOf("A"), listOf(), listOf(0xCBu, 0x3Fu), "SRL A", "---"),
    `SRL B`(OpCode.SRL, listOf("B"), listOf(), listOf(0xCBu, 0x38u), "SRL B", "---"),
    `SRL C`(OpCode.SRL, listOf("C"), listOf(), listOf(0xCBu, 0x39u), "SRL C", "---"),
    `SRL D`(OpCode.SRL, listOf("D"), listOf(), listOf(0xCBu, 0x3Au), "SRL D", "---"),
    `SRL E`(OpCode.SRL, listOf("E"), listOf(), listOf(0xCBu, 0x3Bu), "SRL E", "---"),
    `SRL H`(OpCode.SRL, listOf("H"), listOf(), listOf(0xCBu, 0x3Cu), "SRL H", "---"),
    `SRL L`(OpCode.SRL, listOf("L"), listOf(), listOf(0xCBu, 0x3Du), "SRL L", "---"),
    `SRL (HL)`(OpCode.SRL, listOf("(HL)"), listOf(), listOf(0xCBu, 0x3Eu), "SRL (HL)", "---"),
    `SRL (IX+index)`(
        OpCode.SRL,
        listOf("(IX+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xDDu, 0xCBu, 0u, 0x3Eu),
        "SRL (IX+_)",
        "---"
    ),
    `SRL (IY+index)`(
        OpCode.SRL,
        listOf("(IY+index)"),
        listOf(ArgDef("index", 2, 1)),
        listOf(0xFDu, 0xCBu, 0u, 0x3Eu),
        "SRL (IY+_)",
        "---"
    ), ;

    fun source(args: List<Expression>): String {
        return opCode.name +
                if (opArgs.isEmpty()) {
                    ""
                } else {
                    " " + opArgs.joinToString(", ") {
                        var tmpArg = it
                        argDefinitions.forEachIndexed { i, arg ->
                            tmpArg = tmpArg.replace(arg.name, args[i].source())
                        }
                        tmpArg
                    }

                }
    }

    fun binary(args: List<Expression>): List<UByte> {
        val resultingBinary = machineCode.toMutableList()
        argDefinitions.forEachIndexed { i, arg ->
            var pos = arg.position.toInt()
            args[i].binary().forEach {
                resultingBinary[pos] = it
                pos++
            }
        }

        return resultingBinary
    }
}

fun findOperationDef(opCode: OpCode, args: List<String>): OperationDef {
    val searchKey = "${opCode.name}${if (args.isEmpty()) "" else " ${args.joinToString(",")}"}"
    return OperationDef.entries.find { it.key == searchKey }
        ?: throw IllegalArgumentException("Invalid search key: $searchKey")
}
