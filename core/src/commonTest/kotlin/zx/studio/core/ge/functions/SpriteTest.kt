package zx.studio.core.ge.functions

import zx.studio.core.prg.assembly.common.LabelRef
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilderTest.TestLabels.MY_LOOP
import zx.studio.core.prg.assembly.dsl.assembly
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalUnsignedTypes::class)
class SpriteTest {
    enum class TestLabels : LabelRef { MY_LOOP }

    @Test
    fun simpleSpriteTest() {
        val source = assembly {
            ORG(0x8000u)
            val sprite = spriteClass()
            val pacman = sprite.reference().asmApply {
                position.apply {
                    setX(4u)
                    setY((0).toUByte())
                }
                draw()
                restoreBackground()
            }
            label(MY_LOOP)
            JP(MY_LOOP)
            getScreenAddressDefinition()
            sprite.define()
            pacman.new()
        }.source()

        assertTrue(
            source.startsWith(
                """ORG $8000
                |PUSH IX
                |LD IX, ${source.substring(25, 25 + 36)}
                |LD (IX+0), $4
                |LD (IX+1), $0
                |CALL DRAW_SPRITE
                |CALL RESTORE_BACKGROUND
                |POP IX
                |MY_LOOP:
                |JP MY_LOOP
                |GET_SCREEN_ADDRESS:""".trimMargin()
            )
        )

        assertTrue(
            source.endsWith(
                """DEFB 0, 0
                |DEFB 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
                |DEFB 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0""".trimMargin()
            )
        )
    }
}
