package org.lessons.java.pokedex.repository;

import org.lessons.java.pokedex.model.TypePokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeRepository extends JpaRepository<TypePokemon, Integer> {
}
