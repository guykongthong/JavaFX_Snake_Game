package se233.chapter5part2.model;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public class SpecialFood extends Food {
    private static final int SPECIAL_FOOD_POINTS = 5;
    private Color color;

    public SpecialFood() {
        super();
        this.color = Color.GREEN;
    }

    public SpecialFood(Point2D position) {
        super(position);
        this.color = Color.GREEN;
    }

    public Color getColor() {
        return this.color;
    }

    public int getPoints() {
        return SPECIAL_FOOD_POINTS;
    }
}