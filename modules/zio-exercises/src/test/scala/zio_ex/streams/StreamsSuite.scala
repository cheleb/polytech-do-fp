package zio_ex.streams

import zio.*
import zio.stream.*
import zio.test.*
import zio.test.Assertion.*

object StreamsSuite extends ZIOSpecDefault:

  def spec = suite("Exercise 10: ZIO Streams")(
    test("fromList creates a stream from a list") {
      for result <- Streams.collectAll(Streams.fromList(List(1, 2, 3)))
      yield assertTrue(result == List(1, 2, 3))
    },
    test("naturals generates natural numbers") {
      for result <- Streams.collectAll(Streams.takeN(Streams.naturals, 5))
      yield assertTrue(result == List(1, 2, 3, 4, 5))
    },
    test("evens filters even numbers") {
      val stream = Streams.fromList(List(1, 2, 3, 4, 5, 6))
      for result <- Streams.collectAll(Streams.evens(stream))
      yield assertTrue(result == List(2, 4, 6))
    },
    test("squares maps to squares") {
      val stream = Streams.fromList(List(1, 2, 3, 4))
      for result <- Streams.collectAll(Streams.squares(stream))
      yield assertTrue(result == List(1, 4, 9, 16))
    },
    test("takeN takes first n elements") {
      val stream = Streams.fromList(List(10, 20, 30, 40, 50))
      for result <- Streams.collectAll(Streams.takeN(stream, 3))
      yield assertTrue(result == List(10, 20, 30))
    },
    test("sumStream sums all elements") {
      val stream = Streams.fromList(List(1, 2, 3, 4, 5))
      for result <- Streams.sumStream(stream)
      yield assertTrue(result == 15)
    },
    test("countElements counts stream size") {
      val stream = Streams.fromList(List(1, 2, 3, 4))
      for result <- Streams.countElements(stream)
      yield assertTrue(result == 4L)
    },
    test("repeatEach expands elements") {
      val stream = Streams.fromList(List(1, 2, 3))
      for result <- Streams.collectAll(Streams.repeatEach(stream))
      yield assertTrue(result == List(1, 2, 2, 3, 3, 3))
    },
    test("grouped chunks elements") {
      val stream = Streams.fromList(List(1, 2, 3, 4, 5))
      for result <- Streams.collectAll(Streams.grouped(stream, 2))
      yield assertTrue(result == List(List(1, 2), List(3, 4), List(5)))
    },
    test("uppercasePipeline transforms strings") {
      val stream = ZStream("hello", "world")
      for result <- stream.via(Streams.uppercasePipeline).runCollect
      yield assertTrue(result.toList == List("HELLO", "WORLD"))
    },
    test("wordCount counts total words") {
      val lines = ZStream("hello world", "foo bar baz", "one")
      for result <- Streams.wordCount(lines)
      yield assertTrue(result == 6)
    },
    test("slidingAverage computes windowed averages") {
      val stream = ZStream.fromIterable(List(1.0, 2.0, 3.0, 4.0, 5.0))
      for result <- Streams.collectAll(Streams.slidingAverage(stream, 3))
      yield assertTrue(result == List(2.0, 3.0, 4.0))
    },
    test("slidingAverage with window of 1") {
      val stream = ZStream.fromIterable(List(10.0, 20.0, 30.0))
      for result <- Streams.collectAll(Streams.slidingAverage(stream, 1))
      yield assertTrue(result == List(10.0, 20.0, 30.0))
    }
  )
