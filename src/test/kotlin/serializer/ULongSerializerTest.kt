package serializer

import dev.s7a.ktconfig.serializer.ULongSerializer
import testSerializer
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalUnsignedTypes::class)
class ULongSerializerTest {
    @Test
    fun testZero() = testSerializer(0uL, ULongSerializer)

    @Test
    fun testMax() =
        testSerializer(
            ULong.MAX_VALUE,
            ULongSerializer,
            expectedYaml = "test: '18446744073709551615'\n",
        )

    @Test
    fun testPreviouslySavedSignedValue() {
        assertEquals(ULong.MAX_VALUE, ULongSerializer.deserialize("-1"))
    }

    @Test
    fun testNormal() = testSerializer(42uL, ULongSerializer)
}
