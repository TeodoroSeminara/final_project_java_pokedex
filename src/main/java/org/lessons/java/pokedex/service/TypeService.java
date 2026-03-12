package org.lessons.java.pokedex.service;

import org.lessons.java.pokedex.exception.TypeNotFoundException;
import org.lessons.java.pokedex.model.Pokemon;
import org.lessons.java.pokedex.model.TypePokemon;
import org.lessons.java.pokedex.repository.TypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TypeService {

    private final TypeRepository typeRepository;

    public TypeService(TypeRepository typeRepository) {
        this.typeRepository = typeRepository;
    }

    public List<TypePokemon> findAllType() {
        return typeRepository.findAll();
    }

    public TypePokemon findById(Integer id) {
        return typeRepository.findById(id).orElseThrow(() -> new TypeNotFoundException("Il tipo con id " + id + " non trovato"));
    }

    public TypePokemon createType(TypePokemon typePokemon) {
        return typeRepository.save(typePokemon);
    }

    public void delete(Integer id) {
        TypePokemon type = findById(id);
        for (Pokemon pokemons : type.getPokemons()){
         pokemons.getTypes().remove(type);
        }
        typeRepository.delete(type);
    }
}
