package se233.chapter5part2.model;

import javafx.geometry.Point2D;
import se233.chapter5part2.view.GameStage;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private Direction direction;
    private Point2D head;
    private Point2D prev_tail;
    private List<Point2D> body;
    private int score;

    public Snake(Point2D position) {
        direction = Direction.DOWN;
        body = new ArrayList<>();
        this.head = position;
        this.body.add(this.head);
    }

    public void move() {
        head = head.add(direction.current);
        prev_tail = body.remove(body.size() - 1);
        body.add(0, head);
    }

    public boolean checkDead() {
        boolean isOutOfBound = head.getX() < 0 || head.getY() < 0 ||
                head.getX() >= GameStage.WIDTH || head.getY() >= GameStage.HEIGHT;
        boolean isHitBody = body.lastIndexOf(head) > 0;
        return isOutOfBound || isHitBody;
    }

    public void setDirection(Direction newDirection) {
        System.out.println("setDirection called: current=" + this.direction + ", new=" + newDirection);

        if (this.direction == null) {
            this.direction = newDirection;
            return;
        }

        // Prevent 180-degree reversals
        if ((this.direction == Direction.RIGHT && newDirection == Direction.LEFT) ||
            (this.direction == Direction.LEFT && newDirection == Direction.RIGHT) ||
            (this.direction == Direction.UP && newDirection == Direction.DOWN) ||
            (this.direction == Direction.DOWN && newDirection == Direction.UP)) {
            System.out.println("Prevented 180-degree reversal: " + this.direction + " -> " + newDirection);
            return;
        }

        this.direction = newDirection;
        System.out.println("Direction changed to: " + this.direction);
    }

    public Direction getDirection() {
        return this.direction;
    }

    public Point2D getHead() {
        return head;
    }

    public boolean collided(Food food) {
        if (head.equals(food.getPosition())) {
            grow();
            if (food instanceof SpecialFood) {
                score += 5; // Special food gives 5 points
            } else {
                score++; // Regular food gives 1 point
            }
            return true;
        }
        return false;
    }

    public int getLength() {
        return body.size();
    }

    public List<Point2D> getBody() {
        return body;
    }

    public Point2D getPrev_tail() {
        return prev_tail;
    }

    public void grow() {
        body.add(prev_tail);
    }

    public int getScore() {
        return score;
    }
}