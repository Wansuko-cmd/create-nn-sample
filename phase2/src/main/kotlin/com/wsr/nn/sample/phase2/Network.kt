package com.wsr.nn.sample.phase2

import com.wsr.nn.sample.phase1.IOType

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
}
