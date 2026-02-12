package com.example.smartmediaapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.smartmediaapp.models.ImageItem

class ImageDetailActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imageItem = intent.getSerializableExtra("IMAGE_DATA") as? ImageItem

        if (imageItem != null) {
            findViewById<ImageView>(R.id.imgLarge).setImageResource(imageItem.resourceId)
            findViewById<TextView>(R.id.txtDetailName).text = imageItem.name
            findViewById<TextView>(R.id.txtDetailCategory).text = imageItem.category
            findViewById<TextView>(R.id.txtDetailDesc).text = imageItem.description
        }
    }
}
