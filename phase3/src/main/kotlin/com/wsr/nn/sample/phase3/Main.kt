package com.wsr.nn.sample.phase3

import com.wsr.nn.sample.phase1.IOType
import com.wsr.nn.sample.phase2.Affine
import com.wsr.nn.sample.phase2.Bias
import com.wsr.nn.sample.phase2.Network
import com.wsr.nn.sample.phase2.Sigmoid
import com.wsr.nn.sample.phase2.SigmoidWithLoss

private const val TRAIN_IMAGE_PATH = "src/main/resources/train-images-idx3-ubyte.gz"
private const val TRAIN_LABEL_PATH = "src/main/resources/train-labels-idx1-ubyte.gz"
private const val TEST_IMAGE_PATH = "src/main/resources/t10k-images-idx3-ubyte.gz"
private const val TEST_LABEL_PATH = "src/main/resources/t10k-labels-idx1-ubyte.gz"

private const val LR = 0.005f
private const val HIDDEN = 32

fun main() {
    val train = MnistDataset.read(imagePath = TRAIN_IMAGE_PATH, labelPath = TRAIN_LABEL_PATH)
    val test = MnistDataset.read(imagePath = TEST_IMAGE_PATH, labelPath = TEST_LABEL_PATH)

    val network = Network(
        computes = listOf(
            Affine(inputI = 28 * 28, outputI = HIDDEN, lr = LR),
            Bias(inputI = HIDDEN, lr = LR),
            Sigmoid(inputI = HIDDEN),
            Affine(inputI = HIDDEN, outputI = 10, lr = LR),
            Bias(inputI = 10, lr = LR),
        ),
        output = SigmoidWithLoss(),
    )

    repeat(3) {
        println("epoch: $it")
        train.forEach { (pixels, label) ->
            val input = IOType.D1(pixels.toFloatArray())
            val label = IOType.D1(FloatArray(10) { if (it == label) 1f else 0f })
            network.train(input = input, label = label)
        }
    }

    var count = 0
    test.forEach { (pixels, label) ->
        val input = IOType.D1(pixels.toFloatArray())
        val expect = network.expect(input = input)
        if (expect.value.max() == expect[label]) count++
    }

    println(count / test.size.toFloat())
}
