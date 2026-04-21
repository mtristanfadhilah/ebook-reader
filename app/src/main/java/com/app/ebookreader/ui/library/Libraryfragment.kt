package com.app.ebookreader.ui.library

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.app.ebookreader.data.model.Genre
import com.app.ebookreader.data.repository.BookRepository
import com.app.ebookreader.databinding.FragmentLibraryBinding
import com.app.ebookreader.ui.reader.ReaderActivity
import com.google.android.material.chip.Chip

class LibraryFragment : Fragment() {

    private var _binding: FragmentLibraryBinding? = null
    private val binding get() = _binding!!
    private lateinit var bookAdapter: BookAdapter
    private var selectedGenre = Genre.ALL

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLibraryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupGenreFilter()
        loadBooks()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter { book ->
            val intent = Intent(requireContext(), ReaderActivity::class.java)
            intent.putExtra("book_id", book.id)
            startActivity(intent)
        }
        binding.rvBooks.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = bookAdapter
        }
    }

    private fun setupGenreFilter() {
        Genre.values().forEach { genre ->
            val chip = Chip(requireContext()).apply {
                text = genre.displayName
                isCheckable = true
                isChecked = genre == Genre.ALL
                setChipBackgroundColorResource(com.app.ebookreader.R.color.chip_state_color)
                setTextColor(resources.getColorStateList(com.app.ebookreader.R.color.chip_text_state_color, null))
                chipStrokeWidth = 2f
            }
            chip.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    selectedGenre = genre
                    loadBooks()
                    // Uncheck other chips
                    for (i in 0 until binding.chipGroupGenre.childCount) {
                        val otherChip = binding.chipGroupGenre.getChildAt(i) as? Chip
                        if (otherChip != chip) otherChip?.isChecked = false
                    }
                }
            }
            binding.chipGroupGenre.addView(chip)
        }
    }

    private fun loadBooks() {
        val books = BookRepository.getBooksByGenre(selectedGenre)
        bookAdapter.submitList(books)
        binding.tvBookCount.text = "${books.size} buku ditemukan"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}