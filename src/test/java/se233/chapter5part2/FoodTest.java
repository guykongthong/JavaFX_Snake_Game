package se233.chapter5part2;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part2.model.Food;

import static org.junit.jupiter.api.Assertions.*;

public class FoodTest {
    private Food food;

    @BeforeAll
    public static void initJfxRuntime() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    public void setup() {
        food = new Food(new Point2D(0, 0));
    }

    @Test
    public void respawn_shouldBeOnNewPosition() {
        Point2D originalPosition = food.getPosition();
        food.respawn();
        assertNotEquals(originalPosition, food.getPosition());
    }
}