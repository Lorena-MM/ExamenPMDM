package com.utad.examenPMDM.viewmodel

import androidx.lifecycle.*
import com.utad.examenPMDM.model.Pais
import com.utad.examenPMDM.repository.PaisRepository
import kotlinx.coroutines.launch

class PaisDetalleViewModel : ViewModel() {
    private val repository = PaisRepository()
    private val _pais = MutableLiveData<Pais>()
    val pais: LiveData<Pais> get() = _pais

    fun fetchPaisDetalle(id: Int) {
        viewModelScope.launch {
            val response = repository.getPaisDetalle(id)
            if (response.isSuccessful) {
                _pais.postValue(response.body())
            }
        }
    }
}