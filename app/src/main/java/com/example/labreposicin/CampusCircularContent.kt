package com.example.labreposicin

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CampusCircularContent(
    visibleResources: List<Resource>,
    categories: List<String>,
    selectedCategory: String,
    availableOnly: Boolean,
    onCategorySelected: (String) -> Unit,
    onAvailableOnlyChange: (Boolean) -> Unit,
    onResourceRequested: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val availableCount = visibleResources.count { resource ->
        resource.isAvailable
    }

    val categoryCount = countByCategory(visibleResources)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Campus Circular")

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${visibleResources.size} recursos visibles · $availableCount disponibles"
        )

        Text(
            text = categoryCount.entries.joinToString(" · ") { entry ->
                "${entry.key}: ${entry.value}"
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            Button(
                onClick = {
                    onCategorySelected("Todas")
                }
            ) {
                Text(text = "Todas")
            }

            categories.forEach { category ->
                Button(
                    onClick = {
                        onCategorySelected(category)
                    }
                ) {
                    Text(text = category)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                onAvailableOnlyChange(!availableOnly)
            }
        ) {
            if (availableOnly) {
                Text(text = "Solo disponibles: SÍ")
            } else {
                Text(text = "Solo disponibles: NO")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (visibleResources.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "No hay recursos para los filtros seleccionados")
            }
        } else {
            visibleResources.forEach { resource ->
                ResourceCard(
                    resource = resource,
                    onRequest = onResourceRequested
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun CampusCircularPreview() {
    CampusCircularContent(
        visibleResources = initialResources,
        categories = listOf(
            "Tecnología",
            "Clima",
            "Laboratorio"
        ),
        selectedCategory = "Todas",
        availableOnly = false,
        onCategorySelected = {},
        onAvailableOnlyChange = {},
        onResourceRequested = {}
    )
}