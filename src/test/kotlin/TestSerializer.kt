import dev.s7a.ktconfig.KtConfigLoader
import dev.s7a.ktconfig.exception.InvalidFormatException
import dev.s7a.ktconfig.serializer.MapSerializer
import dev.s7a.ktconfig.serializer.Serializer
import dev.s7a.ktconfig.serializer.StringSerializer
import org.bukkit.configuration.file.YamlConfiguration
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

fun testConfiguration(block: (configuration: YamlConfiguration) -> Unit) =
    block(
        YamlConfiguration().apply {
            options().pathSeparator(KtConfigLoader.PATH_SEPARATOR)
        },
    )

fun testNegativeUnsignedValue(serializer: Serializer<*>) {
    listOf(-2, "-1", -0.5, "-1E-400", "-18446744073709551616").forEach { value ->
        assertFailsWith<InvalidFormatException>("Expected $value to be rejected") {
            serializer.deserialize(value)
        }
    }
}

private fun <T> testSerializerKey(
    expected: T,
    serializer: Serializer.Keyable<T>,
    assert: (Map<T, String>, Map<T, String>) -> Unit = { expected, actual -> assertEquals(expected, actual) },
) = testConfiguration { configuration ->
    val path = "test"
    val value = "test"
    val mapSerializer = MapSerializer(serializer, StringSerializer)
    val mapExpected = mapOf(expected to value)
    mapSerializer.set(configuration, path, mapExpected)
    val actual = mapSerializer.getOrThrow(configuration, path)
    assert(mapExpected, actual)
}

private fun <T> testSerializerValue(
    expected: T,
    serializer: Serializer<T>,
    expectedValues: Map<String, Any>? = null,
    expectedYaml: String? = null,
    assert: (T, T) -> Unit = { expected, actual -> assertEquals(expected, actual) },
) = testConfiguration { configuration ->
    val path = "test"
    serializer.set(configuration, path, expected)
    if (expectedValues != null) {
        assertEquals(expectedValues, configuration.getValues(false))
    }
    if (expectedYaml != null) {
        assertEquals(expectedYaml, configuration.saveToString())
    }
    val actual = serializer.getOrThrow(configuration, path)
    assert(expected, actual)
}

fun <T> testSerializer(
    expected: T,
    serializer: Serializer<T>,
    expectedValues: Map<String, Any>? = null,
    expectedYaml: String? = null,
    assert: (T, T) -> Unit = { expected, actual -> assertEquals(expected, actual) },
) {
    testSerializerValue(expected, serializer, expectedValues, expectedYaml, assert)
}

fun <T> testSerializer(
    expected: T,
    serializer: Serializer.Keyable<T>,
    expectedValues: Map<String, Any>? = null,
    expectedYaml: String? = null,
    assertKey: (Map<T, String>, Map<T, String>) -> Unit = { expected, actual -> assertEquals(expected, actual) },
    assertValue: (T, T) -> Unit = { expected, actual -> assertEquals(expected, actual) },
) {
    testSerializerKey(expected, serializer, assertKey)
    testSerializerValue(expected, serializer, expectedValues, expectedYaml, assertValue)
}

fun <T> testSerializer(
    expected: Array<T>,
    serializer: Serializer<Array<T>>,
    expectedValues: Map<String, Any>? = null,
    expectedYaml: String? = null,
) = testSerializerValue(expected, serializer, expectedValues, expectedYaml) { expected, actual ->
    fun <T> assertContentEqualsDeeply(
        expected: Array<T>,
        actual: Array<T>,
    ) {
        if (expected.firstOrNull() is Array<*>) {
            return expected.zip(actual).forEach { (a, b) ->
                if (a == null) {
                    assertNull(b)
                } else {
                    @Suppress("UNCHECKED_CAST")
                    assertContentEqualsDeeply(a as Array<T>, b as Array<T>)
                }
            }
        } else {
            assertContentEquals(expected, actual)
        }
    }

    assertContentEqualsDeeply(expected, actual)
}

fun testSerializer(
    expected: BooleanArray,
    serializer: Serializer<BooleanArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: CharArray,
    serializer: Serializer<CharArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: FloatArray,
    serializer: Serializer<FloatArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: DoubleArray,
    serializer: Serializer<DoubleArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: ByteArray,
    serializer: Serializer<ByteArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: IntArray,
    serializer: Serializer<IntArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: LongArray,
    serializer: Serializer<LongArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

fun testSerializer(
    expected: ShortArray,
    serializer: Serializer<ShortArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

@OptIn(ExperimentalUnsignedTypes::class)
fun testSerializer(
    expected: UByteArray,
    serializer: Serializer<UByteArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

@OptIn(ExperimentalUnsignedTypes::class)
fun testSerializer(
    expected: UIntArray,
    serializer: Serializer<UIntArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

@OptIn(ExperimentalUnsignedTypes::class)
fun testSerializer(
    expected: ULongArray,
    serializer: Serializer<ULongArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}

@OptIn(ExperimentalUnsignedTypes::class)
fun testSerializer(
    expected: UShortArray,
    serializer: Serializer<UShortArray>,
) = testSerializerValue(expected, serializer) { expected, actual ->
    assertContentEquals(expected, actual)
}
