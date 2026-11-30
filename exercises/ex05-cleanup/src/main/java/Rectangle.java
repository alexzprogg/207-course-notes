/**
 * Class represents a rectangle with associated properties of the shape.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructor taking width and height of rectangle.
   *
   * @param w is initial width
   * @param h is initial height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates area of rectangle.
   *
   * @return width multiplied by height
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor scales width and height by that amount
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares area of this rectangle with another rectangle.
   *
   * @param other is another rectangle
   * @return true if this rectangle is larger than the other rectangle
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
