package com.example.favoriteplaces

import androidx.recyclerview.widget.DiffUtil
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.favoriteplaces.databinding.ItemPlaceBinding
import com.example.favoriteplaces.databinding.ItemFeaturedPlaceBinding

class PlacesAdapter(private val onEdit: (Place) -> Unit, private val onFavorite: (Place) -> Unit) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private var places: List<Place> = emptyList()
    class NormalViewHolder(val binding: ItemPlaceBinding) : RecyclerView.ViewHolder(binding.root)
    class FeaturedViewHolder(val binding: ItemFeaturedPlaceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun getItemCount() = places.size
    override fun getItemViewType(position: Int) = places[position].type
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == Place.TYPE_FEATURED)
            FeaturedViewHolder(ItemFeaturedPlaceBinding.inflate(inflater, parent, false))
        else NormalViewHolder(ItemPlaceBinding.inflate(inflater, parent, false))
    }
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val place = places[position]
        holder.itemView.setOnClickListener {
            val index = holder.bindingAdapterPosition
            if (index != RecyclerView.NO_POSITION) onEdit(places[index])
        }
        fun bind(title: TextView, image: ImageView, favorite: ImageView) {
            title.text = place.title
            image.setImageResource(place.imageRes)
            favorite.setImageResource(if (place.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border)
            favorite.contentDescription = if (place.isFavorite) "Убрать из избранного" else "Добавить в избранное"
            favorite.setOnClickListener {
                val index = holder.bindingAdapterPosition
                if (index != RecyclerView.NO_POSITION) {
                    onFavorite(places[index])
                }
            }
        }
        when (holder) {
            is NormalViewHolder -> with(holder.binding) { bind(title, image, favorite) }
            is FeaturedViewHolder -> with(holder.binding) { bind(title, image, favorite) }
        }
    }
    fun submitPlaces(newPlaces: List<Place>) {
        val old = places
        val diff = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize() = old.size
            override fun getNewListSize() = newPlaces.size
            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int) = old[oldItemPosition].id == newPlaces[newItemPosition].id
            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int) = old[oldItemPosition] == newPlaces[newItemPosition]
        })
        places = newPlaces
        diff.dispatchUpdatesTo(this)
    }
}
