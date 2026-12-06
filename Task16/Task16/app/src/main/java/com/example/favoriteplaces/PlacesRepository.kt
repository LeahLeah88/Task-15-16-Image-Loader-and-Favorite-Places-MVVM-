package com.example.favoriteplaces
class PlacesRepository {
 fun initialPlaces(): List<Place> = listOf(
  Place("Горы", R.drawable.ic_gallery, Place.TYPE_FEATURED),
  Place("Париж", R.drawable.ic_compass, Place.TYPE_NORMAL),
  Place("Лондон", R.drawable.ic_map, Place.TYPE_NORMAL),
  Place("Море", R.drawable.ic_gallery, Place.TYPE_FEATURED),
  Place("Казань", R.drawable.ic_gallery, Place.TYPE_NORMAL)
 )
}
