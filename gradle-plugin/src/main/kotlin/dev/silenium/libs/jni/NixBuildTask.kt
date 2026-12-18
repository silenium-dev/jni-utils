package dev.silenium.libs.jni

import org.gradle.api.provider.Property
import org.gradle.api.tasks.Exec
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputDirectory
import org.gradle.work.DisableCachingByDefault
import java.io.File
import kotlin.io.path.*

@DisableCachingByDefault(because = "Nix build outputs are read-only, which breaks gradle caching")
abstract class NixBuildTask : Exec() {
    @get:Input
    abstract val libName: Property<String>

    @get:Input
    abstract val showLogs: Property<Boolean>

    @get:Input
    abstract val resultDir: Property<File>

    @get:Input
    abstract val flakeDir: Property<File>

    init {
        outputs.upToDateWhen { false }
        outputs.dir(resultDir)
    }

    @OptIn(ExperimentalPathApi::class)
    override fun exec() {
        val logArgs = arrayOf("--print-build-logs").takeIf { showLogs.get() } ?: arrayOf()
        val outDir = resultDir.get().toPath()
        if (outDir.exists()) {
            outDir.deleteRecursively()
        }
        outDir.createParentDirectories()
        commandLine("nix", "build", "-o", outDir.absolutePathString(), *logArgs, ".#${libName.get()}")
        standardOutput = System.out
        errorOutput = System.out
        workingDir = flakeDir.get()
        super.exec()
    }
}
