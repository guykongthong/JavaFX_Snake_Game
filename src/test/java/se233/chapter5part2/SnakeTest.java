package se233.chapter5part2;

import javafx.application.Platform;
import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.Direction;

import java.lang.reflect.Field;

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
    @Test
    public void setDirection_fromRightToLeft_shouldPreventReversal() {
        Snake snake = new Snake(new Point2D(0, 0));
        snake.setDirection(Direction.RIGHT);

        snake.setDirection(Direction.LEFT); //reversal

        assertEquals(Direction.RIGHT, snake.getDirection(), "Should prevent 180-degree reversal");
    }

    @Test
    public void setDirection_fromDownToUp_shouldPreventReversal() {
        Snake snake = new Snake(new Point2D(0, 0));
        assertEquals(Direction.DOWN, snake.getDirection(), "Should start with DOWN direction");
        snake.setDirection(Direction.UP);
        assertEquals(Direction.DOWN, snake.getDirection(), "Should prevent 180-degree reversal from DOWN to UP");
    }

    @Test
    public void setDirection_perpendicularTurn_shouldAllow() {
        Snake snake = new Snake(new Point2D(0, 0));
        snake.setDirection(Direction.RIGHT);

        snake.setDirection(Direction.UP); // 90-degree turn

        assertEquals(Direction.UP, snake.getDirection(), "Should allow perpendicular turns");
    }
}