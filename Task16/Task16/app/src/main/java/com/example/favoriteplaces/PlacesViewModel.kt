package com.example.favoriteplaces
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
class PlacesViewModel : ViewModel() {
 private val repository = PlacesRepository()
 private val _places = MutableLiveData(repository.initialPlaces())
 val places: LiveData<List<Place>> = _places
 private fun update(action: MutableList<Place>.() -> Unit) {
  _places.value = _places.value.orEmpty().toMutableList().apply(action).toList()
 }
 fun add(title: String, type: Int) { if(title.isNotBlank()) update { add(Place(title.trim(), R.drawable.ic_gallery,type)) } }
 fun rename(id: String, title: String) { if(title.isNotBlank()) update { val i=indexOfFirst { it.id==id }; if(i>=0) this[i]=this[i].copy(title=title.trim()) } }
 fun toggle(id: String) = update { val i=indexOfFirst { it.id==id }; if(i>=0) this[i]=this[i].copy(isFavorite=!this[i].isFavorite) }
 fun move(from: Int,to: Int): Boolean {
  val current = _places.value.orEmpty()
  if(from !in current.indices || to !in current.indices) return false
  update { add(to,removeAt(from)) }; return true
 }
 fun remove(position: Int): Place? {
  val item = _places.value.orEmpty().getOrNull(position) ?: return null
  update { removeAt(position) }; return item
 }
 fun restore(item: Place,position: Int) = update { if(none { it.id==item.id }) add(position.coerceIn(0,size),item) }
}
