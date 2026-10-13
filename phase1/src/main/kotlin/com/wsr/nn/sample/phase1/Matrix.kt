package com.wsr.nn.sample.phase1

class Matrix(val rows: Int, val cols: Int, val value: FloatArray) {
    init {
        require(rows * cols == value.size)
    }

    operator fun get(i: Int, j: Int): Float = value[i * cols + j]
    operator fun set(i: Int, j: Int, v: Float) {
        value[i * cols + j] = v
    }

    companion object
}

fun Matrix.toVector() = Vector(value = value)

operator fun Float.times(other: Matrix): Matrix {
    val result = FloatArray(other.rows * other.cols)
    for (ni in result.indices) result[ni] = this * other.value[ni]
    return Matrix(rows = other.rows, cols = other.cols, value = result)
}

operator fun Matrix.minus(other: Matrix): Matrix {
    require(rows == other.rows && cols == other.cols)
    val result = FloatArray(rows * cols)
    for (ni in result.indices) result[ni] = value[ni] - other.value[ni]
    return Matrix(rows = rows, cols = cols, value = result)
}

fun Matrix.matMul(other: Matrix): Matrix {
    require(cols == other.rows)

    val n = this.rows
    val m = other.cols
    val k = cols
    val result = Matrix(rows = n, cols = m, value = FloatArray(n * m))
    for (ni in 0 until n) {
        for (nj in 0 until m) {
            var acc = 0f
            for (nk in 0 until k) acc += this[ni, nk] * other[nk, nj]
            result[ni, nj] = acc
        }
    }
    return result
}
