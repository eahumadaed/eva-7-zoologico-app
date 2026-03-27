package com.talento.evaluacionfinal.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import coil.load
import com.google.android.material.snackbar.Snackbar
import com.talento.evaluacionfinal.R
import com.talento.evaluacionfinal.ZooApplication
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.databinding.FragmentAnimalDetailBinding
import com.talento.evaluacionfinal.viewmodel.AnimalDetailViewModel
import com.talento.evaluacionfinal.viewmodel.AnimalDetailViewModelFactory

class AnimalDetailFragment : Fragment() {

    private var _binding: FragmentAnimalDetailBinding? = null
    private val binding get() = _binding!!

    private val animalId: Int by lazy {
        requireArguments().getInt("animalId")
    }

    private val viewModel: AnimalDetailViewModel by viewModels {
        AnimalDetailViewModelFactory(
            repository = (requireActivity().application as ZooApplication).repository,
            animalId = animalId
        )
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnimalDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.topAppBar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        observeState()
        viewModel.loadDetail()
    }

    private fun observeState() = with(binding) {
        viewModel.animal.observe(viewLifecycleOwner) { animal ->
            animal?.let { renderAnimal(it) }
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

    private fun renderAnimal(animal: AnimalEntity) = with(binding) {
        animalImage.load(animal.imagen)
        animalName.text = animal.nombre
        animalSpecies.text = animal.especie
        animalStatus.text = animal.estadoDeConservacion.orEmpty()
        animalHabitat.text = animal.habitat
        animalDiet.text = animal.dieta
        animalDescription.text = animal.descripcion.orEmpty()
        animalLifeValue.text = animal.esperanzaDeVida.orEmpty()
        animalWeightValue.text = animal.pesoPromedio.orEmpty()
        animalHeightValue.text = animal.alturaPromedio.orEmpty()
        factsValue.text = animal.datosCuriosos.toBulletList()
        foodsValue.text = animal.comidasFavoritas.toBulletList()
        predatorsValue.text = animal.predadoresNaturales.toBulletList()
        contactButton.setOnClickListener { openContactForm(animal) }
    }

    private fun openContactForm(animal: AnimalEntity) {
        findNavController().navigate(
            R.id.action_animalDetailFragment_to_contactFragment,
            Bundle().apply {
                putString("animalName", animal.nombre)
            }
        )
    }

    private fun List<String>.toBulletList(): String {
        return if (isEmpty()) "-" else joinToString("\n") { "• $it" }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
