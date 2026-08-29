package com.example.labreposicin

data class Resource(
    val id: Int,
    val name: String,
    val category: String,
    val lender: String,
    val isAvailable: Boolean,
    val note: String?
)

fun Resource.displayNote(): String {
    return note ?: "No hay nota"
}