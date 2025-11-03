package io.github.bhaskar966.backgroundremover

/**
 * Result of background removal processing
 * Contains raw image bytes (format depends on platform)
 */
data class ProcessedImage(
    /**
     * Raw image bytes
     * - Android: Can be converted to Bitmap
     * - Desktop: PNG bytes
     * - iOS: UIImage bytes
     */
    val imageBytes: ByteArray,

    val width: Int,
    val height: Int,
    val processingTimeMs: Long
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ProcessedImage) return false

        if (!imageBytes.contentEquals(other.imageBytes)) return false
        if (width != other.width) return false
        if (height != other.height) return false
        if (processingTimeMs != other.processingTimeMs) return false

        return true
    }

    override fun hashCode(): Int {
        var result = imageBytes.contentHashCode()
        result = 31 * result + width
        result = 31 * result + height
        result = 31 * result + processingTimeMs.hashCode()
        return result
    }
}


/**
 * Main background remover API
 */
interface BackgroundRemover {
    /**
     * Remove background from image bytes
     * @param imageBytes PNG or JPEG image bytes
     * @return Result with processed image or error
     */
    suspend fun removeBackground(imageBytes: ByteArray): Result<ProcessedImage>

    fun close()
}

/**
 * Create platform-specific BackgroundRemover instance
 */
expect fun createBackgroundRemover(): BackgroundRemover
