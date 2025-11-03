package io.github.bhaskar966.backgroundremover

/**
 * Constants used across the library
 */
internal object Constants {

    /**
     * Model input size (U2-Net standard)
     */
    const val MODEL_INPUT_SIZE = 320

    /**
     * Model file name (without path - platforms handle paths differently)
     */
    const val MODEL_FILE_NAME = "u2netp.onnx"

    /**
     * Model resource path for Android (in assets)
     */
    const val MODEL_PATH_ANDROID = "files/u2netp.onnx"

    /**
     * Model resource name for iOS (without extension)
     */
    const val MODEL_NAME_IOS = "u2netp"
    const val MODEL_EXT_IOS = "onnx"

    /**
     * Model resource path for Desktop (classpath)
     */
    const val MODEL_PATH_DESKTOP = "/u2netp.onnx"

    /**
     * ONNX input node name
     */
    const val INPUT_NAME = "input"

    /**
     * ONNX output node name
     */
    const val OUTPUT_NAME = "output"

    /**
     * Number of threads for inference
     */
    const val NUM_THREADS = 4
}
