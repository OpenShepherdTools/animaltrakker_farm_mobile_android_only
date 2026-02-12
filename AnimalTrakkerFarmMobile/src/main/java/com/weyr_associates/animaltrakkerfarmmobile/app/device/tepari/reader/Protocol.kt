package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Protocol.BYTE_ESCAPE_CODE
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Protocol.BYTE_FRAME_END
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Protocol.BYTE_FRAME_START
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Protocol.FRAME_INDEX_DATA_START
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Protocol.Payload.Type
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.transform
import java.io.ByteArrayOutputStream
import kotlin.experimental.and
import kotlin.experimental.or
import kotlin.experimental.xor

class Partial(
    val buffer: ByteArray,
    val count: Int
)

sealed interface Received {

    fun contents(): ByteArray

    class Message(
        val source: Byte,
        val destination: Byte,
        val command: Byte,
        data: ByteArray,
        val crc: Byte,
        payload: ByteArray
    ) : Received {

        private val data = data.copyOf()
        private val payload = payload.copyOf()

        fun data(): ByteArray = data.copyOf()
        fun payload(): ByteArray = payload.copyOf()
        override fun contents() = payload()

        val isCrcValid: Boolean by lazy {
            crc == Protocol.computeCRC(
                data = payload,
                start = Protocol.FRAME_INDEX_START,
                end = payload.size - Protocol.FRAME_END_OFFSET_CRC
            )
        }
    }

    class Slop(private val contents: ByteArray) : Received {
        override fun contents() = contents.copyOf()
    }

    companion object {

        fun create(payload: ByteArray): Received {

            if (payload.size < Protocol.MINIMUM_INCOMING_MSG_BYTE_COUNT) {
                return Slop(payload)
            }

            val startFrameByte = payload[Protocol.FRAME_INDEX_START]
            val endFrameByte = payload[payload.size - Protocol.FRAME_END_OFFSET_END]
            val escapeByte = payload[payload.size - Protocol.FRAME_END_OFFSET_ESCAPE]

            if (startFrameByte == BYTE_FRAME_START &&
                escapeByte == BYTE_ESCAPE_CODE &&
                endFrameByte == BYTE_FRAME_END) {

                val srcAddrByte = payload[Protocol.FRAME_INDEX_ADDR_SRC]
                val dstAddrByte = payload[Protocol.FRAME_INDEX_ADDR_DST]
                val cmdByte = payload[Protocol.FRAME_INDEX_COMMAND]
                val indexDataStart = FRAME_INDEX_DATA_START
                val indexDataEnd = payload.size - Protocol.FRAME_END_OFFSET_ESCAPE
                val hasData = FRAME_INDEX_DATA_START < (indexDataEnd)
                val data = if (!hasData) byteArrayOf()
                    else payload.sliceArray(indexDataStart until indexDataEnd)
                val dataUnescaped = data.unescape()
                val crcByte = payload[payload.size - Protocol.FRAME_END_OFFSET_CRC]

                return Message(
                    source = srcAddrByte,
                    destination = dstAddrByte,
                    command = cmdByte,
                    data = dataUnescaped,
                    crc = crcByte,
                    payload
                )
            }
            return Slop(payload)
        }

        fun slop(payload: ByteArray): Slop {
            return Slop(payload)
        }
    }
}

enum class Mode(val register: Byte) {
    MASTER(Protocol.BYTE_CONFIG_MODE_MASTER),
    SLAVE_CONTINUOUS(Protocol.BYTE_CONFIG_MODE_SLAVE_CONTINUOUS),
    SLAVE_REQUEST(Protocol.BYTE_CONFIG_MODE_SLAVE_REQUEST);

    companion object {
        fun fromConfigRegister(register: Byte): Mode? {
            return entries.firstOrNull { it.register == register }
        }
    }
}

object Protocol {

    // [STX][DST][SRC][DATA][CRC][ETX]

    // FRAMING

    const val BYTE_FRAME_START = 0x02.toByte()  // STX
    const val BYTE_FRAME_END = 0x03.toByte()    // ETX
    const val BYTE_ESCAPE_CODE = 0x10.toByte()  // DLE

    // ADDRESSING

    const val BYTE_ADDR_DFLT = 0x01.toByte()    // Default Address
    const val BYTE_ADDR_BCAST = 0xFF.toByte()  // Broadcast Address
    const val BYTE_ADDR_HOST = 0xF0.toByte()    // Host Address

