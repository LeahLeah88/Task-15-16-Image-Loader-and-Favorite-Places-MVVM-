package com.example.favoriteplaces
data class Place(val title: String, val imageRes: Int, val type: Int, val isFavorite: Boolean = false, val id: String = java.util.UUID.randomUUID().toString()) {
 companion object { const val TYPE_NORMAL = 0; const val TYPE_FEATURED = 1 }
}
