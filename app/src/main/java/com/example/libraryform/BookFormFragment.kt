
package com.example.libraryform

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.libraryform.databinding.FragmentBookFormBinding
import com.google.android.material.snackbar.Snackbar

class BookFormFragment : Fragment() {

    private var _binding: FragmentBookFormBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentBookFormBinding.inflate(
            inflater, container, false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.saveButton.setOnClickListener {

            val title = binding.titleEditText.text.toString().trim()
            val author = binding.authorEditText.text.toString().trim()
            val rating = binding.ratingEditText.text.toString()
                .replace(',', '.').toDoubleOrNull()

            if (rating == null || rating !in 0.0..5.0) {
                binding.ratingEditText.error = getString(R.string.invalid_rating)
            } else if (title.isNotEmpty() && author.isNotEmpty()) {
                BookStore(requireContext()).add(Book(title, author, rating))
                binding.titleEditText.text?.clear()
                binding.authorEditText.text?.clear()
                binding.ratingEditText.text?.clear()
                Snackbar.make(
                    binding.root,
                    getString(R.string.saved, title),
                    Snackbar.LENGTH_LONG
                ).show()

            } else {

                Snackbar.make(
                    binding.root,
                    "Заполните все поля!",
                    Snackbar.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

