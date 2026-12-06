package com.example.task15
import android.widget.ImageView
import coil.load
class CoilFragment : ImageFragment() {
 override val libraryName = "Coil"
 override fun loadImage(url: String, image: ImageView) { image.load(url) { placeholder(R.drawable.ic_gallery); error(R.drawable.ic_gallery) } }
}
