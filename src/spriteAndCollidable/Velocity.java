//Lihi Lerner 207808155
package spriteAndCollidable;

import Geometry.Point;

/**
 * Velocity specifies the change in position on
 * the `x` and the `y` axes.
 */
public class Velocity {
    //the change on the position of x-axis
    private double dx;
    //the change on the position of y-axis
    private double dy;

    /**
     * @param dx represent the change on the position of x-axis
     * @param dy represent the change on the position of y-axis
     * @Method constructor-give the function all the parameters, and it
     * creates a ball with these parameters.
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @param angle the angle that the ball crate with x-axis
     * @param speed the speed of the ball
     * @return the new velocity
     * @Method calculate the dx of the velocity by multiply the speed by the
     * sin of the angle.Calculate the yx of the velocity by multiply the speed
     * by the cos of the angle.
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.sin(Math.toRadians(angle));
        double dy = (-speed) * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }

    /**
     * @param p a point
     * @return the new velocity
     * @Method Take a point with position (x,y) and return a new point
     * with position (x+dx, y+dy)
     */
    public Point applyToPoint(Point p) {
        double x = p.getX() + this.dx;
        double y = p.getY() + this.dy;
        return new Point(x, y);
    }
    /**
     * @return the change on the position of x-axis
     * @Method return the dx value of velocity
     */
    public double getDx() {
        return this.dx;
    }
    /**
     * @return the change on the position of y-axis
     * @Method return the dy value of velocity
     */
    public double getDy() {
        return this.dy;
    }
    /**
     * @param x the new change on the position of x-axis
     * @Method set new dx value of velocity
     */
    public void setDx(double x) {
        this.dx = x;
    }

    /**
     * @param y the new change on the position of x-axis
     * @Method set new dy value of velocity
     */
    public void setDy(double y) {
        this.dy = y;
    }
}
