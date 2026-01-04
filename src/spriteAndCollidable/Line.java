//Lihi Lerner 207808155
package spriteAndCollidable;

import Geometry.Point;
import Geometry.Rectangle;

import java.util.ArrayList;

/**
 * definite new line with start and end point, checks if two lies are intersect
 * and check if line intersect with rectangle.
 */
public class Line {
    public static final double COMPARISION_THRESHOLD = 0.00001;
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;

    private static final int TWO = 2;
    //the start point of the line
    private Point start;
    //the end point of the line
    private Point end;

    /**
     * @param start the start point of the line
     * @param end   the end point of the line.
     * @Method definition of line with two points that given.
     * definite the first point to the start point of the line and the second
     * point to the end point of the line.
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * @param x1 the x value of the start point
     * @param x2 the x value of the end point
     * @param y1 the y value of the start point
     * @param y2 the x value of the end point
     * @Method definition of two new points, x1 and y1 are the
     * values of the start point of the line and x2 and y2 are the
     * values of the end point of the line. later definite the first
     * point to the start point of the line and the second point to
     * the end point of the line.
     */
    public Line(double x1, double y1, double x2, double y2) {
        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);
        this.start = p1;
        this.end = p2;
    }

    /**
     * @return the length of the line
     * @Method use the distance method from the point class and
     * calculate the distance between two given points.
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * @return the middle point.
     * @Method first, calculate the x value of the middle point-sum the
     * x values of the first and end point.Second,calculate in the same way the
     * y value of the middle point.
     */
    public Point middle() {
        double x1;
        double y1;
        x1 = ((this.start().getX() + this.end().getX()) / TWO);
        y1 = ((this.start().getY() + this.end().getY()) / TWO);
        return new Point(x1, y1);
    }

    /**
     * @return the start point
     * @Method return the start point of the object
     */
    public Point start() {
        double x = this.start.getX();
        double y = this.start.getY();
        return new Point(x, y);
    }

    /**
     * @return the end point
     * @Method return the end point of the object
     */
    public Point end() {
        double x = this.end.getX();
        double y = this.end.getY();
        return new Point(x, y);
    }

    /**
     * @param line2 other line
     * @return the function returns true if the ines intersects and false
     * if they are not.
     * @Method check some cases:
     * 1) if one of the lines or both of them parallel to one of the axes.
     * 2) if both of the lines have the same slope-the function checks if the
     * lines have the same equation or the lines are parallel.
     * 3) if the lines do not have the same slope-calculate the equation of
     * each line and checks if the intersection point is between both lines.
     */
    public boolean isIntersecting(Line line2) {
        //calculate the minimum and maximum values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
        //if one of the lines vertical to axis x
        if (this.start.getX() == this.end.getX()
                || line2.start.getX() == line2.end.getX()) {
            return verticalToAxisX(line2);
        } else if (this.start.getY() == this.end.getY()
                || line2.start.getY() == line2.end.getY()) {
            return verticalToAxisY(line2);
            //both of slopes of the lines are not zero
        } else {
            double slope1 = this.slope();
            double slope2 = line2.slope();
            double c1 = this.start.getY() - slope1 * this.start.getX();
            double c2 = line2.start.getY() - slope2 * line2.start.getX();
            //if the lines have the same equation
            if (slope1 == slope2 && c1 == c2) {
                if (this.equals(line2)) {
                    return true;
                    //if first line contained in the second line
                } else if (minX1 > minX2
                        && maxX1 < maxX2) {
                    return true;
                } else if (minX1 < minX2
                        && maxX1 > maxX2) {
                    return true;
                    //if the end point of one of the line is the
                    // start point of the other
                } else if (maxX1 == minX2) {
                    if (maxX1 == this.start.getX()) {
                        return true;
                    }
                } else if (maxX2 == minX1) {
                    if (maxX2 == line2.start.getX()) {
                        return true;
                    }
                } else if (minX1 == minX2
                        && maxX1 != maxX2) {
                    //if both lines have the same start point
                    return true;
                } else if (minX1 != minX2
                        && maxX1 == maxX2) {
                    //if both lines have the same end point
                    return true;
                }
                //if the lines are parallel
            } else if (slope1 == slope2 && c1 != c2) {
                return false;
            } else {
                //a case that the slopes are not equal
                double xPointOfIntersection = (c1 - c2) / (slope2 - slope1);
                double yPointOfIntersection = slope1 * xPointOfIntersection
                        + c1;
                Point pointOfIntersection = new Point(xPointOfIntersection,
                        yPointOfIntersection);
                return this.pointIsOnTheLine(slope1, c1, pointOfIntersection)
                        && isInRange(line2, pointOfIntersection);
            }
        }
        return false;
    }

    /**
     * @param line2 other line
     * @return if the two lines are intersecting it returns the point of
     * intersection and if they don't intersect it returns null.
     * @Method check some cases:
     * check some cases:
     * 1) if one of the lines or both of them parallel to one of the axes.
     * 2) if both of the lines have the same slope-the function checks if
     * the lines have the same equation or the lines are parallel.
     * 3) if the lines do not have the same slope-calculate the equation of
     * each line and checks if the intersection point is between both lines.
     */
    public Point intersectionWith(Line line2) {
        //calculate the minimum and maximum of x values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum of x values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
//if one of the lines vertical to axis x
        if (this.start.getX() == this.end.getX()
                || line2.start.getX() == line2.end.getX()) {
            return verticalToAxisXPoint(line2);
            //if one of the lines vertical to axis y
        } else if (this.start.getY() == this.end.getY()
                || line2.start.getY() == line2.end.getY()) {
            return verticalToAxisYPoint(line2);
            //both of slopes of the lines are not zero
        } else {
            double slope1 = this.slope();
            double slope2 = line2.slope();
            double c1 = this.start.getY() - slope1 * this.start.getX();
            double c2 = line2.start.getY() - slope2 * line2.start.getX();
            //if the lines have the same equation
            if (slope1 == slope2 && c1 == c2) {
                if (this.equals(line2)) {
                    return null;
                    //if first line contained in the second line
                } else if (minX1 > minX2
                        && maxX1 < maxX2) {
                    return null;
                } else if (minX1 < minX2
                        && maxX1 > maxX2) {
                    return null;
                    //if the end point of one of the line is the
                    // start point of the other
                } else if (maxX1 == minX2) {
                    if (maxX1 == this.start.getX()) {
                        return this.start;
                    } else {
                        return this.end;
                    }
                } else if (maxX2 == minX1) {
                    if (maxX2 == line2.start.getX()) {
                        return line2.start;
                    } else {
                        return line2.end;
                    }
                } else if (minX1 == minX2
                        && maxX1 != maxX2) {
                    //if both lines have the same start point
                    return null;
                } else if (minX1 != minX2
                        && maxX1 == maxX2) {
                    //if both lines have the same end point
                    return null;
                }
                return null;
            } else if (slope1 == slope2 && c1 != c2) {
                //if the lines are parallel
                return null;
            } else {
                //a case that the slopes are not equal
                double xPointOfIntersection = (c1 - c2) / (slope2 - slope1);
                double yPointOfIntersection = slope1 * xPointOfIntersection
                        + c1;
                Point pointOfIntersection = new Point(xPointOfIntersection,
                        yPointOfIntersection);
                if (this.pointIsOnTheLine(slope1, c1, pointOfIntersection)
                        && isInRange(line2, pointOfIntersection)) {
                    return pointOfIntersection;
                }
                return null;
            }
        }
    }

    /**
     * @param l2 line
     * @return if both conditions are true the lines are equals and the
     * function returns true, if not the function return false.
     * @Method checks two conditions:
     * first- if the start point of l1 is equal to the start point
     * of l2. second- if the end point of l1 is equal to the end point of l2.
     */
    public boolean equals(Line l2) {
        return this.start() == l2.start() && this.end() == l2.end();
    }

    /**
     * @param l2                  other line
     * @param pointOfIntersection the intersection point of the lines
     * @return true if the intersection is between the x values of both lines
     * and false if it is not.
     * @Method is in range
     * @Explanation- check if the x value of the intersection point is between
     * both line (the lines are finite).
     */
    public boolean isInRange(Line l2, Point pointOfIntersection) {
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        double minX2 = Math.min(l2.start.getX(), l2.end.getX());
        double maxX2 = Math.max(l2.start.getX(), l2.end.getX());
        return (pointOfIntersection.getX() + COMPARISION_THRESHOLD >= minX1
                && pointOfIntersection.getX() - COMPARISION_THRESHOLD <= maxX1)
                && (pointOfIntersection.getX() + COMPARISION_THRESHOLD >= minX2
                && pointOfIntersection.getX() - COMPARISION_THRESHOLD <= maxX2);
    }

    /**
     * @param slope the slope of the line
     * @param c     the point that the line intersect with the y-axis
     * @param p     the intersection point of the lines
     * @return true if the intersection is on the line and false if it is not.
     * @Method calculate the equation of the line and check if the point
     * is on the line
     */
    public boolean pointIsOnTheLine(double slope, double c, Point p) {
        double x = slope * p.getX() + c;
        if (Math.abs(x - p.getY()) <= COMPARISION_THRESHOLD) {
            return true;
        }
        return false;
    }

    /**
     * @return the slope
     * @Method calculate the slope of the line
     */
    public double slope() {
        double totalY = this.end.getY() - this.start.getY();
        double totalX = this.end.getX() - this.start.getX();
        return totalY / totalX;
    }

    /**
     * @param rect an object with rectangle shape
     * @return the closest intersection between the line and the rectangle to
     * the start of line
     * @Method create a list with the intersection points of the line and the
     * rectangle (other function do this), checks if it null - return null.
     * Else, check which of the intersection points has the minimum distance to
     * the start of line and return it.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        ArrayList<Point> intersectionPoints = (ArrayList<Point>)
                rect.intersectionPoints(this);
        if (intersectionPoints.size() == ZERO) {
            return null;
        } else {
            double minD = Math.abs(this.start.distance(intersectionPoints
                    .get(ZERO)));
            Point closestPoint = intersectionPoints.get(ZERO);
            for (int i = ZERO; i < intersectionPoints.size() - ONE; i++) {
                if (minD >= Math.abs(this.start.distance(intersectionPoints.
                        get(i + ONE)))) {
                    minD = Math.abs(this.start.distance(
                            intersectionPoints.get(i + ONE)));
                    closestPoint = intersectionPoints.get(i + ONE);
                }
            }
            return closestPoint;
        }
    }

    /**
     * @param line2 other line
     * @return if the two lines are intersecting it returns true and
     * if they don't intersect it returns false.
     * @Method check some cases:
     * check some cases:
     * 1) if the first line parallel to the axis x.
     * 2) if the second line parallel to the axis x.
     * 3) if both lines parallel to the axis x.
     */
    public boolean verticalToAxisX(Line line2) {
        //calculate the minimum and maximum of x values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum of x values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
        if (this.start.getX() == this.end.getX()
                || line2.start.getX() == line2.end.getX()) {
            //if just the first line vertical to axis x
            if (this.start.getX() == this.end.getX()
                    && line2.start.getX() != line2.end.getX()) {
                //check if the x value of the first line is between the two
                // points of the second line
                if (this.start.getX() >= line2.start.getX()
                        && this.start.getX() <= line2.end.getX()) {
                    double slope2 = line2.slope();
                    double c2 = line2.start.getY()
                            - slope2 * line2.start.getX();
                    double y = slope2 * this.start.getX() + c2;
                    Point p = new Point(this.start.getX(), y);
                    if (p.getY() == slope2 * p.getX() + c2
                            && p.getY() >= minY1 && p.getY() <= maxY1) {
                        return true;
                    }
                    //check if the first is a point
                    if (this.start.getY() == this.end.getY()) {
                        return this.pointIsOnTheLine(slope2, c2, this.start)
                                && isInRange(line2, this.start);
                    }
                }
                return false;
                //if just the second line vertical to axis x
            } else if (line2.start.getX() == line2.end.getX()
                    && this.start.getX() != this.end.getX()) {
                if (line2.start.getX() >= this.start.getX()
                        && line2.start.getX() <= this.end.getX()) {
                    double slope1 = this.slope();
                    double c1 = this.start.getY() - slope1 * this.start.getX();
                    double y = slope1 * line2.start.getX() + c1;
                    Point p = new Point(line2.start.getX(), y);
                    if (p.getY() == slope1 * p.getX() + c1
                            && p.getY() >= minY2 && p.getY() <= maxY2) {
                        return true;
                    }
                    //if second is a point
                    if (line2.start.getY() == line2.end.getY()) {
                        return line2.pointIsOnTheLine(slope1, c1, line2.start)
                                && isInRange(line2, line2.start);
                    }
                }
                return false;
                //if both lines vertical to axis x
            } else {
                if (maxX1 == minX2 && minY1 == maxY2) {
                    if (minY1 == this.start.getY()) {
                        return true;
                    }
                }
                if (minX2 == minX1 && minY2 == maxY1) {
                    if (minY2 == line2.start.getY()) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /**
     * @param line2 other line
     * @return if the two lines are intersecting it returns true and
     * if they don't intersect it returns false.
     * @Method check some cases:
     * check some cases:
     * 1) if the first line parallel to the axis y.
     * 2) if the second line parallel to the axis y.
     * 3) if both lines parallel to the axis y.
     */
    public boolean verticalToAxisY(Line line2) {
        //calculate the minimum and maximum of x values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum of x values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
        if (this.start.getY() == this.end.getY()
                || line2.start.getY() == line2.end.getY()) {
            //if one of the lines vertical to axis y
            //if just the first line vertical to axis y
            if (this.start.getY() == this.end.getY()
                    && line2.start.getY() != line2.end.getY()) {
                double maxY = Math.max(line2.start.getY(), line2.end.getY());
                double minY = Math.min(line2.start.getY(), line2.end.getY());
                if (this.start.getY() >= minY
                        && maxY <= this.start.getY()) {
                    double slope2 = line2.slope();
                    double c2 = line2.start.getY()
                            - slope2 * line2.start.getX();
                    //if first is a point
                    if (this.start.getX() == this.end.getX()) {
                        return this.pointIsOnTheLine(slope2, c2, this.start)
                                && isInRange(line2, this.start);
                    }
                    Point p = new Point((this.start.getY() - c2)
                            / slope2, this.start.getY());
                    if (p.getX() >= minX1 && p.getX() <= maxX1) {
                        return true;
                    }
                }
                return false;
                //if just the second line vertical to axis y
            } else if (this.start.getY() != this.end.getY()
                    && line2.start.getY() == line2.end.getY()) {
                double maxY = Math.max(this.start.getY(), this.end.getY());
                double minY = Math.min(this.start.getY(), this.end.getY());
                if (line2.start.getY() >= minY
                        && maxY <= line2.end.getX()) {
                    double slope1 = this.slope();
                    double c1 = this.start.getY() - slope1 * this.start.getX();
                    //if second is a point
                    if (line2.start.getX() == line2.end.getX()) {
                        return line2.pointIsOnTheLine(slope1, c1, line2.start)
                                && isInRange(line2, line2.start);
                    }
                    Point p = new Point((line2.start.getY() - c1)
                            / (-slope1), line2.start.getY());
                    if (p.getX() >= minX2 && p.getX() <= maxX2) {
                        return true;
                    }
                }
                return false;
            } else {
                //if both lines vertical to axis y
                if (maxX1 == minX2 && minY1 == minY2) {
                    if (maxX1 == this.start.getX()) {
                        return true;
                    }
                } else if (maxX2 == minX1 && minY1 == minY2) {
                    if (maxX2 == line2.start.getX()) {
                        return true;
                    }
                }
                //if both of the lines are points
                if (minY1 == maxY1 && minY2 == maxY2 && minX2 == maxX1
                        && maxX2 == minX1) {
                    return minY1 == maxY2;
                }
            }
        }
        return true;
    }

    /**
     * @param line2 other line
     * @return if the two lines are intersecting it returns the intersection
     * point and if they don't intersect it returns null.
     * @Method check some cases:
     * check some cases:
     * 1) if the first line parallel to the axis x.
     * 2) if the second line parallel to the axis x.
     * 3) if both lines parallel to the axis x.
     */
    public Point verticalToAxisXPoint(Line line2) {
        //calculate the minimum and maximum of x values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum of x values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
        //if just the first line vertical to axis x
        if (this.start.getX() == this.end.getX()
                && line2.start.getX() != line2.end.getX()) {
            //check if the x value of the first line is between the x
            // values of the second line
            if (this.start.getX() >= minX2
                    && this.start.getX() <= maxX2) {
                double slope2 = line2.slope();
                double c2 = line2.start.getY()
                        - slope2 * line2.start.getX();
                double y = slope2 * this.start.getX() + c2;
                Point p = new Point(this.start.getX(), y);
                if (p.getY() == slope2 * p.getX() + c2
                        && p.getY() >= minY1 && p.getY() <= maxY1) {
                    return p;
                }
                //if first is a point
                if (this.start.getY() == this.end.getY()) {
                    if (this.pointIsOnTheLine(slope2, c2, this.start)
                            && isInRange(line2, this.start)) {
                        return this.start;
                    }
                    return null;
                }
            }
            return null;
            //if just the second line vertical to axis x
        } else if (line2.start.getX() == line2.end.getX()
                && this.start.getX() != this.end.getX()) {
            if (line2.start.getX() >= minX1
                    && line2.start.getX() <= maxX1) {
                double slope1 = this.slope();
                double c1 = this.start.getY() - slope1 * this.start.getX();
                double y = slope1 * line2.start.getX() + c1;
                Point p = new Point(line2.start.getX(), y);
                if (p.getY() == slope1 * p.getX() + c1
                        && p.getY() >= minY2 && p.getY() <= maxY2) {
                    return p;
                }
                //if second is a point
                if (line2.start.getY() == line2.end.getY()) {
                    if (line2.pointIsOnTheLine(slope1, c1, line2.start)
                            && isInRange(line2, line2.start)) {
                        return line2.start;
                    }
                    return null;
                }
            }
            return null;
            //if both lines vertical to axis x
        } else {
            if (maxX1 == minX2 && minY1 == maxY2) {
                if (minY1 == this.start.getY()) {
                    return this.start;
                } else {
                    return this.end;
                }
            }
            if (minX2 == minX1 && minY2 == maxY1) {
                if (minY2 == line2.start.getY()) {
                    return line2.start;
                } else {
                    return line2.end;
                }
            }
            return null;
        }
    }
    /**
     * @param line2 other line
     * @return if the two lines are intersecting it returns the intersection
     * point and if they don't intersect it returns null.
     * @Method check some cases:
     * check some cases:
     * 1) if the first line parallel to the axis y.
     * 2) if the second line parallel to the axis y.
     * 3) if both lines parallel to the axis y.
     */
    public Point verticalToAxisYPoint(Line line2) {
        //calculate the minimum and maximum of x values of the first line
        double minX1 = Math.min(this.start.getX(), this.end.getX());
        double maxX1 = Math.max(this.start.getX(), this.end.getX());
        //calculate the minimum and maximum of x values of the second line
        double minX2 = Math.min(line2.start.getX(), line2.end.getX());
        double maxX2 = Math.max(line2.start.getX(), line2.end.getX());
        //calculate the minimum and maximum of y values of the first line
        double minY1 = Math.min(this.start.getY(), this.end.getY());
        double maxY1 = Math.max(this.start.getY(), this.end.getY());
        //calculate the minimum and maximum of Y values of the second line
        double minY2 = Math.min(line2.start.getY(), line2.end.getY());
        double maxY2 = Math.max(line2.start.getY(), line2.end.getY());
        //if just the first line vertical to axis y
        if (this.start.getY() == this.end.getY()
                && line2.start.getY() != line2.end.getY()) {
            double maxY = Math.max(line2.start.getY(), line2.end.getY());
            double minY = Math.min(line2.start.getY(), line2.end.getY());
            if (this.start.getY() >= minY
                    && maxY <= this.start.getY()) {
                double slope2 = line2.slope();
                double c2 = line2.start.getY()
                        - slope2 * line2.start.getX();
                //if first is a point
                if (this.start.getX() == this.end.getX()) {
                    if (this.pointIsOnTheLine(slope2, c2, this.start)
                            && isInRange(line2, this.start)) {
                        return this.start;
                    }
                    return null;
                }
                Point p = new Point((this.start.getY() - c2)
                        / slope2, this.start.getY());
                if (p.getX() >= minX1 && p.getX() <= maxX1) {
                    return p;
                }
            }
            return null;
            //if just the second line vertical to axis y
        } else if (this.start.getY() != this.end.getY()
                && line2.start.getY() == line2.end.getY()) {
            double maxY = Math.max(this.start.getY(), this.end.getY());
            double minY = Math.min(this.start.getY(), this.end.getY());
            if (line2.start.getY() >= minY
                    && line2.end.getY() <= maxY) {
                double slope1 = this.slope();
                double c1 = this.start.getY() - slope1 * this.start.getX();
                //if second is a point
                if (line2.start.getX() == line2.end.getX()) {
                    if (line2.pointIsOnTheLine(slope1, c1, line2.start)
                            && isInRange(line2, line2.start)) {
                        return line2.start;
                    }
                    return null;
                }
                Point p = new Point((line2.start.getY() - c1)
                        / (slope1), line2.start.getY());
                if (p.getX() >= minX2 && p.getX() <= maxX2) {
                    return p;
                }
            }
            return null;
        } else {
            //if both lines vertical to axis y
            if (maxX1 == minX2 && minY1 == minY2) {
                if (maxX1 == this.start.getX()) {
                    return this.start;
                } else {
                    return this.end;
                }
            } else if (maxX2 == minX1 && minY1 == minY2) {
                if (maxX2 == line2.start.getX()) {
                    return line2.start;
                } else {
                    return line2.end;
                }
            }
            //if both of the lines are points
            if (minY1 == maxY1 && minY2 == maxY2 && minX2 == maxX1
                    && maxX2 == minX1) {
                if (minY1 == maxY2) {
                    return this.start;
                }
                return null;
            }
        }
        return null;
    }
}


