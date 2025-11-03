import io.github.bhaskar966.backgroundremover.createBackgroundRemover
import kotlinx.coroutines.runBlocking
import java.io.File

fun main() = runBlocking {
    println("🧪 Desktop Background Remover Test")
    println("=" .repeat(50))

    // Check model exists
    val modelStream = object {}.javaClass.classLoader.getResourceAsStream("u2netp.onnx")
    if (modelStream == null) {
        println("❌ Model file not found in resources!")
        println("Expected: library/src/desktopMain/resources/u2netp.onnx")
        return@runBlocking
    }

    val modelSize = modelStream.use { it.readBytes().size }
    println("✅ Model found: $modelSize bytes (${modelSize / 1024 / 1024} MB)")

    if (modelSize < 1000000) {
        println("⚠️  Model seems too small! Should be 4-5 MB")
        return@runBlocking
    }

    try {
        // Create remover
        println("📦 Initializing BackgroundRemover...")
        val remover = createBackgroundRemover()
        println("✅ BackgroundRemover created")

        // Load test image
        val testImagePath = "test_image.jpg" // Put in project root or use absolute path
        val testFile = File(testImagePath)

        if (!testFile.exists()) {
            println("❌ Test image not found: ${testFile.absolutePath}")
            println("💡 Create a test_image.jpg in project root or update path")
            return@runBlocking
        }

        val imageBytes = testFile.readBytes()
        println("📸 Loaded test image: ${imageBytes.size} bytes")
        println("   Path: ${testFile.absolutePath}")

        // Remove background
        println("⚙️  Processing...")
        val startTime = System.currentTimeMillis()
        val result = remover.removeBackground(imageBytes)

        result.onSuccess { processed ->
            val totalTime = System.currentTimeMillis() - startTime
            println()
            println("✅ SUCCESS!")
            println("=" .repeat(50))
            println("⏱️  Processing time: ${processed.processingTimeMs}ms")
            println("⏱️  Total time: ${totalTime}ms")
            println("📐 Image size: ${processed.width}x${processed.height}")
            println("💾 Input bytes: ${imageBytes.size}")
            println("💾 Output bytes: ${processed.imageBytes.size}")

            // Save result
            val outputFile = File("result_desktop.png")
            outputFile.writeBytes(processed.imageBytes)
            println("💾 Saved to: ${outputFile.absolutePath}")
            println("=" .repeat(50))
        }

        result.onFailure { error ->
            println()
            println("❌ FAILED!")
            println("=" .repeat(50))
            println("Error: ${error.message}")
            error.printStackTrace()
            println("=" .repeat(50))
        }

        remover.close()
        println("🧹 Cleanup complete")

    } catch (e: Exception) {
        println("❌ ERROR: ${e.message}")
        e.printStackTrace()
    }
}
