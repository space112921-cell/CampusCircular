package com.example.labreposicin

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun CampusCircularScreen() {

    var resources by remember {
        mutableStateOf(initialResources)
    }

    var selectedCategory by remember {
        mutableStateOf("Todas")
    }

    var availableOnly by remember {
        mutableStateOf(false)
    }

    val categories = resources
        .map { resource -> resource.category }
        .distinct()

    val visibleResources = filterResources(
        resources = resources,
        selectedCategory = selectedCategory,
        availableOnly = availableOnly
    )

    CampusCircularContent(
        visibleResources = visibleResources,
        categories = categories,
        selectedCategory = selectedCategory,
        availableOnly = availableOnly,

        onCategorySelected = { category ->
            selectedCategory = category
        },

        onAvailableOnlyChange = { newValue ->
            availableOnly = newValue
        },

        onResourceRequested = { resourceId ->
            resources = resources.map { resource ->

                if (resource.id == resourceId) {
                    resource.copy(isAvailable = false)
                } else {
                    resource
                }
            }
        }
    )
}