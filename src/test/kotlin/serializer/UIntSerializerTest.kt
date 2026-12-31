package serializer

import dev.s7a.ktconfig.serializer.UIntSerializer
import testNegativeUnsignedValue
import testSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

class UIntSerializerTest {
    @Test
    fun testZero() = testSerializer(0u, UIntSerializer)

    @Test
    fun testNegativeZero() {
        assertEquals(0u, UIntSerializer.deserialize("-0.0"))
    }

    @Test
    fun testPositive() = testSerializer(UInt.MAX_VALUE, UIntSerializer)

    @Test
    fun testNegative() = testNegativeUnsignedValue(UIntSerializer)

    @Test
    fun testNormal() = testSerializer(42u, UIntSerializer)
}
