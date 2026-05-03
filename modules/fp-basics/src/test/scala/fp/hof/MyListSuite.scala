package fp.hof

class MyListSuite extends munit.FunSuite:

  import MyList.*

  test("myMap doubles each element") {
    val list = MyList(1, 2, 3)
    val result = toList(myMap(list)(_ * 2))
    assertEquals(result, List(2, 4, 6))
  }

  test("myMap on empty list") {
    val result = toList(myMap(MyList[Int]())(_ * 2))
    assertEquals(result, List.empty[Int])
  }

  test("myMap converts types") {
    val list = MyList(1, 2, 3)
    val result = toList(myMap(list)(_.toString))
    assertEquals(result, List("1", "2", "3"))
  }

  test("myFilter keeps even numbers") {
    val list = MyList(1, 2, 3, 4, 5, 6)
    val result = toList(myFilter(list)(_ % 2 == 0))
    assertEquals(result, List(2, 4, 6))
  }

  test("myFilter on empty list") {
    val result = toList(myFilter(MyList[Int]())(_ > 0))
    assertEquals(result, List.empty[Int])
  }

  test("myFilter keeps nothing when predicate is always false") {
    val list = MyList(1, 2, 3)
    val result = toList(myFilter(list)(_ > 10))
    assertEquals(result, List.empty[Int])
  }

  test("myFoldLeft sums elements") {
    val list = MyList(1, 2, 3, 4)
    val result = myFoldLeft(list)(0)(_ + _)
    assertEquals(result, 10)
  }

  test("myFoldLeft on empty list returns zero") {
    val result = myFoldLeft(MyList[Int]())(42)(_ + _)
    assertEquals(result, 42)
  }

  test("myFoldLeft concatenates strings left-to-right") {
    val list = MyList("a", "b", "c")
    val result = myFoldLeft(list)("")(_ + _)
    assertEquals(result, "abc")
  }

  test("myFoldRight concatenates strings right-to-left") {
    val list = MyList("a", "b", "c")
    val result = myFoldRight(list)("")(_ + _)
    assertEquals(result, "abc")
  }

  test("myFoldRight on empty list returns zero") {
    val result = myFoldRight(MyList[Int]())(0)(_ + _)
    assertEquals(result, 0)
  }

  test("myFlatMap expands each element") {
    val list = MyList(1, 2, 3)
    val result = toList(myFlatMap(list)(x => MyList(x, x * 10)))
    assertEquals(result, List(1, 10, 2, 20, 3, 30))
  }

  test("myFlatMap on empty list") {
    val result = toList(myFlatMap(MyList[Int]())(x => MyList(x)))
    assertEquals(result, List.empty[Int])
  }

  test("append two lists") {
    val l1 = MyList(1, 2, 3)
    val l2 = MyList(4, 5, 6)
    val result = toList(append(l1, l2))
    assertEquals(result, List(1, 2, 3, 4, 5, 6))
  }

  test("append empty to non-empty") {
    val l1 = MyList[Int]()
    val l2 = MyList(1, 2)
    val result = toList(append(l1, l2))
    assertEquals(result, List(1, 2))
  }
