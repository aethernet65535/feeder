package com.nononsenseapps.feeder.localtranslation

import android.webkit.WebView
import java.util.Locale

internal fun currentWebViewUses32BitAbi(): Boolean =
    runCatching {
        WebView
            .getCurrentWebViewPackage()
            ?.applicationInfo
            ?.nativeLibraryDir
            .is32BitNativeLibraryDir()
    }.getOrDefault(false)

internal fun String?.is32BitNativeLibraryDir(): Boolean {
    val abiName =
        this
            ?.trimEnd('/')
            ?.substringAfterLast('/')
            ?.lowercase(Locale.ROOT)
            ?: return false
    return abiName in THIRTY_TWO_BIT_LIBRARY_DIRS
}

internal fun String.looksLikeMemoryAllocationFailure(): Boolean =
    lineSequence()
        .map { line -> line.lowercase(Locale.ROOT) }
        .any { line -> MEMORY_ALLOCATION_FAILURE_MARKERS.any { marker -> marker in line } }

private val THIRTY_TWO_BIT_LIBRARY_DIRS = setOf("arm", "x86", "mips", "riscv32")

private val MEMORY_ALLOCATION_FAILURE_MARKERS =
    listOf(
        "failed to allocate memory",
        "cannot enlarge memory",
        "out of memory",
        "memory access out of bounds",
        "aborted",
    )
