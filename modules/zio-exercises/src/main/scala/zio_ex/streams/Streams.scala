package zio_ex.streams

import zio.*
import zio.stream.*

/**
 * Exercise 10: ZIO Streams
 *
 * Learn reactive stream processing with ZStream, ZSink, and ZPipeline.
 *
 * Key concepts:
 *   - ZStream[R, E, A]: a stream of values produced over time
 *   - ZSink[R, E, I, L, Z]: consumes stream elements to produce a result
 *   - ZPipeline[R, E, I, O]: transforms stream elements
 *   - Backpressure: streams handle backpressure automatically
 *
 * Instructions:
 *   - Implement each function using ZIO Streams API.
 */
object Streams:

  /**
   * Create a stream from a list of integers.
   */
  def fromList(items: List[Int]): ZStream[Any, Nothing, Int] = ???

  /**
   * Create an infinite stream of natural numbers starting from 1.
   */
  def naturals: ZStream[Any, Nothing, Int] = ???

  /**
   * Filter a stream to keep only even numbers.
   */
  def evens(stream: ZStream[Any, Nothing, Int]): ZStream[Any, Nothing, Int] = ???

  /**
   * Map each element to its square.
   */
  def squares(stream: ZStream[Any, Nothing, Int]): ZStream[Any, Nothing, Int] = ???

  /**
   * Take the first `n` elements from a stream.
   */
  def takeN(stream: ZStream[Any, Nothing, Int], n: Int): ZStream[Any, Nothing, Int] = ???

  /**
   * Sum all elements in a stream using a ZSink.
   */
  def sumStream(stream: ZStream[Any, Nothing, Int]): ZIO[Any, Nothing, Int] = ???

  /**
   * Collect all elements from a stream into a List.
   */
  def collectAll[A](stream: ZStream[Any, Nothing, A]): ZIO[Any, Nothing, List[A]] = ???

  /**
   * Count the number of elements in a stream using a ZSink.
   */
  def countElements[A](stream: ZStream[Any, Nothing, A]): ZIO[Any, Nothing, Long] = ???

  /**
   * FlatMap: for each number n, emit n copies of itself.
   * Example: [1, 2, 3] => [1, 2, 2, 3, 3, 3]
   */
  def repeatEach(stream: ZStream[Any, Nothing, Int]): ZStream[Any, Nothing, Int] = ???

  /**
   * Group consecutive elements into chunks of size `n`.
   * Example: [1,2,3,4,5] with n=2 => [[1,2],[3,4],[5]]
   */
  def grouped(stream: ZStream[Any, Nothing, Int], n: Int): ZStream[Any, Nothing, List[Int]] = ???

  /**
   * Pipeline: create a ZPipeline that transforms strings to uppercase.
   */
  def uppercasePipeline: ZPipeline[Any, Nothing, String, String] = ???

  /**
   * Word count: given a stream of lines, count total words.
   * Words are separated by whitespace.
   */
  def wordCount(lines: ZStream[Any, Nothing, String]): ZIO[Any, Nothing, Int] = ???

  /**
   * Sliding window average: compute a running average over a window of size `windowSize`.
   * For each position, emit the average of the last `windowSize` elements.
   * Example: [1,2,3,4,5] with window=3 => [1.0, 1.5, 2.0, 3.0, 4.0]
   * (first elements use smaller windows until enough data is available)
   *
   * Simplified version: emit averages only once we have a full window.
   * Example: [1,2,3,4,5] with window=3 => [2.0, 3.0, 4.0]
   */
  def slidingAverage(
    stream: ZStream[Any, Nothing, Double],
    windowSize: Int
  ): ZStream[Any, Nothing, Double] = ???
