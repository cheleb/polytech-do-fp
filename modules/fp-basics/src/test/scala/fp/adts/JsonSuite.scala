package fp.adts

class JsonSuite extends munit.FunSuite:

  import Json.*

  test("stringify JNull") {
    assertEquals(stringify(JNull), "null")
  }

  test("stringify JBool true") {
    assertEquals(stringify(JBool(true)), "true")
  }

  test("stringify JBool false") {
    assertEquals(stringify(JBool(false)), "false")
  }

  test("stringify JNum integer-like") {
    assertEquals(stringify(JNum(42.0)), "42.0")
  }

  test("stringify JNum with decimals") {
    assertEquals(stringify(JNum(3.14)), "3.14")
  }

  test("stringify JStr simple") {
    assertEquals(stringify(JStr("hello")), "\"hello\"")
  }

  test("stringify JStr empty") {
    assertEquals(stringify(JStr("")), "\"\"")
  }

  test("stringify empty JArr") {
    assertEquals(stringify(JArr(Nil)), "[]")
  }

  test("stringify JArr with elements") {
    val arr = JArr(List(JNum(1.0), JBool(true), JStr("x")))
    assertEquals(stringify(arr), "[1.0,true,\"x\"]")
  }

  test("stringify empty JObj") {
    assertEquals(stringify(JObj(Nil)), "{}")
  }

  test("stringify JObj with fields") {
    val obj = JObj(List("name" -> JStr("Alice"), "age" -> JNum(30.0)))
    assertEquals(stringify(obj), "{\"name\":\"Alice\",\"age\":30.0}")
  }

  test("stringify nested structure") {
    val json = JObj(List(
      "users" -> JArr(List(
        JObj(List("name" -> JStr("Bob"), "active" -> JBool(true))),
        JObj(List("name" -> JStr("Eve"), "active" -> JBool(false)))
      )),
      "count" -> JNum(2.0)
    ))
    val expected = "{\"users\":[{\"name\":\"Bob\",\"active\":true},{\"name\":\"Eve\",\"active\":false}],\"count\":2.0}"
    assertEquals(stringify(json), expected)
  }
