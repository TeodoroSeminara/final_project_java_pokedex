package org.lessons.java.pokedex.controller;

import jakarta.validation.Valid;
import org.lessons.java.pokedex.model.TypePokemon;
import org.lessons.java.pokedex.service.TypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/type")
public class TypeController {

    private final TypeService typeService;

    public TypeController(TypeService typeService) {
        this.typeService = typeService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("types", typeService.findAllType());
        return "types/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("typePokemon", new TypePokemon());
        return "types/create-or-edit";
    }

    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("typePokemon") TypePokemon formType,
                        BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "types/create-or-edit";
        }
        typeService.createType(formType);
        return "redirect:/type";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("typePokemon", typeService.findById(id));
        model.addAttribute("edit", true);
        return "types/create-or-edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @Valid @ModelAttribute("typePokemon") TypePokemon formType,
                         BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("edit", true);
            return "types/create-or-edit";
        }

        typeService.createType(formType);
        return "redirect:/type";
    }


    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){
        typeService.delete(id);
        return "redirect:/type";
    }
}
