package com.example.contactos_app.ui.viewmodel

import ContactoDao
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactos_app.data.Contacto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ContactoViewModel(private val dao: ContactoDao) : ViewModel() {

    // Obtener todos los contactos para la lista (Pantalla 3)
    val contactos: Flow<List<Contacto>> = dao.getAllContactos()

    // Función para guardar o actualizar (Pantallas 1 y 2)
    fun upsertContacto(contacto: Contacto) {
        viewModelScope.launch {
            dao.insertContacto(contacto)
        }
    }

    // Función para borrar (Pantalla 2)
    fun borrarContacto(contacto: Contacto) {
        viewModelScope.launch {
            dao.deleteContacto(contacto)
        }
    }
}