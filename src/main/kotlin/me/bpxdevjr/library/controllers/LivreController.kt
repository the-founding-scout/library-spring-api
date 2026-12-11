package me.bpxdevjr.library.controllers

import me.bpxdevjr.library.dto.LivreRequest
import me.bpxdevjr.library.dto.livre.LivreResponse
import me.bpxdevjr.library.services.LivreService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/livres")
class LivreController(val livreService: LivreService) {

    @PostMapping
    fun addBook(@RequestBody request: LivreRequest) = livreService.createBook(request)

    @GetMapping
    fun getBooks(): List<LivreResponse> = livreService.getBooks()

    @GetMapping("/{id}")
    fun getBookById(@PathVariable id: Int) = livreService.getBookById(id)

    @PutMapping("/{id}")
    fun updateBook(@PathVariable id: Int, @RequestBody request: LivreRequest) = livreService.updateBook(id, request)

    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Int) = livreService.deleteBookById(id)
}