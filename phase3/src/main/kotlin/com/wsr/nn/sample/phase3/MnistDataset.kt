package com.wsr.nn.sample.phase3

import java.io.DataInputStream
import java.io.File
import java.util.zip.GZIPInputStream

data class MnistDataset(val pixels: List<Float>, val label: Int) {
    companion object {
        fun read(imagePath: String, labelPath: String): List<MnistDataset> = try {
            gzipStream(imagePath).use { imgIn ->
                gzipStream(labelPath).use { lblIn ->
                    imgIn.skipBytes(4)
                    lblIn.skipBytes(4)

                    val numOfImages = imgIn.readInt()
                    val height = imgIn.readInt()
                    val width = imgIn.readInt()
                    lblIn.readInt()

                    val numOfPixel = height * width

                    List(numOfImages) {
                        MnistDataset(
                            pixels = List(numOfPixel) { imgIn.readUnsignedByte().toFloat() / 255f },
                            label = lblIn.readUnsignedByte(),
                        )
                    }
                }
            }
        } catch (e: Exception) {
            println("resource/mnistにMNISTデータセットを入れてください")
            throw e
        }

        private fun gzipStream(path: String): DataInputStream = DataInputStream(GZIPInputStream(File(path).inputStream()))
    }
}
