package org.example;

import io.swagger.client.ApiException;

import java.util.Arrays;
import java.util.Collection;

public class Main {

    public static void main(String[] args) throws ApiException {

        System.out.printf("Hello and welcome!%n");
        HPApp app = new HPApp();

        if (0 == args.length) {
            app.displayHelp(System.out);
            System.exit(-1);
        }

        System.out.printf("Retrieving Ingredients...%n");
        app.getAllIngredients();

        Collection<String> invalidIngredientNames = app.listInvalidIngredientNames(args);
        if (!invalidIngredientNames.isEmpty()) {
            System.out.printf("The following ingredients are invalid: %s%n", Arrays.toString(invalidIngredientNames.toArray()));
            System.exit(-2);
        }

        System.out.printf("Retrieving Elixirs...%n");
        app.getAllElixirs();

        String finalMsg = String.join("\n", app.getElixirsFromIngredientsSearch(args));
        System.out.printf(
                !finalMsg.isEmpty() ? "These are the Elixirs that can be created:%n%s%n" : "No Elixirs can be created!%n",
                finalMsg
        );

    }

}

