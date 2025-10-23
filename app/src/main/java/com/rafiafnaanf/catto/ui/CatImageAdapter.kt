package com.rafiafnaanf.catto.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.request.CachePolicy
import com.rafiafnaanf.catto.databinding.ItemCatImageBinding
import com.rafiafnaanf.catto.R

class CatImageAdapter(var urls: List<String>) : RecyclerView.Adapter<CatImageAdapter.CatImageViewHolder>() {

    class CatImageViewHolder(val binding: ItemCatImageBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatImageViewHolder {
        val binding = ItemCatImageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CatImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatImageViewHolder, position: Int) {
        val url = urls[position]
        holder.binding.catImageView.apply {
            load(url) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_broken_image)
                memoryCachePolicy(CachePolicy.ENABLED)
                diskCachePolicy(CachePolicy.ENABLED)
            }
        }
    }

    override fun getItemCount() = urls.size

    fun updateData(newUrls: List<String>) {
        urls = newUrls
        notifyDataSetChanged()
    }
}
