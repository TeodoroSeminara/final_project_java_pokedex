package org.lessons.java.pokedex.controller;

import jakarta.validation.Valid;
import org.lessons.java.pokedex.model.Pokemon;
import org.lessons.java.pokedex.service.PokemonService;
import org.lessons.java.pokedex.service.TypeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/")
public class PokemonController {

    private final PokemonService pokemonService;
    private final TypeService typeService;

    public PokemonController(PokemonService pokemonService, TypeService typeService) {
        this.pokemonService = pokemonService;
        this.typeService = typeService;
    }

    @GetMapping
    public String index(Model model) {
        List<Pokemon> pokemonList = pokemonService.findAllPokemon();
        model.addAttribute("pokemons", pokemonList);
        return "pokemons/index";
    }

    @GetMapping("/pokemon/{id}")
    public String show(@PathVariable Integer id, Model model) {
        Pokemon pokemon = pokemonService.findById(id);
        model.addAttribute("pokemon", pokemon);
        return "pokemons/show";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("pokemon", new Pokemon());
        model.addAttribute("types", typeService.findAllType());
        return "pokemons/create-or-edit";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("pokemon") Pokemon pokemonForm, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("types", typeService.findAllType());
            return "pokemons/create-or-edit";
        }
        pokemonService.createPokemon(pokemonForm);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("pokemon", pokemonService.findById(id));
        model.addAttribute("edit", true);
        model.addAttribute("types", typeService.findAllType());
        return "pokemons/create-or-edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @Valid @ModelAttribute("pokemon") Pokemon pokemonForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("edit", true);
            model.addAttribute("types", typeService.findAllType());
            return "pokemons/create-or-edit";
        }
        pokemonService.createPokemon(pokemonForm);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        pokemonService.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "search") String search, Model model) {
        List<Pokemon> pokemon = pokemonService.searchPokemon(search);
        model.addAttribute("pokemons", pokemon);
        return "pokemons/index";
    }
}
