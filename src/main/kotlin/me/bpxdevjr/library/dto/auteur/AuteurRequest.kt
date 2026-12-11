package me.bpxdevjr.library.dto.auteur

data class AuteurRequest(
    val nom: String,
    val prenom: String,
    val biographie: String? = null,
)