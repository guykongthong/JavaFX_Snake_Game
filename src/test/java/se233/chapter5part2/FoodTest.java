package se233.chapter5part2;

import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part2.model.Food;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.SpecialFood;

import static org.junit.jupiter.api.Assertions.*;

public class FoodTest {
    private Food food;

    public static void initJfxRuntime() {
        javafx.application.Platform.startup(() -> {});
    }

    @BeforeEach
    public void setup() {
        food = new Food(new Point2D(0, 0));
    }

    @Test
    public void respawn_shouldBeOnNewPosition() {
        Point2D originalPosition = food.getPosition();
        food.respawn();
        assertNotEquals(food.getPosition(), new Point2D(0, 0));
    }

    @Test
    public void collided_snakeEatFood_shouldIncreaseScoreByOne() {
        Snake snake = new Snake(new Point2D(0, 0));
        Food food = new Food(new Point2D(0, 0));
        int initialScore = snake.getScore();

        snake.collided(food);

        assertEquals(initialScore + 1, snake.getScore(), "Score should increase by 1");
    }

    @Test
    public void food_respawn_shouldMoveToNewPosition() {
        Food food = new Food(new Point2D(5, 5));
        Point2D initialPosition = food.getPosition();

        food.respawn();

        assertNotEquals(initialPosition, food.getPosition(), "Food should move to new position");
    }

    @Test
    public void specialFood_shouldBeVisuallyDistinct() {
        SpecialFood specialFood = new SpecialFood();
        assertNotNull(specialFood.getColor(), "Special food should have distinct color");
    }

    @Test
    public void collided_snakeEatSpecialFood_shouldIncreaseScoreByFive() {
        Snake snake = new Snake(new Point2D(0, 0));
        SpecialFood specialFood = new SpecialFood(new Point2D(0, 0));
        int initialScore = snake.getScore();

        snake.collided(specialFood);

        assertEquals(initialScore + 5, snake.getScore(), "Score should increase by 5 for special food");
    }

    @Test
    public void specialFood_shouldSpawnRandomly() {
        SpecialFood specialFood = new SpecialFood();
        assertNotNull(specialFood.getPosition(), "Special food should have valid position");
    }
}