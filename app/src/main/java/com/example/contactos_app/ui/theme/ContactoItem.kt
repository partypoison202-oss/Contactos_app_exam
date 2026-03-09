package com.example.contactos_app.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.contactos_app.data.Contacto

@Composable
fun ContactoItem(contacto: Contacto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFD1E1FF)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = contacto.nombre.take(1).uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF4A5F8D)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = contacto.nombre, fontWeight = FontWeight.Bold)
                Text(text = contacto.telefono, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}