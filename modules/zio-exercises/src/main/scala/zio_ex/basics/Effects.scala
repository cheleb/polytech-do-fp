package zio_ex.basics

import zio.*

/**
 * Exercise 7: ZIO Basics — Effects & Error Handling
 *
 * Learn to create ZIO effects, handle errors with typed error channels,
 * and compose effects using for-comprehensions.
 *
 * Key concepts:
 *   - ZIO[R, E, A]: requires environment R, can fail with E, succeeds with A
 *   - ZIO.succeed, ZIO.fail, ZIO.attempt
 *   - map, flatMap, catchAll, foldZIO, mapError
 *
 * Instructions:
 *   - Implement each function following the documentation.
 *   - Use the typed error ADT `AppError` for error handling.
 */

/** Domain errors for our application */
enum AppError:
  case NotFound(id: String)
  case ValidationError(message: String)
  case Timeout(operation: String)
  case Unexpected(cause: Throwable)

object Effects:

  /** Wrap an unsafe computation (that might throw) into a ZIO effect */
  def fromUnsafe[A](thunk: => A): ZIO[Any, Throwable, A] = ???

  /** Convert a nullable value into a ZIO that fails with NotFound if null */
  def fromNullable[A](value: A | Null, id: String): ZIO[Any, AppError, A] = ???

  /** Parse an integer from a string, failing with ValidationError if invalid */
  def parseIntZIO(s: String): ZIO[Any, AppError, Int] = ???

  /** 
   * Divide two integers, failing with ValidationError if divisor is zero.
   * This demonstrates typed errors vs exceptions.
   */
  def safeDivide(a: Int, b: Int): ZIO[Any, AppError, Int] = ???

  /**
   * Look up a user by ID in the given map.
   * Fail with NotFound if not present.
   */
  def lookupUser(users: Map[String, String], id: String): ZIO[Any, AppError, String] = ???

  /**
   * Chain multiple operations:
   * 1. Parse the age string to Int
   * 2. Validate age is between 0 and 150
   * 3. Return a category: "minor" (< 18), "adult" (18-64), "senior" (>= 65)
   */
  def categorizeAge(ageStr: String): ZIO[Any, AppError, String] = ???

  /**
   * Recover from a NotFound error by returning a default value.
   * Other errors should propagate unchanged.
   */
  def withDefault[A](effect: ZIO[Any, AppError, A], default: A): ZIO[Any, AppError, A] = ???

  /**
   * Retry an effect up to `n` times if it fails.
   * Return the first success, or the last failure if all retries are exhausted.
   */
  def retryN[R, E, A](effect: ZIO[R, E, A], n: Int): ZIO[R, E, A] = ???

  /**
   * Run two effects and return the first one to succeed.
   * If both fail, return the error from the second effect.
   */
  def firstSuccess[R, E, A](e1: ZIO[R, E, A], e2: ZIO[R, E, A]): ZIO[R, E, A] = ???

  /**
   * Transform the error channel: convert any Throwable to AppError.Unexpected
   */
  def adaptError[A](effect: ZIO[Any, Throwable, A]): ZIO[Any, AppError, A] = ???
