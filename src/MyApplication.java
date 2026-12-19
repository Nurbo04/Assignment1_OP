import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source.txt");

        Scanner sc = new Scanner(file);
        sc.useLocale(Locale.US);
        Shape shape = new Shape();

        while (sc.hasNext()) {
            String rawX = sc.next().replace(',', '.');
            if (!sc.hasNext()) {
                break;
            }
            String rawY = sc.next().replace(',', '.');

            double x = Double.parseDouble(rawX);
            double y = Double.parseDouble(rawY);

            Point point = new Point(x, y);
            shape.addPoint(point);
        }
        sc.close();

        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Longest side: " + shape.getLongestSide());
        System.out.println("Average side: " + shape.getAverageSide());
    }
}