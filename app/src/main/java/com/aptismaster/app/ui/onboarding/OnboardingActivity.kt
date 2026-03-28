package com.aptismaster.app.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.R
import com.aptismaster.app.databinding.ActivityOnboardingBinding
import com.aptismaster.app.databinding.ItemOnboardingSlideBinding
import com.aptismaster.app.ui.main.MainActivity

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()

        binding.btnNext.setOnClickListener {
            if (binding.viewPager.currentItem < 2) {
                binding.viewPager.currentItem += 1
            } else {
                finishOnboarding()
            }
        }

        binding.btnSkip.setOnClickListener {
            finishOnboarding()
        }

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                if (position == 2) {
                    binding.btnNext.setText(R.string.get_started)
                } else {
                    binding.btnNext.setText(R.string.next)
                }
            }
        })
    }

    private fun setupViewPager() {
        val slides = listOf(
            OnboardingSlide(R.string.onboarding_title_1, R.string.onboarding_desc_1, R.drawable.ic_app_logo),
            OnboardingSlide(R.string.onboarding_title_2, R.string.onboarding_desc_2, R.drawable.ic_learn),
            OnboardingSlide(R.string.onboarding_title_3, R.string.onboarding_desc_3, R.drawable.ic_history)
        )

        binding.viewPager.adapter = OnboardingAdapter(slides)
        binding.dotsIndicator.attachTo(binding.viewPager)
    }

    private fun finishOnboarding() {
        AptisApplication.instance.preferenceManager.isFirstRun = false
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    data class OnboardingSlide(val titleRes: Int, val descRes: Int, val iconRes: Int)

    inner class OnboardingAdapter(private val slides: List<OnboardingSlide>) :
        RecyclerView.Adapter<OnboardingAdapter.SlideViewHolder>() {

        inner class SlideViewHolder(val itemBinding: ItemOnboardingSlideBinding) :
            RecyclerView.ViewHolder(itemBinding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlideViewHolder {
            return SlideViewHolder(
                ItemOnboardingSlideBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            )
        }

        override fun onBindViewHolder(holder: SlideViewHolder, position: Int) {
            val slide = slides[position]
            holder.itemBinding.apply {
                tvTitle.setText(slide.titleRes)
                tvDescription.setText(slide.descRes)
                ivOnboarding.setImageResource(slide.iconRes)
            }
        }

        override fun getItemCount() = slides.size
    }
}
