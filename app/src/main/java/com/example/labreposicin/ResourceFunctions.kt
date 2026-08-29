package com.example.labreposicin

fun filterResources(
    resources: List<Resource>,
    selectedCategory: String,
    availableOnly: Boolean
): List<Resource> {

    return resources.filter { resource ->

        val matchesCategory =
            selectedCategory == "Todas" || resource.category == selectedCategory
        val matchesAvailability =
            !availableOnly || resource.isAvailable

        matchesCategory && matchesAvailability
    }
}
fun countByCategory(resources: List<Resource>): Map<String, Int> {
    return resources
        .groupBy { resource -> resource.category }
        .map { entry -> entry.key to entry.value.size }
        .toMap()
}