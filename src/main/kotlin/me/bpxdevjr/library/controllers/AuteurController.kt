package me.bpxdevjr.library.controllers

import me.bpxdevjr.library.dto.auteur.AuteurRequest
import me.bpxdevjr.library.dto.auteur.AuteurResponse
import me.bpxdevjr.library.entities.Auteur
import me.bpxdevjr.library.services.AuteurService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/auteurs")
class AuteurController (private val auteurService: AuteurService) {

    @PostMapping
    fun addAuteur(@RequestBody request: AuteurRequest) = auteurService.createAuteur(request)

    @GetMapping
    fun getAuteurs(): List<AuteurResponse> = auteurService.getAuteurs()

    @GetMapping("/{id}")
    fun getAuteur(@PathVariable id: Int): AuteurResponse? = auteurService.getAuteurById(id)

    @PutMapping("/{id}")
    fun updateAuteur(@PathVariable id: Int,@RequestBody request: AuteurRequest): AuteurResponse = auteurService.updateAuteur(id, request)

    @DeleteMapping("/{id}")
    fun deleteAuteur(@PathVariable id: Int) = auteurService.deleteAuteurById(id)
}