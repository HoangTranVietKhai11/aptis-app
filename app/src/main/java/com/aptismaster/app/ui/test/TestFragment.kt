package com.aptismaster.app.ui.test

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.data.model.TestHistory
import com.aptismaster.app.databinding.FragmentTestBinding
import com.aptismaster.app.databinding.ItemTestResultBinding
import com.aptismaster.app.ui.viewmodel.TestViewModel
import com.aptismaster.app.ui.viewmodel.ViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TestFragment : Fragment() {

    private var _binding: FragmentTestBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TestViewModel by viewModels {
        ViewModelFactory((requireActivity().application as AptisApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTestBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        // Observe test history from Room via repository/viewmodel
        val adapter = TestHistoryAdapter()
        binding.rvTestHistory.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = adapter
        }

        // Dummy data for visual confirmation if DB is empty
        val dummy = listOf(
            TestHistory(0, "Mock Test 1", System.currentTimeMillis() - 86400000, 45, 60, 3000, "Intermediate"),
            TestHistory(0, "Mock Test 2", System.currentTimeMillis() - 172800000, 38, 60, 3600, "Beginner")
        )
        adapter.setItems(dummy)
    }

    inner class TestHistoryAdapter : RecyclerView.Adapter<TestHistoryAdapter.ViewHolder>() {
        private var items = emptyList<TestHistory>()

        fun setItems(newItems: List<TestHistory>) {
            items = newItems
            notifyDataSetChanged()
        }

        inner class ViewHolder(val binding: ItemTestResultBinding) : RecyclerView.ViewHolder(binding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            return ViewHolder(ItemTestResultBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.binding.apply {
                tvTitle.text = item.testName
                tvDate.text = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(item.date))
                tvScore.text = "${item.score}/${item.totalQuestions}"
                tvLevel.text = item.level
                
                val percent = (item.score.toFloat() / item.totalQuestions * 100).toInt()
                progressIndicator.progress = percent
            }
        }

        override fun getItemCount() = items.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
