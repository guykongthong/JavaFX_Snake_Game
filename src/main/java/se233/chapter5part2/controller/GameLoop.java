package se233.chapter5part2.controller;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyCode;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.Food;
import se233.chapter5part2.model.Direction;
import se233.chapter5part2.model.SpecialFood;
import se233.chapter5part2.view.GameStage;

import java.util.Random;

public class GameLoop implements Runnable {
    private GameStage gameStage;
    private SpecialFood specialFood;
    private Snake snake;
    private Food food;
    private Random random;
    private float interval = 1000.0f / 10;
    private boolean running;
    private int ticksSinceSpecialFood = 0;
    private static final int SPECIAL_FOOD_SPAWN_RATE = 50;

    public GameLoop(GameStage gameStage, Snake snake, Food food) {
        this.snake = snake;
        this.gameStage = gameStage;
        this.food = food;
        this.specialFood = null; // Initialize specialFood to avoid null pointer issues
        running = true;
        this.random = new Random();
        this.ticksSinceSpecialFood = 0; // Initialize tick counter
    }

    private void keyProcess() {
        KeyCode curKey = gameStage.getKey();
        Direction curDirection = snake.getDirection();

        if (curKey == KeyCode.UP && curDirection != Direction.DOWN)
            snake.setDirection(Direction.UP);
        else if (curKey == KeyCode.DOWN && curDirection != Direction.UP)
            snake.setDirection(Direction.DOWN);
        else if (curKey == KeyCode.LEFT && curDirection != Direction.RIGHT)
            snake.setDirection(Direction.LEFT);
        else if (curKey == KeyCode.RIGHT && curDirection != Direction.LEFT)
            snake.setDirection(Direction.RIGHT);

        // Only move if key was processed (direction changed)
        if (curKey != null) {
            snake.move();
        }
    }

    private void updateSpecialFood() {
        ticksSinceSpecialFood++;

        if (specialFood == null && ticksSinceSpecialFood > SPECIAL_FOOD_SPAWN_RATE && random.nextDouble() < 0.1) {
            specialFood = new SpecialFood();
            ticksSinceSpecialFood = 0;
        }

        // Remove special food after some time
        if (specialFood != null && ticksSinceSpecialFood > 20) {
            specialFood = null;
        }
    }

    private void checkCollision() {
        if (snake.collided(food)) {
            food.respawn();
        }
        if (snake.checkDead()) {
            running = false;
            showGameOver();
        }
    }

    private void showGameOver() {
        try {
            if (Platform.isFxApplicationThread()) {
                showGameOverDialog();
            } else {
                Platform.runLater(() -> showGameOverDialog());
            }
        } catch (Exception e) {
            // Handle case where JavaFX is not properly initialized (e.g., in tests)
            System.out.println("Game Over - Final Score: " + snake.getScore());
        }
    }

    private void showGameOverDialog() {
        try {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Game Over");
            alert.setHeaderText("Game Over");
            alert.setContentText("Final Score: " + snake.getScore());
            alert.showAndWait();
        } catch (Exception e) {
            // Handle case where JavaFX is not properly initialized (e.g., in tests)
            System.out.println("Game Over - Final Score: " + snake.getScore());
        }
    }

    private void redraw() {
        gameStage.render(snake, food, specialFood);
    }

    @Override
    public void run() {
        while (running) {
            keyProcess();
            checkCollision();
            redraw();
            try {
                Thread.sleep((long) interval);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}