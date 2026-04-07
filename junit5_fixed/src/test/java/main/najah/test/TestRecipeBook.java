package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RecipeBook Tests")
class TestRecipeBook {

    @Test
    @DisplayName("getRecipes should return an array of four slots")
    void getRecipesDefaultState() {
        RecipeBook book = new RecipeBook();
        Recipe[] recipes = assertTimeout(Duration.ofSeconds(1), book::getRecipes);
        assertAll(
                () -> assertEquals(4, recipes.length),
                () -> assertNull(recipes[0])
        );
    }

    @Test
    @DisplayName("addRecipe should add a new recipe successfully")
    void addRecipeValid() {
        RecipeBook book = new RecipeBook();
        Recipe recipe = new Recipe();
        recipe.setName("Coffee");

        boolean added = book.addRecipe(recipe);

        assertAll(
                () -> assertTrue(added),
                () -> assertEquals("Coffee", book.getRecipes()[0].getName())
        );
    }

    @Test
    @DisplayName("addRecipe should reject duplicate recipes")
    void addRecipeDuplicate() {
        RecipeBook book = new RecipeBook();
        Recipe recipe1 = new Recipe();
        recipe1.setName("Coffee");
        Recipe recipe2 = new Recipe();
        recipe2.setName("Coffee");

        book.addRecipe(recipe1);
        boolean addedAgain = book.addRecipe(recipe2);

        assertAll(
                () -> assertFalse(addedAgain),
                () -> assertEquals("Coffee", book.getRecipes()[0].getName())
        );
    }

    @ParameterizedTest(name = "delete recipe at index {0}")
    @ValueSource(ints = {0})
    @DisplayName("deleteRecipe should return deleted recipe name for valid position")
    void deleteRecipeValid(int index) {
        RecipeBook book = new RecipeBook();
        Recipe recipe = new Recipe();
        recipe.setName("Mocha");
        book.addRecipe(recipe);

        String deletedName = book.deleteRecipe(index);

        assertAll(
                () -> assertEquals("Mocha", deletedName),
                () -> assertEquals("", book.getRecipes()[0].getName())
        );
    }

    @Test
    @DisplayName("deleteRecipe should return null when slot is empty")
    void deleteRecipeInvalid() {
        RecipeBook book = new RecipeBook();
        String deletedName = book.deleteRecipe(0);
        assertNull(deletedName);
    }

    @Test
    @DisplayName("editRecipe should return old name and replace recipe at valid position")
    void editRecipeValid() {
        RecipeBook book = new RecipeBook();
        Recipe oldRecipe = new Recipe();
        oldRecipe.setName("Tea");
        book.addRecipe(oldRecipe);

        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");
        String oldName = book.editRecipe(0, newRecipe);

        assertAll(
                () -> assertEquals("Tea", oldName),
                () -> assertEquals("", book.getRecipes()[0].getName())
        );
    }

    @Test
    @DisplayName("editRecipe should return null when slot is empty")
    void editRecipeInvalid() {
        RecipeBook book = new RecipeBook();
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");

        String oldName = book.editRecipe(0, newRecipe);

        assertNull(oldName);
    }
}
