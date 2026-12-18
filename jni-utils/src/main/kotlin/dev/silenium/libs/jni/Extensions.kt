package dev.silenium.libs.jni

@JvmName("osTimesArchs")
operator fun Iterable<Platform.OS>.times(archs: Iterable<Platform.Arch>) = flatMap { os ->
    archs.map { arch -> Platform(os, arch) }
}

@JvmName("archsTimesOs")
operator fun Iterable<Platform.Arch>.times(os: Iterable<Platform.OS>) = os * this
