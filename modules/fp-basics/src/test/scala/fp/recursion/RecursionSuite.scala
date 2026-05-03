package fp.recursion

class RecursionSuite extends munit.FunSuite:

  import Recursion.*
  import Tree.*

  // --- Factorial ---

  test("factorial(0) = 1") {
    assertEquals(factorial(BigInt(0)), BigInt(1))
  }

  test("factorial(5) = 120") {
    assertEquals(factorial(BigInt(5)), BigInt(120))
  }

  test("factorial(10) = 3628800") {
    assertEquals(factorial(BigInt(10)), BigInt(3628800))
  }

  test("factorialTR(0) = 1") {
    assertEquals(factorialTR(BigInt(0)), BigInt(1))
  }

  test("factorialTR(5) = 120") {
    assertEquals(factorialTR(BigInt(5)), BigInt(120))
  }

  test("factorialTR handles large input without stack overflow") {
    // This would blow the stack with naive recursion
    val result = factorialTR(BigInt(10000))
    assert(result > BigInt(0))
  }

  // --- Fibonacci ---

  test("fibonacci(0) = 0") {
    assertEquals(fibonacci(0), BigInt(0))
  }

  test("fibonacci(1) = 1") {
    assertEquals(fibonacci(1), BigInt(1))
  }

  test("fibonacci(10) = 55") {
    assertEquals(fibonacci(10), BigInt(55))
  }

  test("fibonacciTR(0) = 0") {
    assertEquals(fibonacciTR(0), BigInt(0))
  }

  test("fibonacciTR(1) = 1") {
    assertEquals(fibonacciTR(1), BigInt(1))
  }

  test("fibonacciTR(10) = 55") {
    assertEquals(fibonacciTR(10), BigInt(55))
  }

  test("fibonacciTR handles large input without stack overflow") {
    val result = fibonacciTR(10000)
    assert(result > BigInt(0))
  }

  // --- Reverse ---

  test("reverse empty list") {
    assertEquals(reverse(List.empty[Int]), List.empty[Int])
  }

  test("reverse single element") {
    assertEquals(reverse(List(1)), List(1))
  }

  test("reverse multiple elements") {
    assertEquals(reverse(List(1, 2, 3, 4)), List(4, 3, 2, 1))
  }

  // --- Flatten ---

  test("flatten already flat") {
    assertEquals(flatten(List(1, 2, 3)), List(1, 2, 3))
  }

  test("flatten one level nesting") {
    assertEquals(flatten(List(1, List(2, 3), 4)), List(1, 2, 3, 4))
  }

  test("flatten deep nesting") {
    assertEquals(flatten(List(List(List(1)), 2, List(3, List(4, 5)))), List(1, 2, 3, 4, 5))
  }

  // --- Tree operations ---

  val sampleTree: Tree[Int] =
    Branch(
      Branch(Leaf(1), Leaf(2)),
      Branch(Leaf(3), Branch(Leaf(4), Leaf(5)))
    )

  test("depth of single leaf") {
    assertEquals(depth(Leaf(1)), 1)
  }

  test("depth of sample tree") {
    assertEquals(depth(sampleTree), 4)
  }

  test("size of single leaf") {
    assertEquals(size(Leaf(1)), 1)
  }

  test("size of sample tree") {
    // 5 leaves + 4 branches = 9
    assertEquals(size(sampleTree), 9)
  }

  test("mapTree doubles values") {
    val result = mapTree(Branch(Leaf(1), Leaf(2)))(_ * 2)
    assertEquals(result, Branch(Leaf(2), Leaf(4)))
  }

  test("mapTree converts types") {
    val result = mapTree(Leaf(42))(_.toString)
    assertEquals(result, Leaf("42"))
  }

  test("foldTree sum of leaves") {
    val sum = foldTree(sampleTree)(identity)(_ + _)
    assertEquals(sum, 15)
  }

  test("foldTree max of leaves") {
    val max = foldTree(sampleTree)(identity)(_ max _)
    assertEquals(max, 5)
  }
