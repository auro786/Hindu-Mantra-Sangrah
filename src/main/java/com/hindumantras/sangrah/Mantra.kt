package com.hindumantras.sangrah

data class Mantra(
    val id: Int,
    val title: String,
    val deity: String,
    val deityIcon: String,
    val occasion: String,
    val purpose: String,
    val type: String,
    val sanskritText: String,
    val hinglishText: String,
    val englishText: String,
    val hinglishMeaning: String,
    val englishMeaning: String,
    val benefits: String,
    val howToChant: String,
    val tags: List<String>
)
