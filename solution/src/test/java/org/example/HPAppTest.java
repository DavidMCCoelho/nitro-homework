package org.example;

import io.swagger.client.ApiException;
import io.swagger.client.model.ElixirDto;
import io.swagger.client.model.IngredientDto;
import org.apache.commons.collections4.CollectionUtils;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.BlockJUnit4ClassRunner;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(BlockJUnit4ClassRunner.class)
public class HPAppTest {

    public static final String BREAKFASTS_ONLINE_SOURCE = "https://raw.githubusercontent.com/mattjanks16/shopping-cart-test-data/main/";
    public static final List<String> BREAKFASTS = List.of("cheerios.json", "cornflakes.json", "frosties.json", "shreddies.json", "weetabix.json");

    /*
    private static ObjectMapper objectMapper;
    private static Product cheerios, frosties, shreddies, weetabix;
    */

    private static HPApp underTest;

    @BeforeClass
    public static void BeforeAll() {
        underTest = new HPApp();
    }

    @Before
    public void beforeEach() {
    }

    @Test
    public void testDisplayHelp() throws IOException, ApiException {
        // Given
        try (ByteArrayOutputStream byteArrayOS = new ByteArrayOutputStream(); PrintStream ps = new PrintStream(byteArrayOS)) {

            // When
            underTest.displayHelp(ps);

            // Then
            String writtenString = byteArrayOS.toString();
            assertTrue(writtenString.startsWith("Available ingredients are: \""));
            assertTrue(writtenString.endsWith(String.format("\"%n")));
        }
    }

    @Test
    public void testGetAllIngredients() throws ApiException {
        // Given nothing

        // When
        List<IngredientDto> allIngredients =  underTest.getAllIngredients();

        // Then
        List<String> allIngredientsNames = allIngredients.stream().map(IngredientDto::getName).sorted().toList();
        assertEquals(187, allIngredients.size()); // 187 last time I checked :P
        assertEquals("A bit of the person one wants to turn into", allIngredientsNames.get(0));
        assertEquals("Wormwood", allIngredientsNames.get(allIngredientsNames.size() - 1));
    }

    @Test
    public void testListInvalidIngredientNames_whenEmptyList() throws ApiException {
        // Given nothing

        // When
        Collection<String> allIngredients =  underTest.listInvalidIngredientNames();

        // Then
        assertTrue(allIngredients.isEmpty());
    }
    @Test
    public void testListInvalidIngredientNames_whenAllBadList() throws ApiException {
        // Given
        String[] badIngredientNameList = {"A", "B", "C"};

        // When
        Collection<String> invalidIngredientNames =  underTest.listInvalidIngredientNames(badIngredientNameList);

        // Then
        assertTrue(CollectionUtils.isEqualCollection(invalidIngredientNames, Arrays.asList(badIngredientNameList)));
    }
    @Test
    public void testListInvalidIngredientNames_whenGoodList() throws ApiException {
        // Given
        String[] goodIngredientNameList = {"A bit of the person one wants to turn into", "Wormwood"};

        // When
        Collection<String> invalidIngredientNames =  underTest.listInvalidIngredientNames(goodIngredientNameList);

        // Then
        assertTrue(CollectionUtils.isEqualCollection(invalidIngredientNames, CollectionUtils.emptyCollection()));
    }
    @Test
    public void testListInvalidIngredientNames_whenMixedList() throws ApiException {
        // Given
        String[] mixedIngredientNameList = {"A bit of the person one wants to turn into", "Wormwood", "badIngredient"};

        // When
        Collection<String> invalidIngredientNames =  underTest.listInvalidIngredientNames(mixedIngredientNameList);

        // Then
        assertTrue(CollectionUtils.isEqualCollection(invalidIngredientNames, Collections.singletonList("badIngredient")));
    }

    @Test
    public void testGetAllElixirs() throws ApiException {
        // Given nothing

        // When
        List<ElixirDto> allElixirs =  underTest.getAllElixirs();

        // Then
        List<String> allElixirsNames = allElixirs.stream().map(ElixirDto::getName).sorted().toList();
        assertEquals(145, allElixirsNames.size()); // 145 last time I checked :P
        assertEquals("Ageing Potion", allElixirsNames.get(0));
        assertEquals("Wound-Cleaning Potion", allElixirsNames.get(allElixirsNames.size() - 1));
    }

    @Test
    public void testGetElixirsFromIngredientsSearch_whenEmptyIngredientList() throws ApiException {
        // Given nothing

        // When
        List<String> foundElixirs =  underTest.getElixirsFromIngredientsSearch();

        // Then
        assertTrue(foundElixirs.isEmpty());
    }

    @Test
    public void testGetElixirsFromIngredientsSearch_whenWrongIngredientList() throws ApiException {
        // Given
        String[] wrongIngredientList = {"A", "B", "C"};

        // When
        List<String> foundElixirs = underTest.getElixirsFromIngredientsSearch(wrongIngredientList);

        // Then
        assertTrue(foundElixirs.isEmpty());
    }

    @Test
    public void testGetElixirsFromIngredientsSearch_whenGoodIngredientList() throws ApiException {
        // Given
        final Random rnd = new Random();
        final List<ElixirDto> sampleElixirs = underTest.getAllElixirs().stream()
                .filter(e -> !e.getIngredients().isEmpty())
                .filter( e -> rnd.nextInt(10) == 0)
                .toList(); // get a 10% sample
        final List<String> sampleElixirsIngredientsNames = sampleElixirs.stream()
                .flatMap(elx -> elx.getIngredients().stream())
                .map(IngredientDto::getName)
                .distinct()
                .toList();

        // When
        List<String> foundElixirs = underTest.getElixirsFromIngredientsSearch(sampleElixirsIngredientsNames.toArray(String[]::new));

        // Then
        assertTrue(CollectionUtils.containsAll(foundElixirs, sampleElixirs.stream().map(ElixirDto::getName).toList()));
    }

    @Test
    public void testGetIngredientsFromIngredientNames() throws ApiException {
        // Given
        final Random rnd = new Random();
        final List<IngredientDto> sampleIngredients = underTest.getAllIngredients().stream()
                .filter( e -> rnd.nextInt(10) == 0)
                .toList(); // get a 10% sample
        final List<String> sampleIngredientsNames = sampleIngredients.stream()
                .map(IngredientDto::getName)
                .toList();

        // When
        List<IngredientDto> foundIngredients = underTest.getIngredientsFromIngredientNames(sampleIngredientsNames.toArray(String[]::new));

        // Then
        assertTrue(CollectionUtils.isEqualCollection(foundIngredients, sampleIngredients));
    }
}
