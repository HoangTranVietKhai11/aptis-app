package com.aptismaster.app.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.R
import com.aptismaster.app.databinding.FragmentHomeBinding
import com.aptismaster.app.ui.viewmodel.HomeViewModel
import com.aptismaster.app.ui.viewmodel.ViewModelFactory
import java.util.Calendar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupGreeting()
        observeViewModel()
    }

    private fun setupGreeting() {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val greetingRes = when (hour) {
            in 0..11 -> R.string.home_greeting_morning
            in 12..16 -> R.string.home_greeting_afternoon
            else -> R.string.home_greeting_evening
        }
        binding.tvGreeting.setText(greetingRes)
        
        val pref = (requireActivity().application as AptisApplication).preferenceManager
        binding.tvUserName.text = pref.userName ?: "Aptis Learner"
    }

    private fun observeViewModel() {
        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            progress?.let {
                binding.tvTotalXp.text = it.totalXp.toString()
                binding.tvStreakCount.text = it.currentStreak.toString()
                
                val currentXp = it.totalXp % 100 // Example logic
                val targetXp = 100
                binding.tvGoalProgress.text = "$currentXp/$targetXp XP"
                binding.progressBar.progress = currentXp
                
                binding.tvGoalTitle.text = "Level ${it.level} Progress"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
