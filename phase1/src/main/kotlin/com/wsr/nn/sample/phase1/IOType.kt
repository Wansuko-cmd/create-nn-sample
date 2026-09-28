package com.wsr.nn.sample.phase1

import kotlin.math.exp

sealed interface IOType {
    class D1(val value: FloatArray) : IOType {
        val i = value.size

        operator fun get(i: Int): Float = value[i]
        operator fun set(i: Int, v: Float) {
            value[i] = v
        }

        fun toD2(i: Int, j: Int) = D2(i = i, j = j, value = value)

        companion object
    }

    class D2(val i: Int, val j: Int, val value: FloatArray) : IOType {
        init {
            require(i * j == value.size)
        }

        operator fun get(i: Int, j: Int): Float = value[i * this.j + j]
        operator fun set(i: Int, j: Int, v: Float) {
            value[i * this.j + j] = v
        }

        fun toD1() = D1(value = value)

        companion object
    }
}

operator fun Float.minus(other: IOType.D1): IOType.D1 {
    val result = FloatArray(other.i)
    for (ni in 0 until other.i) result[ni] = this - other[ni]
    return IOType.D1(value = result)
}

operator fun Float.times(other: IOType.D1): IOType.D1 {
    val result = FloatArray(other.i)
    for (ni in 0 until other.i) result[ni] = this * other[ni]
    return IOType.D1(value = result)
}

operator fun Float.times(other: IOType.D2): IOType.D2 {
    val result = FloatArray(other.i * other.j)
    for (ni in result.indices) result[ni] = this * other.value[ni]
    return IOType.D2(i = other.i, j = other.j, value = result)
}

operator fun IOType.D1.plus(other: IOType.D1): IOType.D1 {
    require(i == other.i)
    val result = FloatArray(i)
    for (ni in result.indices) result[ni] = value[ni] + other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D1.minus(other: IOType.D1): IOType.D1 {
    require(i == other.i)
    val result = FloatArray(i)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D1.times(other: IOType.D1): IOType.D1 {
    require(i == other.i)
    val result = FloatArray(i)
    for (ni in result.indices) result[ni] = value[ni] * other.value[ni]
    return IOType.D1(value = result)
}

operator fun IOType.D2.minus(other: IOType.D2): IOType.D2 {
    require(i == other.i && j == other.j)
    val result = FloatArray(i * j)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return IOType.D2(i = i, j = j, value = result)
}

fun IOType.D1.exp(): IOType.D1 {
    val result = FloatArray(i)
    for (ni in result.indices) result[ni] = exp(value[ni])
    return IOType.D1(value = result)
}

fun IOType.D1.sigmoid(): IOType.D1 {
    val result = FloatArray(i)
    for (ni in result.indices) result[ni] = 1f / (1 + exp(-value[ni]))
    return IOType.D1(value = result)
}

fun IOType.D2.matMul(other: IOType.D2): IOType.D2 {
    require(this.j == other.i)

    val n = this.i
    val m = other.j
    val k = this.j
    val result = IOType.D2(i = n, j = m, value = FloatArray(n * m))
    for (ni in 0 until n) {
        for (nj in 0 until m) {
            var acc = 0f
            for (nk in 0 until k) acc += this[ni, nk] * other[nk, nj]
            result[ni, nj] = acc
        }
    }
    return result
}
