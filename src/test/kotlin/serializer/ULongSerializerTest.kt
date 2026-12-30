package serializer

import dev.s7a.ktconfig.serializer.ULongSerializer
import testSerializer
import java.math.BigInteger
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
            expectedYaml =
                """
                test: '18446744073709551615'

                """.trimIndent(),
        )

    @Test
    fun testNormal() = testSerializer(42uL, ULongSerializer)

    @Test
    fun testEncodeMax() {
        assertEquals(BigInteger("18446744073709551615"), ULongSerializer.encode(ULong.MAX_VALUE))
    }

    @Test
    fun testDeserializeLegacySignedValue() {
        assertEquals(ULong.MAX_VALUE, ULongSerializer.deserialize("-1"))
    }
}
