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
        OUTOFBAND,
        INCOMPLETE
    }
}

object Protocol {

    val ENVELOPE_BRACKETS = Envelope('[', ']')
    val ENVELOPE_BRACES = Envelope('{', '}')
    val ENVELOPE_ANGLES = Envelope('<', '>')

    val ENVELOPES = arrayOf(ENVELOPE_BRACKETS, ENVELOPE_BRACES, ENVELOPE_ANGLES)

    const val CARRIAGE_RETURN = '\r'
    const val LINE_FEED = '\n'

    const val RUNNING_MAX_LENGTH = 512

    fun envelopeThatOpensWith(char: Char) = ENVELOPES.firstOrNull { it.open == char }
    fun envelopeThatClosesWith(char: Char) = ENVELOPES.firstOrNull { it.close == char }

    object Messages {
        const val MODEL_QUERY = "{ZN}"
        const val MODEL_RESPONSE = "[3000]"

        const val EVENT_TARGET_CLAMPED = "{RH}"
        const val EVENT_TARGET_RECLAMPED = "{RR}"
        const val EVENT_TARGET_RELEASED = "{RD}"

        fun makeOpenGateMessage(gateNumber: Int): String {
            return ENVELOPE_BRACKETS.stuffWith("$gateNumber")
        }
    }

    fun messageParser(partials: Flow<Partial>): Flow<Message> {

        val running = StringBuilder()
        var currentEnvelope: Envelope? = null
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

        fun captureRunningAsOutOfBand(): String {
            hasPendingCarriageReturn = false
            return running.toString().also  {
                running.clear()
            }
        }

        fun openEnvelopAtIndex(envelope: Envelope): String {
            consumePendingCarriageReturn()
            return captureRunningAsIncomplete().also {
                running.append(envelope.open)
                currentEnvelope = envelope
            }
        }

        fun closeEnvelopeWithValueAtIndex(value: Char): String {
            return running.append(value).toString().also {
                running.clear()
                currentEnvelope = null
            }
        }

        return partials.transform { partial ->

            val byteBuffer = ByteBuffer.wrap(partial.buffer, 0, partial.count)
            val partialString = Charsets.US_ASCII.decode(byteBuffer)

            partialString.forEachIndexed { index, value ->

                // Determine if the current character value is special
                val valueOpensEnvelope = envelopeThatOpensWith(value)
                val valueClosesEnvelope = envelopeThatClosesWith(value)
                val isCarriageReturn = value == CARRIAGE_RETURN
                val isLineFeed = value == LINE_FEED

                if (valueOpensEnvelope != null) {
                    val incomplete = openEnvelopAtIndex(valueOpensEnvelope)
                    incomplete.takeIf { it.isNotEmpty() }?.let { content ->
                        emit(Message(Message.Type.INCOMPLETE, content))
                    }
                } else if (valueClosesEnvelope != null && valueClosesEnvelope == currentEnvelope) {
                    val content = closeEnvelopeWithValueAtIndex(value)
                    emit(Message(Message.Type.PROTOCOL, content))
                } else if (isCarriageReturn && currentEnvelope == null) {
                    consumePendingCarriageReturn()
                    hasPendingCarriageReturn = true
                } else if (isLineFeed && hasPendingCarriageReturn) {
                    val outOfBand = captureRunningAsOutOfBand()
                    outOfBand.takeIf { it.isNotEmpty() }?.let { content ->
                        emit(Message(Message.Type.OUTOFBAND, content))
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
