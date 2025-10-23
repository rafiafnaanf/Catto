package com.rafiafnaanf.catto.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import coil.Coil
import coil.request.ImageRequest
import com.rafiafnaanf.catto.databinding.FragmentHomeBinding
import com.rafiafnaanf.catto.ui.CatImageAdapter

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var homeViewModel: HomeViewModel
    private lateinit var catImageAdapter: CatImageAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        setupViewPager()
        observeViewModel()
        return binding.root
    }

    private fun setupViewPager() {
        catImageAdapter = CatImageAdapter(emptyList())
        binding.catViewPager.adapter = catImageAdapter

        binding.catViewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                val urls = catImageAdapter.urls
                val context = binding.root.context

                if (position + 1 < urls.size) {
                    val nextUrl = urls[position + 1]
                    Coil.imageLoader(context).enqueue(
                        ImageRequest.Builder(context)
                            .data(nextUrl)
                            .allowHardware(false)
                            .build()
                    )
                }

                if (position >= catImageAdapter.itemCount - 1 && catImageAdapter.itemCount > 0) {
                    homeViewModel.loadMoreCats(count = 1)
                }
            }
        })
    }

    private fun observeViewModel() {
        homeViewModel.catImageUrls.observe(viewLifecycleOwner) { urls ->
            catImageAdapter.updateData(urls)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
