package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType
import kotlin.random.Random

class Network(val computes: List<Compute>, val output: SigmoidWithLoss) {
    fun expect(input: IOType.D1) = computes
        .fold(input) { acc, compute -> compute.expect(acc) }
        .let { output.expect(it) }

    fun train(input: IOType.D1, label: IOType.D1) {
        val last = { acc: IOType.D1 -> output.train(acc, label) }
        val trainLambda = computes
            .reversed()
            .fold(last) { calcDelta, compute ->
                { acc: IOType.D1 -> compute.train(acc, calcDelta) }
            }
        trainLambda(input)
    }

    companion object {
        val random = Random(0)
    }
}

fun IOType.D1.Companion.random(i: Int, from: Float, until: Float): IOType.D1 {
    val result = FloatArray(i) { Network.random.nextDouble(from = from.toDouble(), until = until.toDouble()).toFloat() }
    return IOType.D1(value = result)
}

fun IOType.D2.Companion.random(i: Int, j: Int, from: Float, until: Float): IOType.D2 {
    val result = FloatArray(i * j) { Network.random.nextDouble(from = from.toDouble(), until = until.toDouble()).toFloat() }
    return IOType.D2(i = i, j = j, value = result)
}
