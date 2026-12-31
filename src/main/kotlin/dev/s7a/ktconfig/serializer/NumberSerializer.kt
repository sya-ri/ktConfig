package dev.s7a.ktconfig.serializer

import dev.s7a.ktconfig.exception.InvalidFormatException
import dev.s7a.ktconfig.exception.UnsupportedConvertException
import java.math.BigDecimal

/**
 * Serializer for handling [Number] type values.
 * Provides functionality to convert between [Number] objects and their string representations.
 *
 * **Note**: The [kotlin.Number] type is not supported as a direct serialization target because it lacks type safety
 * and could lead to precision loss when converting between different numeric types (e.g., [Long] to [Int],
 * [Double] to [Float]). Instead, use specific numeric types like [Int], [Long], [Double], etc.
 */
object NumberSerializer : Serializer.Keyable<Number> {
    private const val INFINITY = Double.POSITIVE_INFINITY.toString()
    private const val NEGATIVE_INFINITY = Double.NEGATIVE_INFINITY.toString()
    private const val NOT_A_NUMBER = Double.NaN.toString()
    private const val NEGATIVE_ZERO = (-0.0).toString()

    override fun deserialize(value: Any) =
        when (value) {
            is Number -> {
                value
            }

            is String -> {
                when (value) {
                    INFINITY -> Double.POSITIVE_INFINITY
                    NEGATIVE_INFINITY -> Double.NEGATIVE_INFINITY
                    NOT_A_NUMBER -> Double.NaN
                    NEGATIVE_ZERO -> -0.0
                    else -> BigDecimal(value)
                }
            }

            else -> {
                throw UnsupportedConvertException(value::class, Number::class)
            }
        }

    override fun serialize(value: Number) = value.toString()

    /**
     * Checks the sign before converting [value] to an unsigned integer.
     * A negative [BigDecimal] can round to zero when converted to [Double].
     *
     * @return The original number without loss of precision.
     * @throws InvalidFormatException if [value] is negative.
     */
    internal fun requireNonNegative(value: Number): Number {
        val isNegative =
            when (value) {
                is BigDecimal -> value.signum() < 0
                else -> value.toDouble() < 0.0
            }
        if (isNegative) {
            throw InvalidFormatException(value.toString(), "non-negative number")
        }
        return value
    }
}
