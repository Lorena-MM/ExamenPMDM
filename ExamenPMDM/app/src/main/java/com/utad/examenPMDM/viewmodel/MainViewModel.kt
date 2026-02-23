package com.utad.examenPMDM.viewmodel

import androidx.lifecycle.*
import com.utad.examenPMDM.model.Pais
import com.utad.examenPMDM.repository.PaisRepository
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository = PaisRepository()
    private val _pais = MutableLiveData<List<Pais>>()
    val pais: LiveData<List<Pais>> get() = _pais

    fun fetchPais(category: String) {
        viewModelScope.launch {
            val response = repository.getPais(category)
            if (response.isSuccessful) {
                _pais.postValue(response.body())
            }
        }
    }
}