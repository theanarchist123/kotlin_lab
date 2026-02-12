package com.example.smartmediaapp

import android.content.Intent
import android.os.Bundle
import android.widget.ViewFlipper
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartmediaapp.adapters.ImageAdapter
import com.example.smartmediaapp.models.ImageItem

class GalleryActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        // Setup ViewFlipper
        val viewFlipper = findViewById<ViewFlipper>(R.id.viewFlipper)
        viewFlipper.startFlipping() // Auto flip

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        
        val images = getDummyImages()
        val adapter = ImageAdapter(images) { imageItem ->
            val intent = Intent(this, ImageDetailActivity::class.java)
            intent.putExtra("IMAGE_DATA", imageItem)
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }

    private fun getDummyImages(): List<ImageItem> {
        return listOf(
            ImageItem("Mountain View", "Nature", "A beautiful view of mountains at sunrise.", android.R.drawable.ic_menu_gallery),
            ImageItem("Forest Trail", "Nature", "A serene trail through a dense green forest.", android.R.drawable.ic_menu_compass),
            ImageItem("Cute Puppy", "Animals", "A very cute golden retriever puppy playing.", android.R.drawable.ic_menu_camera),
            ImageItem("Wild Lion", "Animals", "A majestic lion resting in the savanna.", android.R.drawable.ic_menu_mapmode),
            ImageItem("Circuit Board", "Technology", "Close up shot of a computer motherboard.", android.R.drawable.ic_menu_manage),
            ImageItem("Robot Arm", "Technology", "An industrial robot arm assembling parts.", android.R.drawable.ic_menu_share)
        )
    }
}
