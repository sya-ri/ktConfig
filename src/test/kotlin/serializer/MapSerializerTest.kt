package serializer

import dev.s7a.ktconfig.exception.InvalidFormatException
import dev.s7a.ktconfig.serializer.DoubleSerializer
import dev.s7a.ktconfig.serializer.IntSerializer
import dev.s7a.ktconfig.serializer.MapSerializer
import dev.s7a.ktconfig.serializer.StringSerializer
import dev.s7a.ktconfig.serializer.UByteSerializer
import testSerializer
import kotlin.test.Test
import kotlin.test.assertFailsWith

class MapSerializerTest {
    @Test
    fun testEmpty() =
        testSerializer(
            emptyMap<String, String>(),
            MapSerializer(StringSerializer, StringSerializer),
        )

    @Test
    fun testSingle() =
        testSerializer(
            mapOf("key" to "value"),
            MapSerializer(StringSerializer, StringSerializer),
        )

    @Test
    fun testMultiple() =
        testSerializer(
            mapOf("a" to "1", "b" to "2", "c" to "3"),
            MapSerializer(StringSerializer, StringSerializer),
        )

    @Test
    fun testIntMap() =
        testSerializer(
            mapOf(1 to "one", 2 to "two", 3 to "three"),
            MapSerializer(IntSerializer, StringSerializer),
        )

    @Test
    fun testSignedZeroKeys() =
        testSerializer(
            mapOf(-0.0 to "negative", 0.0 to "positive"),
            MapSerializer(DoubleSerializer, StringSerializer),
        )

    @Test
    fun testNegativeUnsignedKey() {
        val serializer = MapSerializer(UByteSerializer, StringSerializer)
        assertFailsWith<InvalidFormatException> {
            serializer.deserialize(mapOf("-2" to "negative", "254" to "positive"))
        }
    }

    @Test
    fun testNested() =
        testSerializer(
            mapOf("a" to mapOf(1 to "one", 2 to "two")),
            MapSerializer(StringSerializer, MapSerializer(IntSerializer, StringSerializer)),
        )

    @Test
    fun testNullableValues() =
        testSerializer(
            mapOf("a" to "1", "b" to null, "c" to "3"),
            MapSerializer.Nullable(StringSerializer, StringSerializer),
        )

    @Test
    fun testNestedNullable() =
        testSerializer(
            mapOf("a" to mapOf(1 to "one", 2 to null)),
            MapSerializer(StringSerializer, MapSerializer.Nullable(IntSerializer, StringSerializer)),
        )
}
