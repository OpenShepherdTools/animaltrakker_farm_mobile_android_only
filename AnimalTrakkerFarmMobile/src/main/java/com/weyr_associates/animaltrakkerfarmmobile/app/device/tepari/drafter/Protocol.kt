package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.transform
import java.nio.ByteBuffer

class Partial(
    val buffer: ByteArray,
    val count: Int
)

data class Envelope(
    val open: Char,
    val close: Char
) {
    fun stuffWith(message: String): String {
        return "${open}${message}${close}"
    }
}

data class Message(
    val type: Type,
    val content: String
) {
    enum class Type {
        PROTOCOL,
        INCOMPLETE
    }
}

object Protocol {

    val ENVELOPE_BRACKETS = Envelope('[', ']')
    val ENVELOPE_BRACES = Envelope('{', '}')
    val ENVELOPE_ANGLES = Envelope('<', '>')

    const val CARRIAGE_RETURN = '\r'
    const val LINE_FEED = '\n'

    const val RUNNING_MAX_LENGTH = 512

    object Messages {
        const val MODEL_QUERY = "{ZN}"
        const val MODEL_RESPONSE = "[3000]"

        const val EVENT_TARGET_CLAMPED = "{RH}"
        const val EVENT_TARGET_RECLAMPED = "{RR}"
        const val EVENT_TARGET_RELEASED = "{RD}"

        const val EVENT_GATE_OPENED_PREFIX = "[GN"
        const val EVENT_GATE_OPENED_SUFFIX = "]"

        fun makeOpenGateMessage(gateNumber: Int): String {
            return ENVELOPE_BRACKETS.stuffWith("$gateNumber")
        }
    }

    fun messageParser(partials: Flow<Partial>): Flow<Message> {

        val running = StringBuilder()
        var hasPendingCarriageReturn = false

        fun consumePendingCarriageReturn() {
            if (hasPendingCarriageReturn) {
                running.append(CARRIAGE_RETURN)
                hasPendingCarriageReturn = false
            }
        }

        fun captureRunningAsIncomplete(): String {
            consumePendingCarriageReturn()
            return running.toString().also {
                running.clear()
            }
        }

        fun captureRunningAsProtocolMessage(): String {
            hasPendingCarriageReturn = false
            return running.toString().also  {
                running.clear()
            }
        }

        return partials.transform { partial ->

            val byteBuffer = ByteBuffer.wrap(partial.buffer, 0, partial.count)
            val partialString = Charsets.US_ASCII.decode(byteBuffer)

            partialString.forEach { value ->

                // Determine if the current character value is special
                val isCarriageReturn = value == CARRIAGE_RETURN
                val isLineFeed = value == LINE_FEED

                if (isCarriageReturn) {
                    consumePendingCarriageReturn()
                    hasPendingCarriageReturn = true
                } else if (isLineFeed && hasPendingCarriageReturn) {
                    val outOfBand = captureRunningAsProtocolMessage()
                    outOfBand.takeIf { it.isNotEmpty() }?.let { content ->
                        emit(Message(Message.Type.PROTOCOL, content))
                    }
                } else {
                    consumePendingCarriageReturn()
                    running.append(value)
                    if (RUNNING_MAX_LENGTH <= running.count()) {
                        val content = captureRunningAsIncomplete()
                        emit(Message(Message.Type.INCOMPLETE, content))
                    }
                }
            }
        }
    }
}
