/** A rectangle with a width and a height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param width the width
   * @param height the height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of this rectangle.
   *
   * @param factor the factor to multiply the width and height by
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle's area is greater than the other's
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
