package com.app.ebookreader.data.model

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val genre: Genre,
    val coverColor: Int,
    val coverAccentColor: Int,
    val description: String,
    val totalPages: Int,
    val currentPage: Int = 0,
    val soundProfile: SoundProfile = SoundProfile.CALM,
    val chapters: List<Chapter> = emptyList(),
    val rating: Float = 4.0f,
    val coverEmoji: String = "📖"
)

data class Chapter(
    val number: Int,
    val title: String,
    val content: String,
    val pageStart: Int
)

enum class Genre(val displayName: String) {
    ALL("Semua"),
    ADVENTURE("Petualangan"),
    ROMANCE("Romansa"),
    MYSTERY("Misteri"),
    SCI_FI("Fiksi Ilmiah"),
    INSPIRATION("Inspirasi")
}

enum class SoundProfile(val displayName: String, val emoji: String) {
    CALM("Tenang", "🌿"),
    DRAMATIC("Dramatis", "⚡"),
    MYSTERIOUS("Misterius", "🌙"),
    ROMANTIC("Romantis", "🌹"),
    ADVENTURE("Petualangan", "🏔️")
}

enum class AmbientSound(val displayName: String, val emoji: String) {
    FOREST("Hutan", "🌲"),
    RAIN("Hujan", "🌧️"),
    CAMPFIRE("Api Unggun", "🔥"),
    OCEAN("Lautan", "🌊"),
    NIGHT("Malam", "🌌"),
    COFFEE_SHOP("Kedai Kopi", "☕"),
    WIND("Angin", "💨"),
    CITY("Kota", "🏙️")
}