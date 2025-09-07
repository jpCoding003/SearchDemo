package com.tops.thenote

import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.SearchView
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.getSystemService
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.tops.thenote.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


        private lateinit var binding: ActivityMainBinding
        private lateinit var adapter: NotesAdapter
        private var notesList = mutableListOf<String>() // dummy notes
        private var isSearchOpen = false

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            // Dummy Notes
//            notesList = mutableListOf("Android", "Kotlin", "Room DB", "ViewModel", "RecyclerView")

            // Setup RecyclerView
            adapter = NotesAdapter(notesList)
            binding.rvrecyclerview.layoutManager = LinearLayoutManager(this)
            binding.rvrecyclerview.adapter = adapter

            // Initial check
            checkEmptyList()

            // Search Logic
            binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String?): Boolean = false

                override fun onQueryTextChange(newText: String?): Boolean {
                    val filtered = notesList.filter {
                        it.contains(newText.toString(), ignoreCase = true)
                    }
                    adapter.updateList(filtered)

                    if (newText.isNullOrEmpty()) {
                        // Reset view
                        checkEmptyList()
                        binding.tvNoSearch.visibility = android.view.View.GONE
                    } else if (filtered.isEmpty()) {
                        binding.rvrecyclerview.visibility = android.view.View.GONE
                        binding.tvNoNotes.visibility = android.view.View.GONE
                        binding.tvNoSearch.visibility = android.view.View.VISIBLE
                    } else {
                        binding.rvrecyclerview.visibility = android.view.View.VISIBLE
                        binding.tvNoNotes.visibility = android.view.View.GONE
                        binding.tvNoSearch.visibility = android.view.View.GONE
                    }
                    isSearchOpen = true
                    return true
                }
            })

            // Handle Back Press
            onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    when {
                        // Case 1: Close keyboard
                        currentFocus != null -> {
                            val imm = getSystemService<InputMethodManager>()
                            imm?.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
                            currentFocus?.clearFocus()
                        }

                        // Case 2: Close search
                        isSearchOpen -> {
                            binding.searchView.setQuery("", false)
                            binding.searchView.clearFocus()
                            isSearchOpen = false
                            checkEmptyList()
                        }

                        else -> {
                            finish() // exit app
                        }
                    }
                }
            })
        }

        private fun checkEmptyList() {
            if (notesList.isEmpty()) {
                binding.rvrecyclerview.visibility = android.view.View.GONE
                binding.tvNoNotes.visibility = android.view.View.VISIBLE
            } else {
                binding.rvrecyclerview.visibility = android.view.View.VISIBLE
                binding.tvNoNotes.visibility = android.view.View.GONE
            }
        }
}