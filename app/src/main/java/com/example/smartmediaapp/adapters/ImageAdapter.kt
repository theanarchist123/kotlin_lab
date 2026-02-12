package com.example.smartmediaapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartmediaapp.R
import com.example.smartmediaapp.models.ImageItem

class ImageAdapter(
    private val images: List<ImageItem>,
    private val onItemClick: (ImageItem) -> Unit
) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgThumbnail: ImageView = view.findViewById(R.id.imgThumbnail)
        val txtImageName: TextView = view.findViewById(R.id.txtImageName)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.item_image, viewGroup, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val image = images[position]
        holder.txtImageName.text = image.name
        holder.imgThumbnail.setImageResource(image.resourceId)
        holder.itemView.setOnClickListener { onItemClick(image) }
    }

    override fun getItemCount() = images.size
}
