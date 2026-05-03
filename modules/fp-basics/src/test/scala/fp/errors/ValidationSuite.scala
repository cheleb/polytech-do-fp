package fp.errors

class ValidationSuite extends munit.FunSuite:

  import Validation.*

  // --- Option tests ---

  test("parseInt valid") {
    assertEquals(parseInt("42"), Some(42))
  }

  test("parseInt invalid") {
    assertEquals(parseInt("abc"), None)
  }

  test("parseInt empty string") {
    assertEquals(parseInt(""), None)
  }

  test("parseDouble valid") {
    assertEquals(parseDouble("3.14"), Some(3.14))
  }

  test("parseDouble invalid") {
    assertEquals(parseDouble("xyz"), None)
  }

  test("safeDivide normal") {
    assertEquals(safeDivide(10.0, 2.0), Some(5.0))
  }

  test("safeDivide by zero") {
    assertEquals(safeDivide(10.0, 0.0), None)
  }

  test("lookup existing key") {
    val m = Map("a" -> 1, "b" -> 2)
    assertEquals(lookup(m, "a"), Some(1))
  }

  test("lookup missing key") {
    val m = Map("a" -> 1)
    assertEquals(lookup(m, "z"), None)
  }

  test("parseConfig valid") {
    val config = Map("host" -> "localhost", "port" -> "8080")
    assertEquals(parseConfig(config), Some(("localhost", 8080)))
  }

  test("parseConfig missing host") {
    val config = Map("port" -> "8080")
    assertEquals(parseConfig(config), None)
  }

  test("parseConfig invalid port") {
    val config = Map("host" -> "localhost", "port" -> "abc")
    assertEquals(parseConfig(config), None)
  }

  // --- Either tests ---

  test("validateName valid") {
    assertEquals(validateName("Alice"), Right("Alice"))
  }

  test("validateName empty") {
    assert(validateName("").isLeft)
  }

  test("validateAge valid") {
    assertEquals(validateAge("25"), Right(25))
  }

  test("validateAge not a number") {
    assert(validateAge("old").isLeft)
  }

  test("validateAge too high") {
    assert(validateAge("200").isLeft)
  }

  test("validateAge negative") {
    assert(validateAge("-1").isLeft)
  }

  test("validateEmail valid") {
    assertEquals(validateEmail("alice@example.com"), Right("alice@example.com"))
  }

  test("validateEmail missing @") {
    assert(validateEmail("alice.example.com").isLeft)
  }

  // --- Accumulating validation ---

  test("validateUser all valid") {
    assertEquals(
      validateUser("Alice", "30", "alice@example.com"),
      Right(User("Alice", 30, "alice@example.com"))
    )
  }

  test("validateUser all invalid accumulates all errors") {
    val result = validateUser("", "abc", "nope")
    assert(result.isLeft)
    result match
      case Left(errors) => assertEquals(errors.size, 3)
      case _            => fail("expected Left")
  }

  test("validateUser partial errors") {
    val result = validateUser("Alice", "abc", "nope")
    assert(result.isLeft)
    result match
      case Left(errors) => assertEquals(errors.size, 2)
      case _            => fail("expected Left")
  }
