package fp.typeclasses

class CombinableSuite extends munit.FunSuite:

  import Combinable.given

  test("combineAll Int addition") {
    assertEquals(Combinable.combineAll(List(1, 2, 3, 4)), 10)
  }

  test("combineAll Int empty list") {
    assertEquals(Combinable.combineAll(List.empty[Int]), 0)
  }

  test("combineAll String concatenation") {
    assertEquals(Combinable.combineAll(List("a", "b", "c")), "abc")
  }

  test("combineAll String empty list") {
    assertEquals(Combinable.combineAll(List.empty[String]), "")
  }

  test("combineAll List concatenation") {
    assertEquals(
      Combinable.combineAll(List(List(1, 2), List(3), List(4, 5))),
      List(1, 2, 3, 4, 5)
    )
  }

  test("combineAll List empty") {
    assertEquals(Combinable.combineAll(List.empty[List[Int]]), List.empty[Int])
  }

  test("|+| operator for Int") {
    assertEquals(3 |+| 4, 7)
  }

  test("|+| operator for String") {
    assertEquals("hello" |+| " world", "hello world")
  }

  test("|+| operator for List") {
    assertEquals(List(1, 2) |+| List(3, 4), List(1, 2, 3, 4))
  }
