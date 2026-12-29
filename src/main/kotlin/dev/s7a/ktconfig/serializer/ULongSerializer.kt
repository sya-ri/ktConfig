package dev.s7a.ktconfig.serializer

/**
 * Serializer for [ULong] type.
 * Handles conversion between [ULong] values and YAML configuration using [Number] as base type.
 *
 * @since 2.0.0
 */
object ULongSerializer : TransformSerializer.Keyable<ULong, Number>(NumberSerializer) {
    override fun decode(value: Number) = value.toLong().toULong()

    override fun encode(value: ULong) = value.toLong()

    // Keep the unsigned decimal representation even when the value exceeds Long.MAX_VALUE.
    override fun serialize(value: ULong) = value.toString()
}
