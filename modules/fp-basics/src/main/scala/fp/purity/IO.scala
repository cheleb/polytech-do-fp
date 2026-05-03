package fp.purity

/**
 * Exercise 6: Referential Transparency & Purity
 *
 * Build a mini IO monad to understand the principle of separating
 * description of effects from their execution.
 *
 * This exercise bridges to ZIO: ZIO is essentially a production-grade
 * version of what you build here.
 *
 * Instructions:
 *   - Implement `map`, `flatMap`, and `run` for the IO type.
 *   - Implement the companion object constructors.
 *   - The key insight: IO values are DATA that DESCRIBE computations.
 *     They do nothing until `run` is called.
 */

/**
 * A simple IO monad: a lazy, referentially transparent description of a side-effect.
 * 
 * `IO[A]` represents a computation that, when executed, will produce a value of type A
 * (and may perform side effects).
 */
enum IO[+A]:
  case Pure(value: A)
  case Suspend(thunk: () => A)
  case FlatMap[A, B](source: IO[A], f: A => IO[B]) extends IO[B]

  /** Transform the result of this IO */
  def map[B](f: A => B): IO[B] = ???

  /** Chain this IO with a function that returns another IO */
  def flatMap[B](f: A => IO[B]): IO[B] = ???

object IO:

  /** Lift a pure value into IO (no side effects) */
  def pure[A](a: A): IO[A] = ???

  /** Suspend a side-effecting computation (lazy evaluation) */
  def suspend[A](thunk: => A): IO[A] = ???

  /** Print to console (description only, no actual printing until run) */
  def putStrLn(msg: String): IO[Unit] = ???

  /** Read a line from console (description only) */
  def getStrLn: IO[String] = ???

  /**
   * Execute the IO, performing all described side effects.
   * This is the "end of the world" — the boundary between pure and impure.
   * 
   * Hint: use a loop or recursive match on the IO constructors.
   * For FlatMap, run the source, apply f, then run the result.
   */
  def run[A](io: IO[A]): A = ???

  /**
   * Sequence a list of IOs into an IO of a list.
   * Like Future.sequence but for IO.
   */
  def sequence[A](ios: List[IO[A]]): IO[List[A]] = ???

  /**
   * Traverse: map a function over a list and sequence the results.
   */
  def traverse[A, B](list: List[A])(f: A => IO[B]): IO[List[B]] = ???
