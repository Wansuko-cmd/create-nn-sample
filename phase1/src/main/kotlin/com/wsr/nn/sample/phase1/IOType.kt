package com.wsr.nn.sample.phase1

import kotlin.math.exp

sealed interface IOType {
    class D1(val value: FloatArray) : IOType {
        val size = value.size

        operator fun get(i: Int): Float = value[i]
        operator fun set(i: Int, v: Float) {
            value[i] = v
        }

        fun toD2(rows: Int, cols: Int) = D2(rows = rows, cols = cols, value = value)

        companion object
    }

    class D2(val rows: Int, val cols: Int, val value: FloatArray) : IOType {
        init {
            require(rows * cols == value.size)
        }

        operator fun get(i: Int, j: Int): Float = value[i * cols + j]
        operator fun set(i: Int, j: Int, v: Float) {
            value[i * cols + j] = v
        }

        fun toD1() = D1(value = value)

        companion object
    }
}

operator fun Float.minus(other: IOType.D1): IOType.D1 {
    val result = FloatArray(other.size)
    for (ni in 0 until other.size) result[ni] = this - other[ni]
    return IOType.D1(value = result)
}

operator fun Float.times(other: IOType.D1): IOType.D1 {
    val result = FloatArray(other.size)
    for (ni in 0 until other.size) result[ni] = this * other[ni]
    return IOType.D1(value = result)
}

operator fun Float.times(other: IOType.D2): IOType.D2 {
    val result = FloatArray(other.rows * other.cols)
    for (ni in result.indices) result[ni] = this * other.value[ni]
    return IOType.D2(rows = other.rows, cols = other.cols, value = result)
}

operator fun IOType.D1.plus(other: IOType.D1): IOType.D1 {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] + other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D1.minus(other: IOType.D1): IOType.D1 {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D1.times(other: IOType.D1): IOType.D1 {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] * other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D2.minus(other: IOType.D2): IOType.D2 {
    require(rows == other.rows && cols == other.cols)
    val result = FloatArray(rows * cols)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return IOType.D2(rows = rows, cols = cols, value = result)
}

fun IOType.D1.exp(): IOType.D1 {
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = exp(value[ni])
    return IOType.D1(value = result)
}

fun IOType.D1.sigmoid(): IOType.D1 {
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = 1f / (1 + exp(-value[ni]))
    return IOType.D1(value = result)
}

fun IOType.D2.matMul(other: IOType.D2): IOType.D2 {
    require(cols == other.rows)

    val n = this.rows
    val m = other.cols
    val k = cols
    val result = IOType.D2(rows = n, cols = m, value = FloatArray(n * m))
    for (ni in 0 until n) {
        for (nj in 0 until m) {
            var acc = 0f
            for (nk in 0 until k) acc += this[ni, nk] * other[nk, nj]
            result[ni, nj] = acc
        }
    }
    return result
}
