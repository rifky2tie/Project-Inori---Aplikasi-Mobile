package com.example.fish_pendapat.photo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fish_pendapat.data.model.ModelImg
import com.example.fish_pendapat.databinding.ItemPhotoBinding

class PhotoAdapter(private val items: List<ModelImg>) : RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder>() {

    inner class PhotoViewHolder(val binding: ItemPhotoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val binding = ItemPhotoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PhotoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvAuthor.text = item.user
        Glide.with(holder.itemView.context)
            .load(item.webformatURL)
            .into(holder.binding.imgPhoto)
    }


    override fun getItemCount(): Int = items.size
}