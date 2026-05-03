package fp.hof

/**
 * Exercise 2b: Higher-Order Functions — Composition & Currying
 *
 * Implement generic function composition and currying utilities.
 *
 * Instructions:
 *   - `compose(f, g)` should return a function that applies g first, then f: f(g(x))
 *   - `andThen(f, g)` should return a function that applies f first, then g: g(f(x))
 *   - `curry` transforms a function of two arguments into a curried form
 *   - `uncurry` transforms a curried function back into a two-argument function
 */
object Functions:

  /** Compose two functions: (f compose g)(x) = f(g(x)) */
  def compose[A, B, C](f: B => C, g: A => B): A => C = ???

  /** AndThen two functions: (f andThen g)(x) = g(f(x)) */
  def andThen[A, B, C](f: A => B, g: B => C): A => C = ???

  /** Transform a two-argument function into curried form */
  def curry[A, B, C](f: (A, B) => C): A => B => C = ???

  /** Transform a curried function into a two-argument function */
  def uncurry[A, B, C](f: A => B => C): (A, B) => C = ???
