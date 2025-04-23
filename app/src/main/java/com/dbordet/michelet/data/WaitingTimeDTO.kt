package com.dbordet.michelet.data

import kotlinx.serialization.Serializable

@Serializable
data class WaitingTimeDTO(
    val oneFieldIWantToGetFromServer:String,
    val anotherFieldIWantToGetFromServer:String,
)
