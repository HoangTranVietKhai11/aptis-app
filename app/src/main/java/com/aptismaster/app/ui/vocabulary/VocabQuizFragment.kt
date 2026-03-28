package com.aptismaster.app.ui.vocabulary

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.R
import com.aptismaster.app.data.model.Vocabulary
import com.aptismaster.app.databinding.FragmentVocabQuizBinding
import com.aptismaster.app.ui.viewmodel.ViewModelFactory
import com.aptismaster.app.ui.viewmodel.VocabularyViewModel

class VocabQuizFragment : Fragment() {

    private var _binding: FragmentVocabQuizBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VocabularyViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    private var currentWord: Vocabulary? = null
    private var selectedOptionIndex = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVocabQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnOption1.setOnClickListener { selectOption(0) }
        binding.btnOption2.setOnClickListener { selectOption(1) }
        binding.btnOption3.setOnClickListener { selectOption(2) }

        binding.btnCheck.setOnClickListener {
            checkAnswer()
        }
    }

    private fun observeViewModel() {
        viewModel.vocabularyList.observe(viewLifecycleOwner) { list ->
            if (list.isNotEmpty()) {
                currentWord = list.random()
                updateUI()
            }
        }
    }

    private fun updateUI() {
        currentWord?.let {
            binding.tvQuestion.text = "What is the meaning of '${it.word}'?"
            // In a real app, generate wrong options randomly from the list
            binding.btnOption1.text = "Option A (random)"
            binding.btnOption2.text = it.meaning // Correct one for demo
            binding.btnOption3.text = "Option C (random)"
        }
    }

    private fun selectOption(index: Int) {
        selectedOptionIndex = index
        // Highlight logic (simplified)
        binding.btnOption1.strokeColor = ContextCompat.getColorStateList(requireContext(), if (index == 0) R.color.primary else R.color.divider)
        binding.btnOption2.strokeColor = ContextCompat.getColorStateList(requireContext(), if (index == 1) R.color.primary else R.color.divider)
        binding.btnOption3.strokeColor = ContextCompat.getColorStateList(requireContext(), if (index == 2) R.color.primary else R.color.divider)
    }

    private fun checkAnswer() {
        if (selectedOptionIndex == -1) return
        
        // For demo: option 1 is correct
        if (selectedOptionIndex == 1) {
            Toast.makeText(context, "Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Incorrect", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
