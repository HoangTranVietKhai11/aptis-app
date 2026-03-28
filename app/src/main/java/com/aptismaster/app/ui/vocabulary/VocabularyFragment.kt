package com.aptismaster.app.ui.vocabulary

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.R
import com.aptismaster.app.data.model.Vocabulary
import com.aptismaster.app.databinding.FragmentVocabularyBinding
import com.aptismaster.app.databinding.ItemVocabWordBinding
import com.aptismaster.app.ui.viewmodel.ViewModelFactory
import com.aptismaster.app.ui.viewmodel.VocabularyViewModel

class VocabularyFragment : Fragment() {

    private var _binding: FragmentVocabularyBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VocabularyViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVocabularyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupClickListeners() {
        binding.btnFlashcards.setOnClickListener {
            findNavController().navigate(R.id.action_vocab_to_flashcard)
        }
        binding.btnQuiz.setOnClickListener {
            findNavController().navigate(R.id.action_vocab_to_quiz)
        }
    }

    private fun setupRecyclerView() {
        val adapter = WordBankAdapter()
        binding.rvWordBank.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = adapter
        }
    }

    private fun observeViewModel() {
        viewModel.vocabularyList.observe(viewLifecycleOwner) { list ->
            (binding.rvWordBank.adapter as WordBankAdapter).setItems(list)
        }
    }

    inner class WordBankAdapter : RecyclerView.Adapter<WordBankAdapter.ViewHolder>() {
        private var items = emptyList<Vocabulary>()

        fun setItems(newItems: List<Vocabulary>) {
            items = newItems
            notifyDataSetChanged()
        }

        inner class ViewHolder(val itemBinding: ItemVocabWordBinding) : RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            return ViewHolder(ItemVocabWordBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.itemBinding.apply {
                tvWord.text = item.word
                tvMeaning.text = item.meaning
                tvCategory.text = item.category
            }
        }

        override fun getItemCount() = items.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
