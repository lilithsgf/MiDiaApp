package com.example.midiaapp.model

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData


class EstadoRepository {
    private val _estado = MutableLiveData<String>()
    val estado: LiveData<String> = _estado

    fun actualizarEstado(etapa: String) {
        _estado.value = "Etapa actual: $etapa"
    }
}