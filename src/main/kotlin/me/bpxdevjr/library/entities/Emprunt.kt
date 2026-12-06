package me.bpxdevjr.library.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "emprunt")
class Emprunt(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    val client: Client,

    @ManyToOne
    @JoinColumn(name = "livre_id", nullable = false)
    val livre: Livre,

    val dateEmprunt: LocalDate,
    val dateEcheance: LocalDate,
    val dateRetour: LocalDate? = null
)
