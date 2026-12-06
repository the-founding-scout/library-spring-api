package me.bpxdevjr.library.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "livre")
class Livre(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val titre: String,

    val isbn: String,

    val anneePublication: Int,

    @ManyToOne
    @JoinColumn(name = "auteur_id", nullable = false)
    val auteur: Auteur,

    @ManyToMany
    @JoinTable(
        name = "livre_categorie",
        joinColumns = [JoinColumn(name = "livre_id")],
        inverseJoinColumns = [JoinColumn(name = "categorie_id")]
    )
    val categories: MutableSet<Categorie> = mutableSetOf()
)
