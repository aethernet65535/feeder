package com.nononsenseapps.feeder.localtranslation

import org.junit.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WebViewArchitectureTest {
    @Test
    fun recognizes32BitWebViewNativeLibraryDirs() {
        assertTrue("/product/app/webview/lib/arm".is32BitNativeLibraryDir())
        assertTrue("/product/app/webview/lib/x86".is32BitNativeLibraryDir())
        assertTrue("/product/app/webview/lib/mips".is32BitNativeLibraryDir())
        assertTrue("/product/app/webview/lib/riscv32".is32BitNativeLibraryDir())
    }

    @Test
    fun rejects64BitAndMissingWebViewNativeLibraryDirs() {
        assertFalse("/product/app/webview/lib/arm64".is32BitNativeLibraryDir())
        assertFalse("/product/app/webview/lib/x86_64".is32BitNativeLibraryDir())
        assertFalse("/product/app/webview/lib/mips64".is32BitNativeLibraryDir())
        assertFalse("/product/app/webview/lib/riscv64".is32BitNativeLibraryDir())
        assertFalse(null.is32BitNativeLibraryDir())
    }

    @Test
    fun recognizesBergamotMemoryFailures() {
        assertTrue("Aborted(). Build with -s ASSERTIONS=1 for more info.".looksLikeMemoryAllocationFailure())
        assertTrue("Error: Failed to allocate memory on CPU".looksLikeMemoryAllocationFailure())
        assertTrue("Cannot enlarge memory arrays".looksLikeMemoryAllocationFailure())
        assertFalse("Failed to load model: status=404".looksLikeMemoryAllocationFailure())
    }
}
