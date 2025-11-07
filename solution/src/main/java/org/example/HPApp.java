package org.example;


import io.swagger.client.ApiException;
import io.swagger.client.api.ElixirsApi;
import io.swagger.client.api.IngredientsApi;
import io.swagger.client.model.ElixirDto;
import io.swagger.client.model.IngredientDto;
import org.apache.commons.collections4.CollectionUtils;

import java.io.PrintStream;
import java.util.*;
import java.util.stream.Collectors;

public class HPApp {

    private final IngredientsApi ingredientsApi;
    private final ElixirsApi elixirsApi;

    private List<IngredientDto> allIngredients;
    private List<ElixirDto> allElixirs;

    HPApp() {
        ingredientsApi = new IngredientsApi();
        elixirsApi = new ElixirsApi();
    }

    public void displayHelp(PrintStream out) throws ApiException {
        out.printf(
                "Available ingredients are: %s%n",
                getAllIngredients().stream()
                        .map(IngredientDto::getName)
                        .collect(Collectors.joining("\" \"", "\"", "\""))
        );
    }

    public List<IngredientDto> getAllIngredients() throws ApiException {
        if (null == allIngredients) {
            allIngredients = Collections.unmodifiableList(
                    ingredientsApi.ingredientsGet(null)
            );
        }
        return allIngredients;
    }

    public Collection<String> listInvalidIngredientNames(String ... ingredientNames) throws ApiException {
        final List<String> allIngredientNames = getAllIngredients().stream().map(IngredientDto::getName).toList();
        final List<String> availableIngredientNames = Arrays.stream(ingredientNames).toList();
        return CollectionUtils.subtract(availableIngredientNames, allIngredientNames);
    }

    public List<ElixirDto> getAllElixirs() throws ApiException {
        if (null == allElixirs) {
            allElixirs = Collections.unmodifiableList(elixirsApi.elixirsGet(null, null, null, null, null));
        }
        return allElixirs;
    }

    public List<String> getElixirsFromIngredientsSearch(String ... ingredientNames) throws ApiException {
        List<IngredientDto> availableIngredients = getIngredientsFromIngredientNames(ingredientNames);

        return getAllElixirs().stream()
                .filter(e -> !e.getIngredients().isEmpty())
                .filter(e -> CollectionUtils.subtract(e.getIngredients(), availableIngredients).isEmpty())
                .map(ElixirDto::getName)
                .sorted()
                .toList();
    }

    public List<IngredientDto> getIngredientsFromIngredientNames(String ... ingredientNames) throws ApiException {
        final Set<String> ingredientNameSet = Set.copyOf(List.of(ingredientNames));
        return getAllIngredients().stream()
                .filter(i -> ingredientNameSet.contains(i.getName()))
                .toList();
    }
}
