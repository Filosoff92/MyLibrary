
package com.example.mylibrary

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.mylibrary.databinding.FragmentBookBinding

class BookFragment : Fragment() {

    private var _binding: FragmentBookBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookBinding.inflate(
            inflater, container, false
        )
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnAddBook.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val author = binding.etAuthor.text.toString()
            val rating = binding.etRating.text.toString()

            if (title.isBlank() || author.isBlank() || rating.isBlank()) {
                Toast.makeText(
                    requireContext(),
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (rating.toFloatOrNull() == null ||
                rating.toFloat() !in 0f..5f) {
                binding.tilRating.error = "Введите рейтинг от 0 до 5"
            } else {
                binding.tilRating.error = null

                Toast.makeText(
                    requireContext(),
                    "Книга добавлена: $title",
                    Toast.LENGTH_SHORT
                ).show()

                binding.etTitle.text?.clear()
                binding.etAuthor.text?.clear()
                binding.etRating.text?.clear()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
