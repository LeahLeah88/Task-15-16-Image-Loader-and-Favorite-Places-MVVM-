package com.example.task15
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.task15.databinding.FragmentImageBinding
abstract class ImageFragment : Fragment(R.layout.fragment_image) {
 protected abstract val libraryName: String
 protected abstract fun loadImage(url: String, image: ImageView)
 override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
  super.onViewCreated(view,savedInstanceState)
  val binding = FragmentImageBinding.bind(view)
  binding.title.text = libraryName
  if (savedInstanceState == null) binding.url.setText("https://picsum.photos/id/29/800/600")
  fun load() {
   val url = binding.url.text.toString().trim()
   if (!url.startsWith("https://")) { binding.url.error = "Введите HTTPS URL"; return }
   loadImage(url,binding.image)
  }
  binding.loadButton.setOnClickListener { load() }
  // View state is restored after onViewCreated.
  view.post { if (viewLifecycleOwnerLiveData.value != null && isAdded) load() }
 }
}
