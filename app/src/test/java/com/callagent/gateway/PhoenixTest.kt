package com.callagent.gateway

import org.junit.Test

class PhoenixTest {
    @Test fun onlyK30UsesDedicatedUplink() {
        val k30 = DeviceProfile.sm6150("phoenix", "Xiaomi")
        check(!k30.requireSpeakerMode)
        check(k30.mixerSetupCmd.contains("'Voice Rx Device Mute' 1 4294967295 20"))
        check(k30.mixerRestoreCmd.contains("'Voice Rx Device Mute' 0 4294967295 20"))
        check(k30.pcmPlaybackDevice == 27)
        check(k30.rootPcm == null && k30.voiceDownlinkWorks)
        check(k30.mixerIncallMusicCmd.contains("'Incall_Music Audio Mixer MultiMedia9' 1"))
        check(DeviceProfile.sm6150("surya", "Xiaomi").pcmPlaybackDevice == null)
        check(DeviceProfile.sm6150("phoenix", "Other").pcmPlaybackDevice == null)
    }
}
