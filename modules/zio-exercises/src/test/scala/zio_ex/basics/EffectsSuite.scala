package zio_ex.basics

import zio.*
import zio.test.*
import zio.test.Assertion.*

object EffectsSuite extends ZIOSpecDefault:

  def spec = suite("Exercise 7: ZIO Basics")(
    suite("fromUnsafe")(
      test("wraps a successful computation") {
        for result <- Effects.fromUnsafe(42)
        yield assertTrue(result == 42)
      },
      test("captures thrown exceptions") {
        for result <- Effects.fromUnsafe(throw RuntimeException("boom")).exit
        yield assertTrue(result.isFailure)
      }
    ),
    suite("fromNullable")(
      test("succeeds with non-null value") {
        for result <- Effects.fromNullable("hello", "id1")
        yield assertTrue(result == "hello")
      },
      test("fails with NotFound for null") {
        for result <- Effects.fromNullable(null, "id1").exit
        yield assertTrue(result == Exit.fail(AppError.NotFound("id1")))
      }
    ),
    suite("parseIntZIO")(
      test("parses valid integer") {
        for result <- Effects.parseIntZIO("42")
        yield assertTrue(result == 42)
      },
      test("fails with ValidationError for invalid input") {
        for result <- Effects.parseIntZIO("abc").exit
        yield assert(result)(fails(isSubtype[AppError.ValidationError](anything)))
      }
    ),
    suite("safeDivide")(
      test("divides normally") {
        for result <- Effects.safeDivide(10, 2)
        yield assertTrue(result == 5)
      },
      test("fails on division by zero") {
        for result <- Effects.safeDivide(10, 0).exit
        yield assert(result)(fails(isSubtype[AppError.ValidationError](anything)))
      }
    ),
    suite("lookupUser")(
      test("finds existing user") {
        val users = Map("1" -> "Alice", "2" -> "Bob")
        for result <- Effects.lookupUser(users, "1")
        yield assertTrue(result == "Alice")
      },
      test("fails with NotFound for missing user") {
        val users = Map("1" -> "Alice")
        for result <- Effects.lookupUser(users, "99").exit
        yield assertTrue(result == Exit.fail(AppError.NotFound("99")))
      }
    ),
    suite("categorizeAge")(
      test("categorizes minor") {
        for result <- Effects.categorizeAge("10")
        yield assertTrue(result == "minor")
      },
      test("categorizes adult") {
        for result <- Effects.categorizeAge("30")
        yield assertTrue(result == "adult")
      },
      test("categorizes senior") {
        for result <- Effects.categorizeAge("70")
        yield assertTrue(result == "senior")
      },
      test("fails for invalid input") {
        for result <- Effects.categorizeAge("abc").exit
        yield assert(result)(fails(isSubtype[AppError.ValidationError](anything)))
      },
      test("fails for out of range") {
        for result <- Effects.categorizeAge("200").exit
        yield assert(result)(fails(isSubtype[AppError.ValidationError](anything)))
      }
    ),
    suite("withDefault")(
      test("returns value on success") {
        for result <- Effects.withDefault(ZIO.succeed(42), 0)
        yield assertTrue(result == 42)
      },
      test("returns default on NotFound") {
        for result <- Effects.withDefault(ZIO.fail(AppError.NotFound("x")), 0)
        yield assertTrue(result == 0)
      },
      test("propagates other errors") {
        val effect = ZIO.fail(AppError.ValidationError("bad"))
        for result <- Effects.withDefault(effect, 0).exit
        yield assert(result)(fails(isSubtype[AppError.ValidationError](anything)))
      }
    ),
    suite("retryN")(
      test("succeeds on first try") {
        for result <- Effects.retryN(ZIO.succeed(1), 3)
        yield assertTrue(result == 1)
      },
      test("retries and eventually succeeds") {
        for
          ref    <- Ref.make(0)
          effect  = ref.updateAndGet(_ + 1).flatMap(n =>
                      if n >= 3 then ZIO.succeed(n) else ZIO.fail("not yet")
                    )
          result <- Effects.retryN(effect, 5)
        yield assertTrue(result == 3)
      },
      test("fails after exhausting retries") {
        for result <- Effects.retryN(ZIO.fail("always fails"), 3).exit
        yield assertTrue(result == Exit.fail("always fails"))
      }
    ),
    suite("firstSuccess")(
      test("returns first if it succeeds") {
        for result <- Effects.firstSuccess(ZIO.succeed(1), ZIO.succeed(2))
        yield assertTrue(result == 1)
      },
      test("returns second if first fails") {
        for result <- Effects.firstSuccess(ZIO.fail("e1"), ZIO.succeed(2))
        yield assertTrue(result == 2)
      },
      test("fails if both fail") {
        for result <- Effects.firstSuccess(ZIO.fail("e1"), ZIO.fail("e2")).exit
        yield assertTrue(result == Exit.fail("e2"))
      }
    ),
    suite("adaptError")(
      test("passes through success") {
        for result <- Effects.adaptError(ZIO.succeed(42))
        yield assertTrue(result == 42)
      },
      test("wraps Throwable in Unexpected") {
        val ex = RuntimeException("boom")
        for result <- Effects.adaptError(ZIO.fail(ex)).exit
        yield assertTrue(result == Exit.fail(AppError.Unexpected(ex)))
      }
    )
  )
