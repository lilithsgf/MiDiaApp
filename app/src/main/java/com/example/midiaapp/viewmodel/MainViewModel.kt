package com.example.midiaapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.midiaapp.model.EstadoRepository

class MainViewModel : ViewModel(){
    private val estadoRepository = EstadoRepository()
    val estado: LiveData<String> = estadoRepository.estado

    fun actualizarEstado(etapa: String) {
        estadoRepository.actualizarEstado(etapa)
    }
}