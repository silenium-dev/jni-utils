package dev.silenium.libs.jni

operator fun Iterable<Platform.OS>.times(archs: Iterable<Platform.Arch>) = flatMap { os ->
    archs.map { arch -> Platform(os, arch) }
}

operator fun Iterable<Platform.Arch>.times(os: Iterable<Platform.OS>) = os * this
