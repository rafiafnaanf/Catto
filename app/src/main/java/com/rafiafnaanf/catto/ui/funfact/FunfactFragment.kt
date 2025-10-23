package com.rafiafnaanf.catto.ui.funfact

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.rafiafnaanf.catto.databinding.FragmentFunfactBinding

class FunfactFragment : Fragment() {

    private var _binding: FragmentFunfactBinding? = null
    private val binding get() = _binding!!
    private lateinit var funfactViewModel: FunfactViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        funfactViewModel = ViewModelProvider(this).get(FunfactViewModel::class.java)
        _binding = FragmentFunfactBinding.inflate(inflater, container, false)

        funfactViewModel.funFactText.observe(viewLifecycleOwner) { fact ->
            binding.funFactTextView.text = fact
        }

        binding.refreshButton.setOnClickListener {
            funfactViewModel.fetchNewFact()
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}