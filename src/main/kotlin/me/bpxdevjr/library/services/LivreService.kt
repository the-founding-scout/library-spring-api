package me.bpxdevjr.library.services

import me.bpxdevjr.library.entities.Livre
import me.bpxdevjr.library.repositories.LivreRepository
import org.springframework.data.repository.findByIdOrNull

class LivreService (val livreRepository: LivreRepository) {

    fun getAllBooks(): List<Livre> = livreRepository.findAll()
    fun getBookById(id: Int): Livre? = livreRepository.findByIdOrNull(id)
    fun deleteBookById(id: Int) = livreRepository.deleteById(id)
}