    // COMMANDS

    const val BYTE_CMD_GET_CONFIG = 0x29.toByte()  // Get_Config
    const val BYTE_CMD_SET_CONFIG = 0x28.toByte()  // Set_Config

    const val BYTE_CONFIG_REG_MODE = 0x31.toByte() // Config Register Mode
    const val BYTE_CONFIG_MODE_MASTER = 0x00.toByte()
    const val BYTE_CONFIG_MODE_SLAVE_CONTINUOUS = 0x01.toByte()
    const val BYTE_CONFIG_MODE_SLAVE_REQUEST = 0x02.toByte()

    const val BYTE_CONFIG_REG_EID_FORMAT = 0x32.toByte() // Config Register EID Format
    const val BYTE_CONFIG_EID_FORMAT_FRAMED_ASCII = 0x01.toByte() // ASCII Notation

    const val BYTE_CONFIG_REG_EID_TIMEOUT = 0x34.toByte()

    const val BYTE_CMD_GET_VERSION = 0x09.toByte() // Get_Version

    const val BYTE_CMD_GET_EID = 0x22.toByte() // Get_Single_ID
    const val BYTE_CMD_REC_EID = 0x23.toByte() // ID Message

    // RESPONSES

    const val BYTE_ACK = 0x06.toByte() // ACK
    const val BYTE_NAK = 0x15.toByte() // NAK

    // NOTIFICATIONS

    const val BYTE_ID_MSG = 0x23.toByte() // ID_message

    // PRE-CANNED COMMANDS

    val CMD_GET_VERSION = byteArrayOf(
        BYTE_FRAME_START,
        BYTE_ADDR_BCAST,      // DST
        BYTE_ADDR_HOST,       // SRC
        BYTE_CMD_GET_VERSION, // CMD
        0x4b.toByte(),        // CRC
        BYTE_FRAME_END
    )

    val CMD_GET_MODE = byteArrayOf(
        BYTE_FRAME_START,
        BYTE_ADDR_DFLT,        // DST
        BYTE_ADDR_HOST,        // SRC
        BYTE_CMD_GET_CONFIG,   // CMD
        BYTE_CONFIG_REG_MODE,  // CMD
        0x63.toByte(),         // CRC
        BYTE_FRAME_END
    )

    val CMD_GET_SINGLE_ID = byteArrayOf(
        BYTE_FRAME_START,
        BYTE_ADDR_BCAST,
        BYTE_ADDR_HOST,
        BYTE_CMD_GET_EID,
        0x7a.toByte(),
        BYTE_FRAME_END
    )

    fun makeSetModeCommand(mode: Mode): ByteArray {
        val checkedPart = byteArrayOf(
            BYTE_FRAME_START,
            BYTE_ADDR_BCAST,
            BYTE_ADDR_HOST,
            BYTE_CMD_SET_CONFIG,
            BYTE_CONFIG_REG_MODE
        ) + when (mode) {
            Mode.SLAVE_REQUEST -> byteArrayOf(BYTE_ESCAPE_CODE, mode.register)
            else -> byteArrayOf(mode.register)
        }
        val crc = computeCRC(checkedPart)
        return checkedPart + crc + BYTE_FRAME_END
    }

    fun makeSetFormatToFramedEID(): ByteArray {
        return Payload.make {
            destination = BYTE_ADDR_BCAST
            source = BYTE_ADDR_HOST
            type = Type.CMD
            command = BYTE_CMD_SET_CONFIG
            data {
                add(BYTE_CONFIG_REG_EID_FORMAT)
                add(BYTE_CONFIG_EID_FORMAT_FRAMED_ASCII)
            }
        }
    }

    fun makeSetEIDTimeout(timeoutMilliseconds: Int): ByteArray {
        return Payload.make {
            destination = BYTE_ADDR_BCAST
            source = BYTE_ADDR_HOST
            type = Type.CMD
            command = BYTE_CMD_SET_CONFIG
            data {
                add(BYTE_CONFIG_REG_EID_TIMEOUT)
                add((timeoutMilliseconds / 100).toByte())
            }
        }
    }

    // LIMITS

    const val MINIMUM_INCOMING_MSG_BYTE_COUNT = 7
    const val MAXIMUM_RUNNING_MSG_BYTE_COUNT = 128

