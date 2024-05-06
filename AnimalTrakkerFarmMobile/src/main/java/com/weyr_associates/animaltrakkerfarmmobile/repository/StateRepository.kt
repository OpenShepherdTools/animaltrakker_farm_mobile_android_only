package com.weyr_associates.animaltrakkerfarmmobile.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.State

interface StateRepository {
    fun queryStates(): List<State>
}
