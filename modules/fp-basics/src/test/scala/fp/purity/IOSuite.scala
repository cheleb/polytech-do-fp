package fp.purity

class IOSuite extends munit.FunSuite:

  import IO.*

  test("pure wraps a value") {
    assertEquals(run(IO.pure(42)), 42)
  }

  test("suspend delays computation") {
    var executed = false
    val io = IO.suspend { executed = true; 42 }
    // IO is just a description, should not execute yet
    assert(!executed)
    val result = run(io)
    assert(executed)
    assertEquals(result, 42)
  }

  test("map transforms the result") {
    val io = IO.pure(21).map(_ * 2)
    assertEquals(run(io), 42)
  }

  test("map composes") {
    val io = IO.pure(10).map(_ + 5).map(_ * 2)
    assertEquals(run(io), 30)
  }

  test("flatMap chains computations") {
    val io = IO.pure(10).flatMap(x => IO.pure(x + 32))
    assertEquals(run(io), 42)
  }

  test("flatMap sequences effects") {
    var log = List.empty[String]
    val io = for
      _ <- IO.suspend { log = log :+ "first" }
      _ <- IO.suspend { log = log :+ "second" }
      _ <- IO.suspend { log = log :+ "third" }
    yield ()

    assert(log.isEmpty, "Effects should not run before run()")
    run(io)
    assertEquals(log, List("first", "second", "third"))
  }

  test("for-comprehension composes values") {
    val io = for
      a <- IO.pure(10)
      b <- IO.pure(20)
      c <- IO.pure(a + b)
    yield c

    assertEquals(run(io), 30)
  }

  test("suspend captures exceptions lazily") {
    val io = IO.suspend(throw RuntimeException("boom"))
    // Should not throw here — just a description
    intercept[RuntimeException] {
      run(io)
    }
  }

  test("sequence converts List[IO[A]] to IO[List[A]]") {
    val ios = List(IO.pure(1), IO.pure(2), IO.pure(3))
    val result = run(IO.sequence(ios))
    assertEquals(result, List(1, 2, 3))
  }

  test("sequence preserves order of effects") {
    var log = List.empty[Int]
    val ios = List(
      IO.suspend { log = log :+ 1; 1 },
      IO.suspend { log = log :+ 2; 2 },
      IO.suspend { log = log :+ 3; 3 }
    )
    run(IO.sequence(ios))
    assertEquals(log, List(1, 2, 3))
  }

  test("traverse maps and sequences") {
    val result = run(IO.traverse(List(1, 2, 3))(x => IO.pure(x * 10)))
    assertEquals(result, List(10, 20, 30))
  }
