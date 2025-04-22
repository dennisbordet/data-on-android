package com.dbordet.michelet.domain

data class Stop(
    val name: String,
    val id: String,
)


fun micheletStop(): Stop {
    return Stop(
        name = "Michelet",
        id = "MICH1",
    )
}
