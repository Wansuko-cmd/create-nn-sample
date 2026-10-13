package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.Matrix
import com.wsr.nn.sample.phase1.Vector
import com.wsr.nn.sample.phase1.matMul
import com.wsr.nn.sample.phase1.minus
import com.wsr.nn.sample.phase1.times
import com.wsr.nn.sample.phase1.toMatrix
import com.wsr.nn.sample.phase1.toVector

class Affine(
    override val inputSize: Int,
    override val outputSize: Int,
    private var weight: Matrix = Matrix.random(rows = inputSize, cols = outputSize, from = -1f, until = 1f),
    private val lr: Float,
) : Compute {
    init {
        require(weight.rows == inputSize && weight.cols == outputSize)
    }

    override fun expect(input: Vector): Vector {
        // (1, 入力数)・(入力数, 出力数) = (1, 出力数)
        return input.toMatrix(rows = 1, cols = input.size).matMul(other = weight).toVector()
    }

    override fun train(
        input: Vector,
        calcDelta: (Vector) -> Vector,
    ): Vector {
        // (1, 入力数)・(入力数, 出力数) = (1, 出力数)
        val output = input.toMatrix(rows = 1, cols = input.size).matMul(other = weight).toVector()
        val delta = calcDelta(output)

        // (入力数, 出力数)・(出力数, 1) = (入力数, 1)
        val dx = weight.matMul(other = delta.toMatrix(rows = delta.size, cols = 1)).toVector()

        // (入力数, 1)・(1, 出力数) = (入力数, 出力数)
        val dw = input.toMatrix(rows = input.size, cols = 1).matMul(other = delta.toMatrix(rows = 1, cols = delta.size))
        weight -= lr * dw
        return dx
    }
}
