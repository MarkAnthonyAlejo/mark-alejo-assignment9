package com.example.recipeapp.controller;

import com.example.recipeapp.Recipe;
import com.example.recipeapp.service.RecipeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RecipeController {

    private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }

    @GetMapping("/all-recipes")
    public List<Recipe> all() {
        return service.getAllRecipes();
    }

    @GetMapping("/gluten-free")
    public List<Recipe> glutenFree() {
        return service.getGlutenFreeRecipes();
    }

    @GetMapping("/vegan")
    public List<Recipe> vegan() {
        return service.getVeganRecipes();
    }

    @GetMapping("/vegan-and-gluten-free")
    public List<Recipe> veganAndGlutenFree() {
        return service.getVeganAndGlutenFreeRecipes();
    }

    @GetMapping("/vegetarian")
    public List<Recipe> vegetarian() {
        return service.getVegetarianRecipes();
    }
}
