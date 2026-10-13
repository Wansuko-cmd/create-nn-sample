package com.wsr.nn.sample.phase1

import kotlin.math.exp

class Vector(val value: FloatArray) {
    val size = value.size

    operator fun get(i: Int): Float = value[i]
    operator fun set(i: Int, v: Float) {
        value[i] = v
    }

    companion object
}

fun Vector.toMatrix(rows: Int, cols: Int) = Matrix(rows = rows, cols = cols, value = value)

operator fun Float.minus(other: Vector): Vector {
    val result = FloatArray(other.size)
    for (ni in 0 until other.size) result[ni] = this - other[ni]
    return Vector(value = result)
}

operator fun Float.times(other: Vector): Vector {
    val result = FloatArray(other.size)
    for (ni in 0 until other.size) result[ni] = this * other[ni]
    return Vector(value = result)
}

operator fun Vector.plus(other: Vector): Vector {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] + other.value[ni]
    return Vector(value = result)
}

operator fun Vector.minus(other: Vector): Vector {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return Vector(value = result)
}

operator fun Vector.times(other: Vector): Vector {
    require(size == other.size)
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = value[ni] * other.value[ni]
    return Vector(value = result)
}

fun Vector.exp(): Vector {
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = exp(value[ni])
    return Vector(value = result)
}

fun Vector.sigmoid(): Vector {
    val result = FloatArray(size)
    for (ni in result.indices) result[ni] = 1f / (1 + exp(-value[ni]))
    return Vector(value = result)
}
