package fp.typeclasses

class PrintableSuite extends munit.FunSuite:

  import Printable.given

  test("format Int") {
    assertEquals(Printable.format(42), "42")
  }

  test("format String adds quotes") {
    assertEquals(Printable.format("hello"), "\"hello\"")
  }

  test("format Boolean true as yes") {
    assertEquals(Printable.format(true), "yes")
  }

  test("format Boolean false as no") {
    assertEquals(Printable.format(false), "no")
  }

  test("format Option Some") {
    assertEquals(Printable.format(Option(42)), "42")
  }

  test("format Option None") {
    assertEquals(Printable.format(Option.empty[Int]), "empty")
  }

  test("extension method printed on Int") {
    assertEquals(42.printed, "42")
  }

  test("extension method printed on String") {
    assertEquals("world".printed, "\"world\"")
  }

  test("extension method printed on Boolean") {
    assertEquals(true.printed, "yes")
  }

  test("extension method printed on Option") {
    assertEquals(Option("hi").printed, "\"hi\"")
  }
