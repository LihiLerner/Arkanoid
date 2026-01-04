//Lihi Lerner 207808155
package Geometry;

/**
 * get point with two values: x value and y value.
 */
public class Point {
    public static final double COMPARISION_THRESHOLD = 0.00001;
    //the x value of the point
    private double x;
    //the y value of the point
    private double y;

    /**
     * @param x double number
     * @param y double number
     * @Method definition of point with two values that given.
     * definite the x variable to the x of the point and the same with y.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @param p1 point
     * @return distance
     * @Method calculate the distance between two points.
     * first, calculate the total of subtraction between the x values of the
     * two points and multiply the total with itself, do the same with the
     * values of the y values. In the end, sum the two numbers and do sqrt
     * action.
     */
    public double distance(Point p1) {
        Point p2 = new Point(this.getX(), this.getY());
        double x2 = p2.getX();
        double y2 = p2.getY();
        double x1 = p1.getX();
        double y1 = p1.getY();
        //calculate the distance by the formula of distance
        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    /**
     * @param p2 other point
     * @return boolean variable that tell if the points are equal
     * @Method checks two conditions:
     * first- if the x value of P1 is equal to the x value of P2.
     * second- if the y value of P1 is equal to the y value of P2.
     * if both conditions are true the points are equals and the
     * unction returns true, if not the function return false.
     */
    public boolean equals(Point p2) {
        double x1 = this.getX();
        double x2 = p2.getX();
        double y1 = this.getY();
        double y2 = p2.getY();
        double dx = Math.abs(x1 - x2);
        double dy = Math.abs(y1 - y2);
        if (dx <= COMPARISION_THRESHOLD && dy <= COMPARISION_THRESHOLD) {
            if (x1 == x2 && y1 == y2) {
                return true;
            }
        }
        return false;
    }

    /**
     * @return the x value of the point
     * @Method return the x value of the point
     */
    public double getX() {
        return this.x;
    }

    /**
     * @return the y value of the point
     * @Method return the y value of the point
     */
    public double getY() {
        return this.y;
    }

    /**
     * @param x the new number that we want the x value will be
     * @Method change the x value of the point for new number
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * @param y the new number that we want the x value will be
     * @Method change the y value of the point for new number
     */
    public void setY(double y) {
        this.y = y;
    }
}
