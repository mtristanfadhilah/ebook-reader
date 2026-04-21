package com.app.ebookreader.ui.library

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.app.ebookreader.data.model.Book
import com.app.ebookreader.data.repository.BookRepository
import com.app.ebookreader.databinding.FragmentHomeBinding
import com.app.ebookreader.ui.reader.ReaderActivity
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupGreeting()
        setupLastRead()
        setupStats()
    }

    override fun onResume() {
        super.onResume()
        setupLastRead()
    }

    private fun setupGreeting() {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val greeting = when {
            hour < 12 -> "Selamat Pagi"
            hour < 15 -> "Selamat Siang"
            hour < 18 -> "Selamat Sore"
            else -> "Selamat Malam"
        }
        binding.tvGreeting.text = "$greeting, Pembaca! 👋"

        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id"))
        binding.tvDate.text = dateFormat.format(Date())
    }

    private fun setupLastRead() {
        val lastBook = BookRepository.getLastReadBook()
        if (lastBook != null) {
            binding.cardLastRead.visibility = View.VISIBLE
            binding.tvNoHistory.visibility = View.GONE
            bindLastReadCard(lastBook)
        } else {
            binding.cardLastRead.visibility = View.GONE
            binding.tvNoHistory.visibility = View.VISIBLE
        }
    }

    private fun bindLastReadCard(book: Book) {
        binding.apply {
            tvLastReadTitle.text = book.title
            tvLastReadAuthor.text = book.author
            tvLastReadEmoji.text = book.coverEmoji

            val gradient = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(book.coverColor, book.coverAccentColor)
            ).apply { cornerRadius = 16f }
            lastReadCoverBg.background = gradient

            val progress = BookRepository.getReadingProgress(book)
            progressBarLastRead.progress = (progress * 100).toInt()
            tvLastReadProgress.text = "Halaman ${book.currentPage} dari ${book.totalPages}"
            tvLastReadPercent.text = "${(progress * 100).toInt()}% selesai"

            // Find which chapter
            val currentChapter = book.chapters.lastOrNull { it.pageStart <= book.currentPage }
            tvLastReadChapter.text = currentChapter?.let { "Bab ${it.number}: ${it.title}" } ?: "Mulai membaca"

            btnContinueReading.setOnClickListener {
                val intent = Intent(requireContext(), ReaderActivity::class.java)
                intent.putExtra("book_id", book.id)
                startActivity(intent)
            }

            cardLastRead.setOnClickListener {
                val intent = Intent(requireContext(), ReaderActivity::class.java)
                intent.putExtra("book_id", book.id)
                startActivity(intent)
            }
        }
    }

    private fun setupStats() {
        val allBooks = BookRepository.getAllBooks()
        val readingBooks = allBooks.filter { it.currentPage > 0 }
        val completedBooks = allBooks.filter {
            it.currentPage > 0 && BookRepository.getReadingProgress(it) >= 0.95f
        }

        binding.tvStatReading.text = readingBooks.size.toString()
        binding.tvStatCompleted.text = completedBooks.size.toString()
        binding.tvStatTotal.text = allBooks.size.toString()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}