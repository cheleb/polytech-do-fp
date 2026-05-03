package fp.adts

class ShapeSuite extends munit.FunSuite:

  import Shape.*

  // --- Area tests ---

  test("area of a circle with radius 1") {
    assertEqualsDouble(area(Circle(1.0)), Math.PI, 0.0001)
  }

  test("area of a circle with radius 5") {
    assertEqualsDouble(area(Circle(5.0)), Math.PI * 25.0, 0.0001)
  }

  test("area of a rectangle 3x4") {
    assertEqualsDouble(area(Rectangle(3.0, 4.0)), 12.0, 0.0001)
  }

  test("area of a square 7x7") {
    assertEqualsDouble(area(Rectangle(7.0, 7.0)), 49.0, 0.0001)
  }

  test("area of a triangle 3-4-5 (right triangle)") {
    assertEqualsDouble(area(Triangle(3.0, 4.0, 5.0)), 6.0, 0.0001)
  }

  test("area of an equilateral triangle side 2") {
    val expected = Math.sqrt(3.0) // sqrt(3) for equilateral with side 2
    assertEqualsDouble(area(Triangle(2.0, 2.0, 2.0)), expected, 0.0001)
  }

  // --- Perimeter tests ---

  test("perimeter of a circle with radius 1") {
    assertEqualsDouble(perimeter(Circle(1.0)), 2 * Math.PI, 0.0001)
  }

  test("perimeter of a circle with radius 3") {
    assertEqualsDouble(perimeter(Circle(3.0)), 6 * Math.PI, 0.0001)
  }

  test("perimeter of a rectangle 3x4") {
    assertEqualsDouble(perimeter(Rectangle(3.0, 4.0)), 14.0, 0.0001)
  }

  test("perimeter of a triangle 3-4-5") {
    assertEqualsDouble(perimeter(Triangle(3.0, 4.0, 5.0)), 12.0, 0.0001)
  }
