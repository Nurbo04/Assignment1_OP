package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        if (point != null) {
            points.add(point);
        }
    }

    public double calculatePerimeter() {
        if (points.size() < 2) {
            return 0.0;
        }
        double perimeter = 0.0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    public double getLongestSide() {
        if (points.size() < 2) {
            return 0.0;
        }
        double longest = 0.0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double side = current.distance(next);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }

    public double getAverageSide() {
        if (points.size() < 2) {
            return 0.0;
        }
        return calculatePerimeter() / points.size();
    }
}