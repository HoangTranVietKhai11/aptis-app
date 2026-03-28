package com.aptismaster.app.ui.grammar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.aptismaster.app.databinding.FragmentGrammarLessonBinding

class GrammarLessonFragment : Fragment() {

    private var _binding: FragmentGrammarLessonBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGrammarLessonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }
        
        // In a real app, passing the grammar topic via SafeArgs
        // For now, it shows static content as defined in XML
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
