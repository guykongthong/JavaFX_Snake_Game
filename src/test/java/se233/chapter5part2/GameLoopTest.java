package se233.chapter5part2;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se233.chapter5part2.controller.GameLoop;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.Food;
import se233.chapter5part2.model.Direction;
import se233.chapter5part2.model.SpecialFood;
import se233.chapter5part2.view.GameStage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class GameLoopTest {
    private GameStage gameStage;
    private Snake snake;
    private Food food;
    private SpecialFood specialfood;
    private GameLoop gameLoop;

    public static void initJfxRuntime() {
        javafx.application.Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() {
        gameStage = new GameStage();
        snake = new Snake(new Point2D(0, 0));
        food = new Food(new Point2D(0, 1));
        gameLoop = new GameLoop(gameStage, snake, food);
    }

    private void clockTickHelper() throws Exception {
        ReflectionHelper.invokeMethod(gameLoop, "keyProcess", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "checkCollision", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
    }

    @Test
    public void keyProcess_pressRight_snakeTurnRight() throws Exception {
        ReflectionHelper.setField(gameStage, "key", KeyCode.RIGHT);
        ReflectionHelper.setField(snake, "direction", Direction.DOWN);
        clockTickHelper();
        Direction currentDirection = (Direction) ReflectionHelper.getField(snake, "direction");
        assertEquals(Direction.RIGHT, currentDirection);
    }

    @Test
    public void collided_snakeEatFood_shouldGrow() throws Exception {
        // Set snake and food to same position for collision
        ReflectionHelper.setField(snake, "head", new Point2D(0, 1));
        ReflectionHelper.setField(food, "position", new Point2D(0, 1));

        // Ensure snake body is properly initialized
        List<Point2D> body = new ArrayList<>();
        body.add(new Point2D(0, 1));
        ReflectionHelper.setField(snake, "body", body);

        // Initialize prev_tail to avoid null pointer exception when growing
        ReflectionHelper.setField(snake, "prev_tail", new Point2D(0, 0));

        clockTickHelper();
        assertTrue(snake.getLength() > 1, "Snake should grow after eating food");
        assertNotEquals(food.getPosition(), new Point2D(0, 1), "Food should respawn after being eaten");
    }

    @Test
    public void collided_snakeHitBorder_shouldDie() throws Exception {
        ReflectionHelper.setField(gameStage, "key", KeyCode.LEFT);
        clockTickHelper();
        Boolean running = (Boolean) ReflectionHelper.getField(gameLoop, "running");
        assertFalse(running);
    }

    @Test
    public void redraw_calledThreeTimes_snakeAndFoodShouldRenderThreeTimes() throws Exception {
        GameStage mockGameStage = Mockito.mock(GameStage.class);
        Snake mockSnake = Mockito.mock(Snake.class);
        Food mockFood = Mockito.mock(Food.class);
        SpecialFood mockSpecialFood = Mockito.mock(SpecialFood.class);
        GameLoop gameLoop = new GameLoop(mockGameStage, mockSnake, mockFood);

        // Set specialFood to non-null value for testing
        ReflectionHelper.setField(gameLoop, "specialFood", mockSpecialFood);

        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);
        ReflectionHelper.invokeMethod(gameLoop, "redraw", new Class<?>[0]);

        verify(mockGameStage, times(3)).render(mockSnake, mockFood, mockSpecialFood);
    }
}