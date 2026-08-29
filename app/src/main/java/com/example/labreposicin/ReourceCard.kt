package com.example.labreposicin

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ResourceCard(
    resource: Resource,
    onRequest: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = resource.name)
            Text(text = "Categoría: ${resource.category}")
            Text(text = "Prestador: ${resource.lender}")
            Text(text = "Nota: ${resource.displayNote()}")

            if (resource.isAvailable) {
                Text(text = "Estado: Disponible")
            } else {
                Text(text = "Estado: No disponible")
            }

            Button(
                onClick = {
                    onRequest(resource.id)
                },
                enabled = resource.isAvailable
            ) {
                Text(text = "Solicitar")
            }
        }
    }
}
