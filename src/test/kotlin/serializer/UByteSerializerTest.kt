package serializer

import dev.s7a.ktconfig.serializer.UByteSerializer
import testNegativeUnsignedValue
import testSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

class UByteSerializerTest {
    @Test
    fun testZero() = testSerializer(0u.toUByte(), UByteSerializer)

    @Test
    fun testNegativeZero() {
        assertEquals(0u.toUByte(), UByteSerializer.deserialize("-0.0"))
    }

    @Test
    fun testPositive() = testSerializer(UByte.MAX_VALUE, UByteSerializer)

    @Test
    fun testNegative() = testNegativeUnsignedValue(UByteSerializer)

    @Test
    fun testNormal() = testSerializer(42u.toUByte(), UByteSerializer)
}
