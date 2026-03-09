package com.example.contactos_app.ui.theme

import com.example.contactos_app.ui.viewmodel.ContactoViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.contactos_app.data.Contacto  // ← sin la "i" debajo
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlin.collections.emptyList

@Composable
fun ListaContactosScreen(
    viewModel: ContactoViewModel,
    onAddContact: () -> Unit,
    onContactClick: (Int) -> Unit
) {
    val contactos by viewModel.contactos.collectAsState(emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddContact,
                containerColor = Color(0xFF4E6494),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar", tint = Color.White)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().background(Color(0xFFF7F8FA))) {
            Text(
                "Contactos",
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            LazyColumn {
                items(contactos) { contacto ->
                    ContactoItem(contacto = contacto, onClick = { onContactClick(contacto.id) })
                }
            }
        }
    }
}