package com.example.technicaltransformerapp

// Data class to hold the structured result, providing type safety.
data class ParsedCommand(
    val command: String,
    val parameters: Map<String, String>
)

/**
 * A singleton object to hold parsing utility functions.
 */
object Parser {

    /**
     * Parses a natural language string to extract parameters for the
     * set_response_style command, replicating the Python PoC logic.
     *
     * @param text The natural language input string.
     * @return A [ParsedCommand] object if successful, otherwise null.
     */
    fun parseResponseStyle(text: String): ParsedCommand? {
        val lowercasedText = text.lowercase()

        val paramKeywords = mapOf(
            "length" to mapOf(
                "short" to listOf("short", "concise", "brief"),
                "medium" to listOf("medium", "standard", "normal"),
                "long" to listOf("long", "verbose", "detailed", "extensive")
            ),
            "detail" to mapOf(
                "low" to listOf("low", "simple", "surface-level"),
                "medium" to listOf("medium", "moderate"),
                "high" to listOf("high", "in-depth", "comprehensive")
            ),
            "formatting" to mapOf(
                "markdown" to listOf("markdown", "md"),
                "json" to listOf("json"),
                "text" to listOf("text", "plain")
            )
        )

        val extractedParams = mutableMapOf<String, String>()

        paramKeywords.forEach { (param, valueMap) ->
            for ((value, keywords) in valueMap) {
                for (keyword in keywords) {
                    // Use a regex to find whole words to avoid partial matches.
                    if (Regex("\\b${keyword}\\b").containsMatchIn(lowercasedText)) {
                        if (!extractedParams.containsKey(param)) {
                            extractedParams[param] = value
                            break // Move to the next parameter type once a match is found
                        }
                    }
                }
                if (extractedParams.containsKey(param)) {
                    break // Outer loop break
                }
            }
        }

        if (extractedParams.isNotEmpty()) {
            return ParsedCommand(
                command = "set_response_style",
                parameters = extractedParams
            )
        }

        return null
    }
}
