package com.physicalactivitygate

import android.app.Application
import com.twelvetesters.sdk.TwelveTesters
import com.twelvetesters.sdk.TwelveTestersConfig
import com.twelvetesters.sdk.TwelveTestersEnvironment

class PhysicalActivityGateApp : Application() {
    override fun onCreate() {
        super.onCreate()
        TwelveTesters.initialize(
            this,
            TwelveTestersConfig(
                TwelveTestersEnvironment.Production(
                    apiBaseUrl = "https://twelvetesters.com",
                    appKey = "tt_app_i9UM_lTAOCPRCg2HcRXA4Ri0",
                ),
            ),
        )
    }
}
