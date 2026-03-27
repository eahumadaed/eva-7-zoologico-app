package com.talento.evaluacionfinal.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.talento.evaluacionfinal.R
import com.talento.evaluacionfinal.databinding.FragmentContactBinding
import com.talento.evaluacionfinal.viewmodel.ContactViewModel

class ContactFragment : Fragment() {

    private var _binding: FragmentContactBinding? = null
    private val binding get() = _binding!!

    private val animalName: String by lazy {
        requireArguments().getString("animalName").orEmpty()
    }

    private val viewModel: ContactViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.topAppBar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        binding.contactIntro.text = getString(R.string.contact_intro, animalName)

        if (binding.messageEditText.text.isNullOrBlank()) {
            binding.messageEditText.setText(getString(R.string.contact_prefill_message, animalName))
        }

        binding.sendButton.setOnClickListener {
            viewModel.submitContact(
                animalName = animalName,
                visitorName = binding.nameEditText.text?.toString().orEmpty(),
                visitorEmail = binding.emailEditText.text?.toString().orEmpty(),
                visitorMessage = binding.messageEditText.text?.toString().orEmpty()
            )
        }

        observeState()
    }

    private fun observeState() = with(binding) {
        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (!message.isNullOrBlank()) {
                Snackbar.make(root, message, Snackbar.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }

        viewModel.launchEmail.observe(viewLifecycleOwner) { payload ->
            if (payload != null) {
                openEmail(payload.subject, payload.body)
                viewModel.clearLaunchEmail()
            }
        }
    }

    private fun openEmail(subject: String, body: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf("info@tuzoologico.com"))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        startActivity(Intent.createChooser(intent, getString(R.string.contact_button)))
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
