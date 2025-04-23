package com.dbordet.michelet.data

import kotlinx.serialization.Serializable

@Serializable
data class WaitingTimeDTO(
    val terminus:String,
    val temps:String,
)
