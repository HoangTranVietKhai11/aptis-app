package com.aptismaster.app.ui.vocabulary

import android.animation.AnimatorInflater
import android.animation.AnimatorSet
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.R
import com.aptismaster.app.data.model.Vocabulary
import com.aptismaster.app.databinding.FragmentFlashcardBinding
import com.aptismaster.app.ui.viewmodel.ViewModelFactory
import com.aptismaster.app.ui.viewmodel.VocabularyViewModel

class FlashcardFragment : Fragment() {

    private var _binding: FragmentFlashcardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VocabularyViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    private var currentIndex = 0
    private var isFlipped = false
    private var vocabList = emptyList<Vocabulary>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFlashcardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }
        
        binding.cardFlashcard.setOnClickListener {
            flipCard()
        }

        binding.btnKnewIt.setOnClickListener {
            if (currentIndex < vocabList.size) {
                viewModel.markAsKnewIt(vocabList[currentIndex])
                nextCard()
            }
        }

        binding.btnReviewAgain.setOnClickListener {
            nextCard()
        }
    }

    private fun observeViewModel() {
        viewModel.vocabularyList.observe(viewLifecycleOwner) { list ->
            vocabList = list
            updateCard()
        }
    }

    private fun updateCard() {
        if (vocabList.isEmpty() || currentIndex >= vocabList.size) {
            findNavController().popBackStack()
            return
        }

        val vocab = vocabList[currentIndex]
        binding.tvFrontWord.text = vocab.word
        binding.tvPhonetic.text = vocab.phonetic ?: ""
        binding.tvBackMeaning.text = vocab.meaning
        binding.tvExample.text = vocab.example
        
        binding.tvProgress.text = "${currentIndex + 1} / ${vocabList.size}"
        
        // Reset flip state
        isFlipped = false
        binding.layoutFront.visibility = View.VISIBLE
        binding.layoutBack.visibility = View.GONE
    }

    private fun flipCard() {
        if (isFlipped) {
            binding.layoutFront.visibility = View.VISIBLE
            binding.layoutBack.visibility = View.GONE
        } else {
            binding.layoutFront.visibility = View.GONE
            binding.layoutBack.visibility = View.VISIBLE
        }
        isFlipped = !isFlipped
    }

    private fun nextCard() {
        currentIndex++
        updateCard()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
