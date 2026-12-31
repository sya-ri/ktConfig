package dev.s7a.ktconfig.serializer

/**
 * Serializer for [ULong] type.
 * Handles conversion between [ULong] values and YAML configuration using [Number] as base type.
 *
 * @since 2.0.0
 */
object ULongSerializer : TransformSerializer.Keyable<ULong, Number>(NumberSerializer) {
    override fun decode(value: Number) = NumberSerializer.requireNonNegative(value).toLong().toULong()

    override fun encode(value: ULong) = value.toBigInteger()
}
