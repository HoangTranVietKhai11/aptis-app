package com.aptismaster.app.ui.grammar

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
import com.aptismaster.app.data.model.GrammarTopic
import com.aptismaster.app.databinding.FragmentGrammarBinding
import com.aptismaster.app.databinding.ItemSkillCardBinding
import com.aptismaster.app.ui.viewmodel.GrammarViewModel
import com.aptismaster.app.ui.viewmodel.ViewModelFactory

class GrammarFragment : Fragment() {

    private var _binding: FragmentGrammarBinding? = null
    private val binding get() = _binding!!

    private val viewModel: GrammarViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGrammarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.rvGrammarTopics.layoutManager = LinearLayoutManager(context)
    }

    private fun observeViewModel() {
        viewModel.grammarTopics.observe(viewLifecycleOwner) { topics ->
            binding.rvGrammarTopics.adapter = GrammarTopicAdapter(topics) { topic ->
                findNavController().navigate(R.id.action_grammar_to_lesson)
            }
        }
    }

    inner class GrammarTopicAdapter(
        private val topics: List<GrammarTopic>,
        private val onClick: (GrammarTopic) -> Unit
    ) : RecyclerView.Adapter<GrammarTopicAdapter.ViewHolder>() {

        inner class ViewHolder(val binding: ItemSkillCardBinding) : RecyclerView.ViewHolder(binding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            return ViewHolder(ItemSkillCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val topic = topics[position]
            holder.binding.apply {
                tvSkillName.text = topic.title
                tvSkillDesc.text = "Level: ${topic.level}"
                ivSkillIcon.setImageResource(R.drawable.ic_learn)
                root.setOnClickListener { onClick(topic) }
            }
        }

        override fun getItemCount() = topics.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
