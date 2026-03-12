package org.lessons.java.pokedex.service;

import org.lessons.java.pokedex.exception.PokemonNotFoundException;
import org.lessons.java.pokedex.model.Pokemon;
import org.lessons.java.pokedex.repository.PokemonRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository){
        this.pokemonRepository = pokemonRepository;
    }

    public List<Pokemon> findAllPokemon(){
        return pokemonRepository.findAll();
    }

    public Pokemon findById(Integer id){
        return pokemonRepository.findById(id).orElseThrow(()-> new PokemonNotFoundException("Pokemon con id:  " + id + " non trovato"));
    }

    public Pokemon createPokemon(Pokemon pokemon){
        return pokemonRepository.save(pokemon);
    }

    public void deleteById(Integer id){
        Pokemon pokemon =findById(id);
        //cancello tutte le righe collegate all'id all'interno della tabella ponte
        pokemon.getTypes().clear();
        pokemonRepository.deleteById(id);
    }

    public List<Pokemon> searchPokemon(String name){
        return pokemonRepository.findByNameContainingIgnoreCase(name);
    }
}
