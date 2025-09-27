package com.example.flagquiz.data.model


data class SampleQuestion(
    val id: Int,
    val correctOptionId: Int,
    val countryName: String,      // e.g. "Japan"
    val countryCode: String,      // e.g. "JP"
    val options: List<Option>
) {
    val imageName: String
        get() = "${countryName.lowercase().replace(" ", "_")}_${countryCode.lowercase()}"
}

