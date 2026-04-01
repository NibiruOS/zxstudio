# ZX Studio - Game Engine
## Description.
This is a POC in a very early stage. It currently provides only [Sprite](../core/src/commonMain/kotlin/zx/studio/core/ge/functions/Sprite.kt) drawing.

## Sprite
### Structure
The [sprite](../core/src/commonMain/kotlin/zx/studio/core/ge/functions/Sprite.kt) currently uses an [OO](ObjectOriented.md) approach to store:
- X coordinate in pixels (1 byte).
- Y coordinate in pixels (1 byte).
- Sprite data (64 bytes). It is composed by sprite mask interleaved with sprite bitmap).
- Background data (48 bytes). It is used to restore sprite background when it is removed form screen.

### Current limitations
- The sprite size is fixed at 16x16 pixels.
- The sprite is monochrome
- No frames support.
- There sprite blinks when it is removed/drawn on the first section of video RAM (because it collides with CRT beam).

### Other useful classes
You can use the [PngSprite](../core/src/jvmMain/kotlin/zx/studio/core/ge/PngSprite.kt) class to read a PNG into memory. It uses PNG transparency to set up the mask. Unluckily, this only works on JVM.

## Other utilities
You can use the [ScreenBlock](../core/src/commonMain/kotlin/zx/studio/core/prg/common/model/ScreenBlock.kt) class to read a binary block (for example, a `.scr` file) into video RAM.

You can use the [debugInFuse](../core/src/jvmMain/kotlin/zx/studio/core/memory/fuse.kt) function to debug a snapshot using [Fuse](https://fuse-emulator.sourceforge.net/). You can setup breakpoints in assembly DSL and pass them to the emulator:
```
    val programAddress: UShort = 0x8000u
    val snapshot = Snapshot(PC = programAddress, borderColour = BLACK)
    val asm = assembly {
        ORG(programAddress)
        addBreakpoint()
        LD(A, 0x1u)
        addBreakpoint()
        LD(B, 0x2u)
    }.apply { writeTo(snapshot) }

    snapshot.debugInFuse(asm.breakpoints)
```

## Simple example
```
    val programAddress: UShort = 0x8000u
    val snapshot = Snapshot(PC = programAddress)
    var pacmanImageAddress: UShort = 0u

    val asm = assembly {
        ORG(programAddress)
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

## Ideas for the future
- Game loop implementation.
- Input (keyboard, joystick, etc.) handling
- Sprites:
  - Different sizes support.
  - Frame (animation) support.
  - Color support.
  - Support for multiplatform storage (not just from JVM).
- Menú generation.
- Scrolling.