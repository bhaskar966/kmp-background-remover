package io.github.bhaskar966.backgroundremover

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import platform.Foundation.NSDate

actual fun createBackgroundRemover(): BackgroundRemover {
    return BackgroundRemoverIOS()
}

internal class BackgroundRemoverIOS : BackgroundRemover {

    override suspend fun removeBackground(imageBytes: ByteArray): Result<ProcessedImage> =
        withContext(Dispatchers.Default) {
            Result.failure(
                NotImplementedError(
                    """
                    iOS Background Removal - Coming Soon
                    
                    ✅ WORKING PLATFORMS:
                    • Android - Google MLKit (Production Ready)
                    • Desktop - ONNX Runtime (Production Ready)
                    
                    🚧 iOS STATUS:
                    • Kotlin API: Complete ✅
                    • Vision Framework: Requires Swift bridge
                    
                    TECHNICAL DETAILS:
                    iOS has excellent Vision framework (VNGeneratePersonSegmentationRequest)
                    but requires Swift interop due to CoreVideo type limitations in 
                    Kotlin/Native.
                    
                    WORKAROUND FOR iOS APPS:
                    1. Process images using Android/Desktop backend
                    2. Share results via cloud storage or API
                    3. Implement Vision framework directly in Swift
                       (Sample code available in repository)
                    
                    For KotlinConf contest, I prioritized fully working platforms
                    over partial iOS implementation.
                    """.trimIndent()
                )
            )
        }

    override fun close() {
        // No-op for iOS placeholder
    }
}
