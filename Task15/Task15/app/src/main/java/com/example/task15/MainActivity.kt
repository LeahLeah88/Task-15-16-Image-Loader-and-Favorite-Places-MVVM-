package com.example.task15
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.task15.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val binding = ActivityMainBinding.inflate(layoutInflater)
  setContentView(binding.root)
  ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
   val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
   v.setPadding(bars.left,bars.top,bars.right,bars.bottom); insets
  }
  binding.navigation.setOnItemSelectedListener { item ->
   val fragment = when(item.itemId) { R.id.navPicasso -> PicassoFragment(); R.id.navCoil -> CoilFragment(); else -> GlideFragment() }
   supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer,fragment).commit()
   true
  }
  if(savedInstanceState == null) {
   supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer,GlideFragment()).commit()
  }
 }
}
