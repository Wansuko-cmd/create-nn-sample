package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Matrix
import com.wsr.nn.sample.phase1.Vector
import kotlin.random.Random

class Network(val computes: List<Compute>, val output: SigmoidWithLoss) {
    fun expect(input: Vector) = computes
        .fold(input) { acc, compute -> compute.expect(acc) }
        .let { output.expect(it) }

    fun train(input: Vector, label: Vector) {
        val last = { acc: Vector -> output.train(acc, label) }
        val trainLambda = computes
            .reversed()
            .fold(last) { calcDelta, compute ->
                { acc: Vector -> compute.train(acc, calcDelta) }
            }
        trainLambda(input)
    }

    companion object {
        val random = Random(0)
    }
}

fun Vector.Companion.random(size: Int, from: Float, until: Float): Vector {
    val result = FloatArray(size) { Network.random.nextDouble(from = from.toDouble(), until = until.toDouble()).toFloat() }
    return Vector(value = result)
}

fun Matrix.Companion.random(rows: Int, cols: Int, from: Float, until: Float): Matrix {
    val result = FloatArray(rows * cols) { Network.random.nextDouble(from = from.toDouble(), until = until.toDouble()).toFloat() }
    return Matrix(rows = rows, cols = cols, value = result)
}
