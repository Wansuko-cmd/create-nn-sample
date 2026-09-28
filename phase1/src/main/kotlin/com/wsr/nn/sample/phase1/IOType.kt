package com.wsr.nn.sample.phase1

sealed interface IOType {
    class D1(val value: FloatArray) : IOType {
        val i = value.size

        operator fun get(i: Int): Float = value[i]
        operator fun set(i: Int, v: Float) {
            value[i] = v
        }

        fun toD2(i: Int, j: Int) = D2(i = i, j = j, value = value)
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
    }
}
