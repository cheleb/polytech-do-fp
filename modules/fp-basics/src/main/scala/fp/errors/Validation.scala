package fp.errors

/**
 * Exercise 3: Option / Either Error Handling
 *
 * Replace nulls and exceptions with Option and Either for safe, composable error handling.
 *
 * Instructions:
 *   - Implement each function using Option/Either.
 *   - `validateUser` should accumulate ALL validation errors (not short-circuit on first).
 *   - Use for-comprehensions where appropriate.
 */

case class User(name: String, age: Int, email: String)

object Validation:

  /** Safely parse an integer from a string. Return None if unparseable. */
  def parseInt(s: String): Option[Int] = ???

  /** Safely parse a double from a string. Return None if unparseable. */
  def parseDouble(s: String): Option[Double] = ???

  /**
   * Divide two numbers safely.
   * Return None if divisor is zero.
   */
  def safeDivide(a: Double, b: Double): Option[Double] = ???

  /**
   * Look up a value in a map safely.
   * Return None if key not found.
   */
  def lookup[K, V](map: Map[K, V], key: K): Option[V] = ???

  /**
   * Chain multiple lookups using for-comprehension.
   * Given a config map, look up "host" and "port", parse port as Int,
   * and return (host, port) tuple. Return None if anything fails.
   */
  def parseConfig(config: Map[String, String]): Option[(String, Int)] = ???

  // --- Either-based validation ---

  /** Validate that a name is non-empty. Return Left with error message if empty. */
  def validateName(name: String): Either[String, String] = ???

  /** Validate that age is between 0 and 150. Input is a string to parse. */
  def validateAge(age: String): Either[String, Int] = ???

  /** Validate that email contains '@'. */
  def validateEmail(email: String): Either[String, String] = ???

  /**
   * Validate a user with ALL errors accumulated.
   * Unlike Either's default short-circuit behavior, this should collect all errors.
   * Return Left(List[String]) with all error messages, or Right(User) if valid.
   */
  def validateUser(name: String, age: String, email: String): Either[List[String], User] = ???
