package fp.adts

/** Exercise 1a: Algebraic Data Types — Shape modeling
  *
  * Model geometric shapes as an ADT using Scala 3 enums. Implement area and
  * perimeter calculations via pattern matching.
  *
  * Instructions:
  *   - Complete the `area` and `perimeter` methods below.
  *   - Use `Math.PI` for pi.
  *   - For Triangle, use Heron's formula for area.
  */
enum Shape:
  case Circle(radius: Double)
  case Rectangle(width: Double, height: Double)
  case Triangle(a: Double, b: Double, c: Double)

object Shape:

  /** Calculate the area of a shape */
  def area(shape: Shape): Double = ???

  /** Calculate the perimeter of a shape */
  def perimeter(shape: Shape): Double = ???
