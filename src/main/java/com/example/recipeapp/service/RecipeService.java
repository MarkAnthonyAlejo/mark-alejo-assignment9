package com.example.recipeapp.service;

import com.example.recipeapp.Recipe;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class RecipeService {

    private final List<Recipe> recipes = new ArrayList<>();

    public RecipeService() {
        try {
            loadRecipes();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load recipes", e);
        }
    }

    private void loadRecipes() throws IOException {
        InputStream in = getClass().getClassLoader().getResourceAsStream("recipe.txt");
        if (in == null) {
            throw new IOException("resource recipe.txt not found in classpath (src/main/resources)");
        }

        try (InputStreamReader reader = new InputStreamReader(in);
             CSVParser csvParser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader)) {

            for (CSVRecord record : csvParser) {
                Recipe recipe = new Recipe();

                recipe.setCookingMinutes(parseInteger(record.get("cookingMinutes")));
                recipe.setDairyFree(parseBoolean(record.get("dairyFree")));
                recipe.setGlutenFree(parseBoolean(record.get("glutenFree")));
                recipe.setInstructions(record.get("instructions"));
                recipe.setPreparationMinutes(parseDouble(record.get("preparationMinutes")));
                recipe.setPricePerServing(parseDouble(record.get("pricePerServing")));
                recipe.setReadyInMinutes(parseInteger(record.get("readyInMinutes")));
                recipe.setServings(parseInteger(record.get("servings")));
                recipe.setSpoonacularScore(parseDouble(record.get("spoonacularScore")));
                recipe.setTitle(record.get("title"));
                recipe.setVegan(parseBoolean(record.get("vegan")));
                recipe.setVegetarian(parseBoolean(record.get("vegetarian")));

                recipes.add(recipe);
            }
        }
    }

    // Helper parsers that tolerate empty strings
    private Integer parseInteger(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try { return Integer.valueOf(s.trim()); } catch (NumberFormatException e) { return null; }
    }

    private Double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        try { return Double.valueOf(s.trim()); } catch (NumberFormatException e) { return null; }
    }

    private Boolean parseBoolean(String s) {
        if (s == null || s.trim().isEmpty()) return null;
        return Boolean.valueOf(s.trim());
    }

    // Public API
    public List<Recipe> getAllRecipes() { return recipes; }

    public List<Recipe> getGlutenFreeRecipes() {
        return recipes.stream().filter(r -> Boolean.TRUE.equals(r.getGlutenFree())).toList();
    }

    public List<Recipe> getVeganRecipes() {
        return recipes.stream().filter(r -> Boolean.TRUE.equals(r.getVegan())).toList();
    }

    public List<Recipe> getVeganAndGlutenFreeRecipes() {
        return recipes.stream()
                .filter(r -> Boolean.TRUE.equals(r.getVegan()) && Boolean.TRUE.equals(r.getGlutenFree()))
                .toList();
    }

    public List<Recipe> getVegetarianRecipes() {
        return recipes.stream().filter(r -> Boolean.TRUE.equals(r.getVegetarian())).toList();
    }
}
