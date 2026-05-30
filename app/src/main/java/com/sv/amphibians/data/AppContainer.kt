package com.sv.amphibians.data

import com.sv.amphibians.network.AmphibiansApi

interface AppContainer {
    val amphibiansRepository: AmphibiansRepository
}

class DefaultAppContainer : AppContainer {
    override val amphibiansRepository: AmphibiansRepository =
        NetworkAmphibiansRepository(AmphibiansApi.retrofitService)
}