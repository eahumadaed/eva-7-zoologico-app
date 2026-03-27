package com.talento.evaluacionfinal.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.talento.evaluacionfinal.R
import com.talento.evaluacionfinal.ZooApplication
import com.talento.evaluacionfinal.databinding.FragmentAnimalListBinding
import com.talento.evaluacionfinal.viewmodel.AnimalListViewModel
import com.talento.evaluacionfinal.viewmodel.AnimalListViewModelFactory

class AnimalListFragment : Fragment() {

    private var _binding: FragmentAnimalListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AnimalListViewModel by viewModels {
        AnimalListViewModelFactory((requireActivity().application as ZooApplication).repository)
    }

    private val adapter = AnimalAdapter { animal ->
        findNavController().navigate(
            R.id.action_animalListFragment_to_animalDetailFragment,
            Bundle().apply {
                putInt("animalId", animal.id)
            }
        )
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnimalListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.animalRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.animalRecyclerView.adapter = adapter
        binding.refreshButton.setOnClickListener { viewModel.refreshAnimals(force = true) }

        observeState()

        if (savedInstanceState == null) {
            viewModel.refreshAnimals()
        }
    }

    private fun observeState() = with(binding) {
        viewModel.animals.observe(viewLifecycleOwner) { animals ->
            adapter.submitList(animals)
            emptyStateText.isVisible = animals.isEmpty()
        }

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            progressIndicator.isVisible = loading
        }

        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (!message.isNullOrBlank()) {
                Snackbar.make(root, message, Snackbar.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
