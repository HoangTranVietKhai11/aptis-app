package com.aptismaster.app.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aptismaster.app.R
import com.aptismaster.app.databinding.FragmentLearnBinding
import com.aptismaster.app.databinding.ItemSkillCardBinding

class LearnFragment : Fragment() {

    private var _binding: FragmentLearnBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLearnBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val skills = listOf(
            SkillItem(getString(R.string.skill_vocabulary), "Expand your lexicon with flashcards", R.drawable.ic_learn, R.id.vocabularyFragment),
            SkillItem(getString(R.string.skill_grammar), "Master the rules and structures", R.drawable.ic_history, R.id.grammarFragment)
            // Add more skills as fragments are ready
        )

        binding.rvSkills.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = SkillAdapter(skills) { skill ->
                findNavController().navigate(skill.destinationId)
            }
        }
    }

    data class SkillItem(val name: String, val desc: String, val iconRes: Int, val destinationId: Int)

    inner class SkillAdapter(private val skills: List<SkillItem>, private val onClick: (SkillItem) -> Unit) :
        RecyclerView.Adapter<SkillAdapter.ViewHolder>() {

        inner class ViewHolder(val itemBinding: ItemSkillCardBinding) : RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            return ViewHolder(ItemSkillCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val skill = skills[position]
            holder.itemBinding.apply {
                tvSkillName.text = skill.name
                tvSkillDesc.text = skill.desc
                ivSkillIcon.setImageResource(skill.iconRes)
                root.setOnClickListener { onClick(skill) }
            }
        }

        override fun getItemCount() = skills.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
