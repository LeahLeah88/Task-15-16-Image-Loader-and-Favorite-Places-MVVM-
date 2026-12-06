package com.example.task15
import android.widget.ImageView
import com.squareup.picasso.Picasso
class PicassoFragment : ImageFragment() {
 override val libraryName = "Picasso"
 override fun loadImage(url: String, image: ImageView) { Picasso.get().load(url).placeholder(R.drawable.ic_gallery).error(R.drawable.ic_gallery).into(image) }
}
