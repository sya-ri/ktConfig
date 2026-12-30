package roundtrip

import dev.s7a.ktconfig.KtConfig
import dev.s7a.ktconfig.KtConfigError
import dev.s7a.ktconfig.KtConfigResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalUnsignedTypes::class)
@KtConfig
data class ULongArrayRoundTrip(
    val value: ULongArray,
)

@OptIn(ExperimentalUnsignedTypes::class)
class ULongArrayRoundTripTest {
    @Test
    fun testRoundTrip() =
        assertULongArrayRoundTrip(
            ulongArrayOf(1u, 2u, ULong.MAX_VALUE),
            ULongArrayRoundTripLoader::saveToString,
            ULongArrayRoundTripLoader::loadFromString,
        )

    @Test
    fun testNegativeElement() {
        val result = ULongArrayRoundTripLoader.loadResultFromString("value: [0, '-2']")
        val error = assertIs<KtConfigResult.Failure>(result).errors.single()

        assertEquals("value", error.path)
        assertEquals(KtConfigError.Kind.InvalidFormat, error.kind)
    }
}
