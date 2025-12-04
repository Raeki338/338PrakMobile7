package com.raeki.a338prakmobile7

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.appbar.MaterialToolbar
import com.raeki.a338prakmobile7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide
class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getParcelableExtra<Book>("BOOK")

        val toolbar = findViewById<MaterialToolbar>(R.id.detailToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        toolbar.title = "Book Detail"
        toolbar.setNavigationOnClickListener { finish() }

        if (book == null) {
            Toast.makeText(this, "Data buku tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        Glide.with(this)
            .load(book.cover)
            .into(binding.ivCover)

        binding.tvTitle.text = book.title ?: "-"
        binding.tvOriginalTitle.text = book.originalTitle ?: "-"
        binding.tvDate.text = book.releaseDate ?: "-"
        binding.tvDescription.text = book.description ?: "-"
        binding.tvPages.text = "Pages: ${book.pages?: 0}"
    }
}