    // INDICES AND OFFSETS

    const val FRAME_INDEX_START = 0
    const val FRAME_INDEX_ADDR_DST = 1
    const val FRAME_INDEX_ADDR_SRC = 2
    const val FRAME_INDEX_COMMAND = 3
    const val FRAME_INDEX_DATA_START = 4
    const val FRAME_END_OFFSET_END = 1
    const val FRAME_END_OFFSET_CRC = 2
    const val FRAME_END_OFFSET_ESCAPE = 3

    const val DATA_ID_INDEX_ID_LENGTH = 0
    const val DATA_ID_INDEX_ID_START = 1
    const val DATA_ID_INDEX_TYPE_START_OFFSET = 1
    const val DATA_ID_INDEX_TIMESTAMP_START_OFFSET = 1

    object Payload {

        enum class Type {
            CMD,
            ACK,
            NAK
        }

        interface Builder {
            var destination: Byte
            var source: Byte
            var command: Byte
            var type: Type
            fun data(builderAction: DataBuilder.() -> Unit)
        }

        interface DataBuilder {
            fun add(byte: Byte)
            fun add(bytes: ByteArray)
        }

        private class DataBuilderImpl : DataBuilder {
            private val buffer = ByteArrayOutputStream()
            override fun add(byte: Byte) {
                buffer.write(byte.toInt())
            }
            override fun add(bytes: ByteArray) {
                buffer.write(bytes)
            }
            fun build(): ByteArray {
                return buffer.toByteArray()
            }
        }

        private class BuilderImpl : Builder {

            private val dataBuilderImpl = DataBuilderImpl()

            override var destination: Byte = BYTE_ADDR_DFLT
            override var source: Byte = BYTE_ADDR_HOST
            override var type: Type = Type.CMD
            override var command: Byte = BYTE_CMD_GET_VERSION

            override fun data(builderAction: DataBuilder.() -> Unit) {
                builderAction(dataBuilderImpl)
            }

            fun build(): ByteArray {
                val buffer = ByteArrayOutputStream()
                buffer.write(BYTE_FRAME_START)
                buffer.write(destination)
                buffer.write(source)
                buffer.write(when(type) {
                    Type.CMD -> command
                    Type.ACK -> BYTE_ACK
                    Type.NAK -> BYTE_NAK
                })
                if (type != Type.CMD) {
                    buffer.writeWithEscapes(command)
                }
                val dataBuffer = dataBuilderImpl.build()
                dataBuffer.forEach {
                    buffer.writeWithEscapes(it)
                }
                if (type != Type.CMD) {
                    buffer.write(BYTE_ESCAPE_CODE)
                }
                val checkedBuffer = buffer.toByteArray()
                val crc = computeCRC(checkedBuffer)
                return checkedBuffer + crc + BYTE_FRAME_END
            }
        }

        fun make(builderAction: Builder.() -> Unit): ByteArray {
            return BuilderImpl().apply(builderAction).build()
        }
    }

    fun computeCRC(data: ByteArray, start: Int = 0, end: Int = data.size): Byte {
        var crc = 0x00.toByte()
        for (index: Int in start until end) {
            var byte = data[index];
            repeat(times = 8) {
                if (((crc and 0x01.toByte()) xor (byte and 0x01.toByte())) != 0x00.toByte()) {
                    crc = crc xor 0x70.toByte()
                    crc = crc.toInt().shr(1).toByte()
                    crc = crc or 0x80.toByte()
                } else {
                    crc = crc.toInt().shr(1).toByte()
                    crc = crc and 0x7F.toByte()
                }
                byte = byte.toInt().shr(1).toByte()
            }
        }
        return crc
    }

    private enum class Reading {
        FRAME,
        SLOP
    }

    private class ParseContext {
        private val buffer = ByteArrayOutputStream()

        var isReading = Reading.SLOP
        var isEscaped = false

        val byteCount: Int
            get() = buffer.size() + if (isEscaped) 1 else 0

        fun consume(byte: Byte) {
            consumeEscapeIfEscaped()
            buffer.write(byte.toInt())
        }

        fun capture(): ByteArray {
            consumeEscapeIfEscaped()
            return buffer.toByteArray().also {
                buffer.reset()
            }
        }

        private fun consumeEscapeIfEscaped() {
            if (isEscaped) {
                buffer.write(BYTE_ESCAPE_CODE.toInt())
                isEscaped = false
            }
        }
    }

