package zx.studio.core.ge

import zx.studio.core.memory.Snapshot
import zx.studio.core.prg.common.model.BinaryBlock
import zx.studio.core.prg.common.model.SnapshotUpdater
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

@OptIn(ExperimentalUnsignedTypes::class)
class PngSprite(
    private val address: UShort,
    private val inputFile: File
) : BinaryBlock, SnapshotUpdater {
    override fun binary(): List<UByte> {
        val image: BufferedImage = ImageIO.read(inputFile)

        if (image.width != 16 || image.height != 16) {
            throw IllegalArgumentException("La imagen debe ser de 16x16")
        }

        val result = ByteArray(64)
        var index = 0

        for (y in 0 until 16) {
            for (block in 0 until 2) {
                var maskByte = 0
                var dataByte = 0
                val startX = block * 8

                for (x in 0 until 8) {
                    val pixel = image.getRGB(startX + x, y)
                    val alpha = (pixel shr 24) and 0xFF

                    maskByte = maskByte shl 1
                    dataByte = dataByte shl 1

                    if (alpha > 128) {
                        val r = (pixel shr 16) and 0xFF
                        val g = (pixel shr 8) and 0xFF
                        val b = pixel and 0xFF

                        val luminosity = (0.2126 * r + 0.7152 * g + 0.0722 * b).toInt()

                        maskByte = maskByte or 0

                        if (luminosity < 128) {
                            dataByte = dataByte or 1
                        } else {
                            dataByte = dataByte or 0
                        }
                    } else {
                        maskByte = maskByte or 1
                        dataByte = dataByte or 0
                    }
                }

                result[index++] = maskByte.toByte()
                result[index++] = dataByte.toByte()
            }
        }
        return result.toUByteArray().toList()
    }

    override fun writeTo(snapshot: Snapshot) {
        snapshot.memory.update(address, binary())
    }
}