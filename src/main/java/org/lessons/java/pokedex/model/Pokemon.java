package org.lessons.java.pokedex.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "pokemons")
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Il numero del Pokédex nazionale non può essere vuoto")
    @Min(value = 1, message = "Il numero del Pokédex deve essere almeno 1")
    @Column(name = "national_n", nullable = false)
    private Integer nationalN;

    @NotBlank(message = "Il nome non può essere vuoto")
    @Column(nullable = false)
    @Size(max = 100, message = "Il nome non può essere più lungo di 100 caratteri")
    private String name;

    @NotBlank(message = "La specie non può essere vuota")
    @Column(nullable = false)
    @Size(max = 100, message = "La specie non può avere più di 100 caratteri")
    private String species;

    @NotNull(message = "L altezza non può essere vuota")
    @Column(nullable = false)
    private Double height;

    @NotNull(message = "Il peso non può essere vuoto")
    @Column(nullable = false)
    private Double weight;

    @NotBlank(message = "Il link della foto non può essere vuoto")
    @Column(name = "sprite_img", nullable = false)
    private String spriteImg;

    @NotBlank(message = "Il link della gif non può essere vuoto")
    @Column(name = "sprite_gif",nullable = false)
    private String spriteGif;

    @ManyToMany
    @JoinTable(name = "type_pokemon", joinColumns = @JoinColumn(name = "pokemon_id"), inverseJoinColumns = @JoinColumn(name = "type_id"))
    @OrderBy("type ASC")
    @JsonManagedReference
    private Set<TypePokemon> types = new HashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNationalN() {
        return nationalN;
    }

    public void setNationalN(Integer nationalN) {
        this.nationalN = nationalN;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public String getSpriteImg() {
        return spriteImg;
    }

    public void setSpriteImg(String spriteImg) {
        this.spriteImg = spriteImg;
    }

    public String getSpriteGif() {
        return spriteGif;
    }

    public void setSpriteGif(String spriteGif) {
        this.spriteGif = spriteGif;
    }

    public Set<TypePokemon> getTypes() {
        return types;
    }

    public void setTypes(Set<TypePokemon> types) {
        this.types = types;
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "name='" + name + '\'' +
                ", nationalN=" + nationalN +
                '}';
    }
}
