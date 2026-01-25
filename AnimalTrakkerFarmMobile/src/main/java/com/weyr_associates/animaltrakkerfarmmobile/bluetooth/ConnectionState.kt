package com.weyr_associates.animaltrakkerfarmmobile.bluetooth

sealed class ConnectionState {
    data object Connecting : ConnectionState()
    data class Connected(val deviceAddress: String) : ConnectionState()
    data class Disconnected(val reason: DisconnectReason) : ConnectionState()
}

sealed class DisconnectReason {
    data object MissingPermission : DisconnectReason()
    data object BluetoothDisabled : DisconnectReason()
    data object NoMacAddress : DisconnectReason()
    data object ConnectionFailed : DisconnectReason()
    data object IOError : DisconnectReason()
}
