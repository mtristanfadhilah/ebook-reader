package com.app.ebookreader.ui.library

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.ebookreader.data.model.Book
import com.app.ebookreader.data.repository.BookRepository
import com.app.ebookreader.databinding.ItemBookBinding

class BookAdapter(private val onBookClick: (Book) -> Unit) :
    ListAdapter<Book, BookAdapter.BookViewHolder>(BookDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BookViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.apply {
                tvTitle.text = book.title
                tvAuthor.text = book.author
                tvGenre.text = book.genre.displayName
                tvEmoji.text = book.coverEmoji
                tvRating.text = "⭐ ${book.rating}"

                // Set cover gradient
                val gradient = GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    intArrayOf(book.coverColor, book.coverAccentColor)
                ).apply { cornerRadius = 12f }
                bookCover.background = gradient

                // Progress
                val progress = BookRepository.getReadingProgress(book)
                if (progress > 0) {
                    progressBar.visibility = android.view.View.VISIBLE
                    tvProgress.visibility = android.view.View.VISIBLE
                    progressBar.progress = (progress * 100).toInt()
                    tvProgress.text = "${(progress * 100).toInt()}%"
                } else {
                    progressBar.visibility = android.view.View.GONE
                    tvProgress.visibility = android.view.View.GONE
                }

                // Sound profile badge
                tvSoundProfile.text = "${book.soundProfile.emoji} ${book.soundProfile.displayName}"

                root.setOnClickListener { onBookClick(book) }
            }
        }
    }

    class BookDiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Book, newItem: Book) = oldItem == newItem
    }
}