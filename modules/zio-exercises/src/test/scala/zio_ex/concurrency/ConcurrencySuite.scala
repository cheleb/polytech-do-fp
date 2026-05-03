package zio_ex.concurrency

import zio.*
import zio.test.*
import zio.test.Assertion.*

object ConcurrencySuite extends ZIOSpecDefault:

  def spec = suite("Exercise 9: ZIO Concurrency")(
    test("forkAndJoin returns the result of the forked task") {
      for result <- Concurrency.forkAndJoin(ZIO.succeed(42))
      yield assertTrue(result == 42)
    },
    test("parallel runs both tasks and returns tuple") {
      for result <- Concurrency.parallel(ZIO.succeed(1), ZIO.succeed("hello"))
      yield assertTrue(result == (1, "hello"))
    },
    test("parallel actually runs concurrently") {
      for
        ref    <- Ref.make(List.empty[String])
        result <- Concurrency.parallel(
                    ref.update(_ :+ "first") *> ZIO.succeed(1),
                    ref.update(_ :+ "second") *> ZIO.succeed(2)
                  )
        log    <- ref.get
      yield assertTrue(log.size == 2, result == (1, 2))
    },
    test("race returns the faster task") {
      for result <- Concurrency.race(
                      ZIO.sleep(1.second) *> ZIO.succeed("slow"),
                      ZIO.succeed("fast")
                    )
      yield assertTrue(result == "fast")
    },
    test("parallelBatch processes all items") {
      for result <- Concurrency.parallelBatch(List(1, 2, 3, 4, 5), 2)(x =>
                      ZIO.succeed(x * 10)
                    )
      yield assertTrue(result.sorted == List(10, 20, 30, 40, 50))
    },
    test("concurrentCounter produces correct count") {
      for result <- Concurrency.concurrentCounter(1000)
      yield assertTrue(result == 1000)
    },
    test("limitedAccess respects semaphore permits") {
      for maxObserved <- Concurrency.limitedAccess(20, 3)
      yield assertTrue(maxObserved <= 3)
    },
    test("withTimeout returns Some on fast task") {
      for result <- Concurrency.withTimeout(ZIO.succeed(42), 1.second)
      yield assertTrue(result == Some(42))
    },
    test("withTimeout returns None on slow task") {
      for result <- Concurrency.withTimeout(
                      ZIO.sleep(10.seconds) *> ZIO.succeed(42),
                      100.millis
                    )
      yield assertTrue(result == None)
    },
    test("collectSuccesses ignores failures") {
      val tasks: List[ZIO[Any, Throwable, Int]] = List(
        ZIO.succeed(1),
        ZIO.fail(RuntimeException("boom")),
        ZIO.succeed(3),
        ZIO.fail(RuntimeException("crash")),
        ZIO.succeed(5)
      )
      for result <- Concurrency.collectSuccesses(tasks)
      yield assertTrue(result.sorted == List(1, 3, 5))
    }
  )
