//Lihi Lerner 207808155
package Geometry;

import spriteAndCollidable.Line;
import java.util.ArrayList;

/**
 * create new rectangle and find the intersection points with given line.
 */
public class Rectangle {
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int NUM_OF_EDGES = 4;

    //the upper left point of the rectangle
    private Point upperLeft;
    //the width of the rectangle
    private double width;
    //the height of the rectangle
    private double height;

    /**
     * @param upperLeft  the upper left point of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @Method Create a new rectangle with location and width/height.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * @param line  a given line
     * @Method Return a (possibly empty) List of intersection points
     * with the specified line.
     * @return Return a (possibly empty) List of intersection points.
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        double rightX = this.upperLeft.getX() + width;
        double leftX = this.upperLeft.getX();
        double upperY = this.upperLeft.getY();
        double lowerY = this.upperLeft.getY() + height;
        Point upperRight = new Point(rightX, upperY);
        Point lowerRight = new Point(rightX, lowerY);
        Point lowerLeft = new Point(leftX, lowerY);
        Line[] edges = new Line[NUM_OF_EDGES];
        ArrayList<Point> intersectionPoints = new ArrayList<Point>();
        edges[ZERO] = new Line(upperLeft, upperRight);
        edges[ONE] = new Line(upperRight, lowerRight);
        edges[TWO] = new Line(lowerRight, lowerLeft);
        edges[THREE] = new Line(lowerLeft, upperLeft);
        for (int i = ZERO; i < NUM_OF_EDGES; i++) {
            if (line.intersectionWith(edges[i]) != null) {
                intersectionPoints.add(line.intersectionWith(edges[i]));
            }
        }
        return intersectionPoints;
    }

    /**
     * @Method Return the width of the rectangle.
     * @return the width of the rectangle.
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * @Method Return the height of the rectangle.
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return this.height;
    }

    /**
     * @Method Returns the upper-left point of the rectangle.
     * @return the upper-left point of the rectangle.
     */

    public Point getUpperLeft() {
        return this.upperLeft;
    }
}

