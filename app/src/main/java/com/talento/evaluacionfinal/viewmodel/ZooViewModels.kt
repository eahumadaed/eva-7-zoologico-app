package com.talento.evaluacionfinal.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.repository.ZooRepository
import kotlinx.coroutines.launch

class AnimalListViewModel(
    private val repository: ZooRepository
) : ViewModel() {

    val animals: LiveData<List<AnimalEntity>> = repository.observeAnimals()

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun refreshAnimals(force: Boolean = false) {
        viewModelScope.launch {
            _loading.value = true
            runCatching {
                if (force || !repository.hasLocalAnimals()) {
                    repository.refreshAnimals()
                }
            }.onFailure {
                _error.value = "Ocurrio un error. Intenta nuevamente."
            }
            _loading.value = false
        }
    }

    fun clearError() {
        _error.value = null
    }
}

class AnimalDetailViewModel(
    private val repository: ZooRepository,
    private val animalId: Int
) : ViewModel() {

    val animal: LiveData<AnimalEntity?> = repository.observeAnimal(animalId)

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadDetail() {
        viewModelScope.launch {
            _loading.value = true
            runCatching { repository.refreshAnimalDetail(animalId) }
                .onFailure { _error.value = "Ocurrio un error. Intenta nuevamente." }
            _loading.value = false
        }
    }

    fun clearError() {
        _error.value = null
    }
}

class AnimalListViewModelFactory(
    private val repository: ZooRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimalListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AnimalListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

class AnimalDetailViewModelFactory(
    private val repository: ZooRepository,
    private val animalId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimalDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AnimalDetailViewModel(repository, animalId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

data class ContactEmailPayload(
    val subject: String,
    val body: String
)

class ContactViewModel : ViewModel() {

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _launchEmail = MutableLiveData<ContactEmailPayload?>()
    val launchEmail: LiveData<ContactEmailPayload?> = _launchEmail

    fun submitContact(
        animalName: String,
        visitorName: String,
        visitorEmail: String,
        visitorMessage: String
    ) {
        val safeName = visitorName.trim()
        val safeEmail = visitorEmail.trim()
        val safeMessage = visitorMessage.trim()

        when {
            safeName.length < 3 -> _error.value = "Ingresa un nombre valido."
            !android.util.Patterns.EMAIL_ADDRESS.matcher(safeEmail).matches() ->
                _error.value = "Ingresa un correo valido."
            safeMessage.length < 10 -> _error.value = "Escribe un mensaje mas completo."
            else -> {
                _launchEmail.value = ContactEmailPayload(
                    subject = "Solicitud de visita: $animalName",
                    body = buildString {
                        appendLine("Hola equipo del zoologico,")
                        appendLine()
                        appendLine("Quiero solicitar informacion para visitar al animal: $animalName.")
                        appendLine("Nombre: $safeName")
                        appendLine("Correo: $safeEmail")
                        appendLine()
                        appendLine("Mensaje:")
                        append(safeMessage)
                    }
                )
            }
        }
    }

    fun clearError() {
        _error.value = null
    }

    fun clearLaunchEmail() {
        _launchEmail.value = null
    }
}
