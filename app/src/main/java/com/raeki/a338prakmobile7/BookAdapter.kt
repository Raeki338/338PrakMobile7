package com.raeki.a338prakmobile7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raeki.a338prakmobile7.databinding.ItemBooksBinding

class BookAdapter(private val list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemBooksBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBooksBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[position]

        holder.binding.tvTitle.text = book.title
        holder.binding.tvDate.text = book.releaseDate

        Glide.with(holder.itemView.context)
            .load(book.cover)
            .into(holder.binding.ivCover)
    }

    override fun getItemCount(): Int = list.size
}