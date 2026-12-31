package serializer

import dev.s7a.ktconfig.serializer.UShortSerializer
import testNegativeUnsignedValue
import testSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

class UShortSerializerTest {
    @Test
    fun testZero() = testSerializer(0u.toUShort(), UShortSerializer)

    @Test
    fun testNegativeZero() {
        assertEquals(0u.toUShort(), UShortSerializer.deserialize("-0.0"))
    }

    @Test
    fun testPositive() = testSerializer(UShort.MAX_VALUE, UShortSerializer)

    @Test
    fun testNegative() = testNegativeUnsignedValue(UShortSerializer)

    @Test
    fun testNormal() = testSerializer(42u.toUShort(), UShortSerializer)
}
