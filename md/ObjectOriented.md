# ZX Studio - Object Oriented extensions
## Description
The goal of OO extensions is to provide Z80 assembly macros to allow OO-like abstraction layer without losing performance.

## Definition
### Features
- Contiguous (struct-like) memory management.
- Support for nested class definition (with "dot" operation)
### Limitations
- No inheritance support (maybe in the future).
- No polymorphism (too complex and would impact in performance).
- Methods need to be implemented manually (using labels).

## Main classes
- [AsmType](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmType.kt): A type definition.
  - [PrimitiveAsmType](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/PrimitiveAsmType.kt): The "primitive" types.
  - [BlockAsmType](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/BlockAsmType.kt): A fixed-size block of bytes.
- [TypedField](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/TypedField.kt): A field having a type.
- [AsmClass](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmClass.kt): A class type.
- [AsmClassInstance](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmClassInstance.kt): A "loaded" class. This means, a class linked to an [AssemblyProgramBuilder](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/AssemblyProgramBuilder.kt) which can be used to define methods and create object instances.
- [AsmObjectInstance](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmObjectInstance.kt): An object instance (have in mind that this is just a reference, memory is not automatically assigned, it needs to be done manually).

## User guide
### How it works
The [AsmObjectInstance](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmObjectInstance.kt) uses the `IX` register as the base for reading the fields.
For example, if you try to reading a field which is located at offset 2 into register `A`, it will execute a `LD A,IX+2` operation.
Have in mind that this restricts the variable offsets to `127` (maybe we could use negative offsets in the future to improve the capacity). For bigger offsets you can use `getAddress` method.

This also means that `IX` register must be pointing to the object data memory address. This could be error-prone, so the `AsmObjectInstance.asmApply` method is included.
It is similar to Kotlin's `apply` scope function, but ensures that during the block execution, the `IX` register is pointing to the object data address.


The `AsmClassInstance.define()` method is intended to define class methods (adding the assembly operations to [AssemblyProgramBuilder](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/AssemblyProgramBuilder.kt) instance). [AsmClass](../core/src/commonMain/kotlin/zx/studio/core/prg/assembly/dsl/oo/AsmClass.kt) receives a callback block for doing this..

The `AsmObjectInstance.new()` method reserves memory for the sprite. It does it by inserting a `DEFB` instruction with the proper size and label to access such address later.

### Recommendations
It is recommended to create wrapper classes. Use the following classes from [Game Engine](GameEngine.md) as an example:

- [Position](../core/src/commonMain/kotlin/zx/studio/core/ge/functions/Position.kt)
- [Sprite](../core/src/commonMain/kotlin/zx/studio/core/ge/functions/Sprite.kt)

This way, you can embed a more idiomatic DSL into assembly code. For example:

```
    val programAddress: UShort = 0x8000u
    val snapshot = Snapshot(PC = programAddress)
    var pacmanImageAddress: UShort = 0u

    val asm = assembly {
        ORG(programAddress)
        addBreakpoint()
        drawPoint(0u, 0u)
        val sprite = spriteClass()
        val pacman = sprite.reference().asmApply {
            position.apply {
                setX(4u)
                setY(0u)
            }
            draw()
        }
        label(StringLabelRef("end_loop"))
        JP(StringLabelRef("end_loop"))
        getScreenAddressDefinition()
        sprite.define()
        val pacmanAddress = pacman.new()
        pacmanImageAddress = (pacmanAddress + pacman.getDataOffset()).toUShort()
    }.writeTo(snapshot)

    PngSprite(pacmanImageAddress, File("pacman.png"))
        .writeTo(snapshot)

    snapshot.debugInFuse(asm.breakpoints)
```
