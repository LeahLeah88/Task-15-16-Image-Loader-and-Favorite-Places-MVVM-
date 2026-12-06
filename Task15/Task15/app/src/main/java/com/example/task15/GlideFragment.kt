package com.example.task15
import android.widget.ImageView
import com.bumptech.glide.Glide
class GlideFragment : ImageFragment() {
 override val libraryName = "Glide"
 override fun loadImage(url: String, image: ImageView) { Glide.with(this).load(url).placeholder(R.drawable.ic_gallery).error(R.drawable.ic_gallery).into(image) }
}
