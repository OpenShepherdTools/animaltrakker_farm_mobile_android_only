package com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging

enum class LogType(val code: String) {
    SENT("sent"),
    RECEIVED("received"),
    INFO("info"),
    ERROR("error");

    companion object {
        fun fromCode(code: String): LogType {
            return entries.find { it.code == code }
                ?: throw IllegalArgumentException("code")
        }
    }
}
