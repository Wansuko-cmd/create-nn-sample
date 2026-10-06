@file:Suppress("NonAsciiCharacters")

package com.wsr.nn.sample.phase1

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class IOTypeTest {
    @Test
    fun `D1のget=指定したindexの値を返す`() {
        val d1 = IOType.D1(floatArrayOf(1f, 2f, 3f))
        assertEquals(2f, d1[1])
    }

    @Test
    fun `D1のset=指定したindexの値を更新する`() {
        val d1 = IOType.D1(floatArrayOf(1f, 2f, 3f))
        d1[1] = 10f
        assertEquals(10f, d1[1])
    }

    @Test
    fun `D1のtoD2=指定した行数・列数のD2に変換する`() {
        val d1 = IOType.D1(floatArrayOf(1f, 2f, 3f, 4f))
        val d2 = d1.toD2(rows = 2, cols = 2)
        assertEquals(2, d2.rows)
        assertEquals(2, d2.cols)
        assertEquals(3f, d2[1, 0])
    }

    @Test
    fun `D2のget=指定した行・列の値を返す`() {
        val d2 = IOType.D2(rows = 2, cols = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        assertEquals(5f, d2[1, 1])
    }

    @Test
    fun `D2のset=指定した行・列の値を更新する`() {
        val d2 = IOType.D2(rows = 2, cols = 3, value = floatArrayOf(1f, 2f, 3f, 4f, 5f, 6f))
        d2[1, 1] = 10f
        assertEquals(10f, d2[1, 1])
    }

    @Test
    fun `D2のinit=rows×colsがvalueのサイズと一致しない場合は例外を投げる`() {
        assertFailsWith<IllegalArgumentException> {
            IOType.D2(rows = 2, cols = 3, value = floatArrayOf(1f, 2f))
        }
    }

    @Test
    fun `D2のtoD1=同じ値を持つD1に変換する`() {
        val d2 = IOType.D2(rows = 2, cols = 2, value = floatArrayOf(1f, 2f, 3f, 4f))
        val d1 = d2.toD1()
        assertEquals(4, d1.size)
        assertEquals(3f, d1[2])
    }
}