    fun messageParser(partials: Flow<Partial>): Flow<Received> {

        val ctx = ParseContext()

        return partials.transform { partial ->
            val received = partial.buffer.sliceArray(0 until partial.count)
            received.forEach { byte ->
                if (byte == BYTE_ESCAPE_CODE) {
                    if (ctx.isEscaped) {
                        ctx.consume(byte)
                    } else {
                        ctx.isEscaped = true
                    }
                }
                else if (byte == BYTE_FRAME_START) {
                    if (ctx.isEscaped) {
                        ctx.consume(byte)
                    } else {
                        if (0 < ctx.byteCount) {
                            emit(Received.create(ctx.capture()))
                        }
                        ctx.consume(byte)
                        ctx.isReading = Reading.FRAME
                    }
                } else if (byte == BYTE_FRAME_END) {
                    if (ctx.isEscaped || ctx.isReading == Reading.SLOP) {
                        ctx.consume(byte)
                    } else {
                        ctx.consume(byte)
                        emit(Received.create(ctx.capture()))
                        ctx.isReading = Reading.SLOP
                    }
                } else {
                    ctx.consume(byte)
                }
                if (MAXIMUM_RUNNING_MSG_BYTE_COUNT <= ctx.byteCount) {
                    emit(Received.slop(ctx.capture()))
                    ctx.isReading = Reading.SLOP
                }
            }
        }
    }
}

/**
 * Produces a new [ByteArray] that includes prefixes
 * each control byte ([Protocol.BYTE_FRAME_START], [Protocol.BYTE_FRAME_END],
 * and [Protocol.BYTE_ESCAPE_CODE]) with an instance of the
 * [Protocol.BYTE_ESCAPE_CODE] byte.
 */
fun ByteArray.escape(): ByteArray {
    val buffer = ByteArrayOutputStream()
    forEach { buffer.writeWithEscapes(it) }
    return buffer.toByteArray()
}

/**
 * Produces a new [ByteArray] that removes prefixes
 * occurring before each control byte ([Protocol.BYTE_FRAME_START],
 * [Protocol.BYTE_FRAME_END], and [Protocol.BYTE_ESCAPE_CODE]).
 *
 * Throws [IllegalStateException] if a non-control byte
 * occurs after the escape byte or if a control byte
 * appears without an escape byte preceding it.
 */
fun ByteArray.unescape(): ByteArray {
    return if (isEmpty()) byteArrayOf() else {
        val dataBuffer = ByteArrayOutputStream()
        var isEscaped = false
        //This whole forEach loop needs to be extracted
        //ideally we have methods to escape and unescape
        //a byte array.
        forEach { byte ->
            if (isEscaped) {
                when (byte) {
                    BYTE_FRAME_START,
                    BYTE_FRAME_END,
                    BYTE_ESCAPE_CODE -> {
                        dataBuffer.write(byte.toInt())
                        isEscaped = false
                    }
                    else -> {
                        throw IllegalStateException("Escape is applied to a byte that is not a control byte.")
                    }
                }
            } else {
                when (byte) {
                    BYTE_ESCAPE_CODE -> {
                        isEscaped = true
                    }
                    BYTE_FRAME_START, BYTE_FRAME_END -> {
                        throw IllegalStateException("Control byte encountered without an escape byte prefix.")
                    }
                    else -> {
                        dataBuffer.write(byte.toInt())
                    }
                }
            }
        }
        dataBuffer.toByteArray()
    }
}

/**
 * Writes the given byte, possibly preceding it
 * with an escape byte ([Protocol.BYTE_ESCAPE_CODE])
 * if the byte is a control byte ([Protocol.BYTE_FRAME_START],
 * [Protocol.BYTE_FRAME_END], and [Protocol.BYTE_ESCAPE_CODE]).
 */
fun ByteArrayOutputStream.writeWithEscapes(byte: Byte) {
    when (byte) {
        BYTE_FRAME_START, BYTE_FRAME_END, BYTE_ESCAPE_CODE -> {
            write(BYTE_ESCAPE_CODE)
            write(byte)
        }
        else -> write(byte)
    }
}

/**
 * Helper to avoid writing the integer conversion
 * on every call.
 */
fun ByteArrayOutputStream.write(byte: Byte) {
    write(byte.toInt())
}
