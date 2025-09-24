package se233.chapter5part2;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.Direction;

import static org.junit.jupiter.api.Assertions.*;

public class SnakeTest {
    private Snake snake;

    public static void initJfxRuntime() {
        javafx.application.Platform.startup(() -> {});
    }

    @BeforeEach
    public void setup() {
        snake = new Snake(new Point2D(0, 0));
    }

    @Test
    public void checkDead_ifHitGameBorder_snakeWillDie() {
        snake = new Snake(new Point2D(30, 30)); // Position at border
        snake.setDirection(Direction.RIGHT);
        snake.move(); // Move outside border
        assertTrue(snake.checkDead());
    }

    @Test
    public void checkDead_ifHitItself_snakeWillDie() {
        snake = new Snake(new Point2D(0, 0));
        snake.setDirection(Direction.DOWN);
        snake.move(); // (0,1)
        snake.grow();

        snake.setDirection(Direction.LEFT);
        snake.move(); // (-1,1)
        snake.grow();

        snake.setDirection(Direction.UP);
        snake.move(); // (-1,0)
        snake.grow();

        snake.setDirection(Direction.RIGHT);
        snake.move(); // (0,0) - collides with original position
        snake.grow();

        assertTrue(snake.checkDead());
    }
}