package fp.hof

class FunctionsSuite extends munit.FunSuite:

  import Functions.*

  test("compose applies g then f") {
    val f: Int => String = _.toString
    val g: Int => Int = _ + 1
    val composed = compose(f, g)
    assertEquals(composed(5), "6")
  }

  test("compose with identity") {
    val f: Int => Int = _ * 2
    val id: Int => Int = identity
    val composed = compose(f, id)
    assertEquals(composed(3), 6)
  }

  test("andThen applies f then g") {
    val f: Int => Int = _ + 1
    val g: Int => String = _.toString
    val piped = andThen(f, g)
    assertEquals(piped(5), "6")
  }

  test("andThen chains multiple transformations") {
    val f: Int => Int = _ * 2
    val g: Int => Int = _ + 10
    val piped = andThen(f, g)
    assertEquals(piped(3), 16) // (3 * 2) + 10
  }

  test("curry transforms 2-arg function") {
    val add: (Int, Int) => Int = _ + _
    val curriedAdd = curry(add)
    assertEquals(curriedAdd(3)(4), 7)
  }

  test("curry allows partial application") {
    val multiply: (Int, Int) => Int = _ * _
    val double = curry(multiply)(2)
    assertEquals(double(5), 10)
  }

  test("uncurry transforms curried function") {
    val curriedAdd: Int => Int => Int = a => b => a + b
    val uncurriedAdd = uncurry(curriedAdd)
    assertEquals(uncurriedAdd(3, 4), 7)
  }

  test("curry and uncurry are inverses") {
    val f: (String, Int) => String = (s, n) => s * n
    val roundTrip = uncurry(curry(f))
    assertEquals(roundTrip("ab", 3), "ababab")
  }
