package org.lessons.java.pokedex.controller;

import org.lessons.java.pokedex.model.Pokemon;
import org.lessons.java.pokedex.service.PokemonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
@CrossOrigin(origins = "http://localhost:5173")
public class PokemonRestController {

    private final PokemonService pokemonService;


    public PokemonRestController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    public List<Pokemon> index() {
        return pokemonService.findAllPokemon();
    }

    @GetMapping("/{id}")
    public Pokemon show(@PathVariable Integer id){
        return pokemonService.findById(id);
    }

}
